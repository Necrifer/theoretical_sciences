package com.theoreticalsciences.network;

import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.machine.ControllerBlockEntity;
import com.theoreticalsciences.machine.tuning.MeltdownFormulas;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * 1.4.3, client -> server: the player's answer to a machine's meltdown formula. The seed says which puzzle the screen
 * showed; the server draws the same puzzle again and checks the answer itself before anything melts down.
 */
public record MeltdownPayload(BlockPos pos, long seed, double answer) implements CustomPacketPayload {
    public static final Type<MeltdownPayload> TYPE = new Type<>(TheoreticalSciences.id("meltdown_answer"));
    public static final StreamCodec<ByteBuf, MeltdownPayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, MeltdownPayload::pos, ByteBufCodecs.VAR_LONG, MeltdownPayload::seed, ByteBufCodecs.DOUBLE, MeltdownPayload::answer,
            MeltdownPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    static void handle(ServerPlayer sp, MeltdownPayload p) {
        if (!sp.level().isLoaded(p.pos()) || !sp.blockPosition().closerThan(p.pos(), 96)) return;
        if (!(sp.level().getBlockEntity(p.pos()) instanceof ControllerBlockEntity c)) return;
        MeltdownFormulas.Puzzle puzzle = MeltdownFormulas.draw(c.type.id(), p.seed());
        if (puzzle == null) return;
        if (!MeltdownFormulas.correct(puzzle, p.answer())) {
            sp.displayClientMessage(Component.translatable("gui.theoreticalsciences.meltdown_wrong").withStyle(ChatFormatting.GRAY), true);
            return;
        }
        if (!c.forceMeltdown(sp))
            sp.displayClientMessage(Component.translatable("message.theoreticalsciences.meltdown_refused").withStyle(ChatFormatting.GRAY), true);
    }

    /** Registered apart from QHNetwork, on the mod bus. */
    @EventBusSubscriber(modid = TheoreticalSciences.MODID, bus = EventBusSubscriber.Bus.MOD)
    public static final class Registration {
        private Registration() {}

        @SubscribeEvent
        public static void register(RegisterPayloadHandlersEvent event) {
            event.registrar("1").optional().playToServer(TYPE, CODEC, (p, ctx) -> {
                if (ctx.player() instanceof ServerPlayer sp) handle(sp, p);
            });
        }
    }
}
