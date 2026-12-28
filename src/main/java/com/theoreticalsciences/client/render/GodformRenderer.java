// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.endgame.Raiment;
import com.theoreticalsciences.registry.QHParticles;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.PlayerItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin.Model;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent.Post;
import net.neoforged.neoforge.client.event.RenderPlayerEvent.Pre;
import net.neoforged.neoforge.common.NeoForge;

public final class GodformRenderer {
    private static final ResourceLocation SKIN = TheoreticalSciences.id("textures/entity/godform.png");
    private static final Map<PlayerRenderer, GodformRenderer.GodPlayerRenderer> RENDERERS = new WeakHashMap<>();
    private static final Map<Player, float[]> WINGS = new WeakHashMap<>();
    private static boolean broken;

    private GodformRenderer() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(GodformRenderer::onRenderPre);
        NeoForge.EVENT_BUS.addListener(GodformRenderer::onRenderArm);
        NeoForge.EVENT_BUS.addListener(GodformRenderer::onClientTick);
    }

    public static boolean godform(Player var0) {
        return !var0.isSpectator() && Raiment.wearsFullSet(var0);
    }

    @Nullable
    private static GodformRenderer.GodPlayerRenderer godRendererFor(PlayerRenderer var0, AbstractClientPlayer var1) {
        if (broken) {
            return null;
        } else {
            GodformRenderer.GodPlayerRenderer var2 = RENDERERS.get(var0);
            if (var2 == null) {
                try {
                    Minecraft var3 = Minecraft.getInstance();
                    Context var4 = new Context(
                        var3.getEntityRenderDispatcher(),
                        var3.getItemRenderer(),
                        var3.getBlockRenderer(),
                        var3.gameRenderer.itemInHandRenderer,
                        var3.getResourceManager(),
                        var3.getEntityModels(),
                        var3.font
                    );
                    var2 = new GodformRenderer.GodPlayerRenderer(var4, var1.getSkin().model() == Model.SLIM);
                } catch (RuntimeException var5) {
                    TheoreticalSciences.LOGGER.error("Godform renderer could not be built; falling back to normal player rendering", (Throwable)var5);
                    broken = true;
                    return null;
                }

                RENDERERS.put(var0, var2);
            }

            return var2;
        }
    }

    private static void onRenderPre(Pre var0) {
        if (!(var0.getRenderer() instanceof GodformRenderer.GodPlayerRenderer)) {
            if (var0.getEntity() instanceof AbstractClientPlayer var1 && godform(var1)) {
                GodformRenderer.GodPlayerRenderer var4 = godRendererFor(var0.getRenderer(), var1);
                if (var4 == null) {
                    return;
                }

                var0.setCanceled(true);
                float var3 = var0.getPartialTick();
                var4.render(var1, Mth.lerp(var3, var1.yRotO, var1.getYRot()), var3, var0.getPoseStack(), var0.getMultiBufferSource(), 15728880);
                return;
            }
        }
    }

    private static void onRenderArm(RenderArmEvent var0) {
        AbstractClientPlayer var1 = var0.getPlayer();
        if (godform(var1)) {
            if (Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(var1) instanceof PlayerRenderer var3) {
                GodformRenderer.GodPlayerRenderer var4 = godRendererFor(var3, var1);
                if (var4 != null) {
                    var0.setCanceled(true);
                    var4.renderGodArm(var0.getPoseStack(), var0.getMultiBufferSource(), var1, var0.getArm());
                }
            }
        }
    }

    private static void onClientTick(Post var0) {
        Minecraft var1 = Minecraft.getInstance();
        if (var1.level != null && !var1.isPaused() && var1.player != null) {
            RandomSource var2 = var1.level.random;

            for (Player var4 : var1.level.players()) {
                if (!var4.isInvisible()
                    && godform(var4)
                    && !(var4.distanceToSqr(var1.player) > 2304.0)
                    && (var4 != var1.player || !var1.options.getCameraType().isFirstPerson())
                    && !(var2.nextFloat() > 0.3F)) {
                    double var5 = var4.getX() + (var2.nextDouble() - 0.5) * 1.2;
                    double var7 = var4.getY() + var2.nextDouble() * (double)var4.getBbHeight();
                    double var9 = var4.getZ() + (var2.nextDouble() - 0.5) * 1.2;
                    var1.level
                        .addParticle(
                            QHParticles.PHOTON.get(),
                            var5,
                            var7,
                            var9,
                            (var2.nextDouble() - 0.5) * 0.02,
                            0.015 + var2.nextDouble() * 0.02,
                            (var2.nextDouble() - 0.5) * 0.02
                        );
                }
            }
        }
    }

    private static final class AstralLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
        AstralLayer(GodformRenderer.GodPlayerRenderer var1) {
            super(var1);
        }

        public void render(
            PoseStack var1,
            MultiBufferSource var2,
            int var3,
            AbstractClientPlayer var4,
            float var5,
            float var6,
            float var7,
            float var8,
            float var9,
            float var10
        ) {
            if (!var4.isInvisible()) {
                boolean var11 = var4.isFallFlying();
                boolean var12 = var4.isLocalPlayer()
                    ? var4.getAbilities().flying
                    : !var4.onGround() && !var4.isInWater() && Math.abs(var4.getDeltaMovement().y) < 0.3 && var4.fallDistance < 1.5F;
                boolean var13 = (var12 || var11) && !var4.isPassenger();
                float[] var14 = GodformRenderer.WINGS.computeIfAbsent(var4, var1x -> new float[]{0.0F, var8});
                float var15 = Mth.clamp(var8 - var14[1], 0.0F, 5.0F);
                var14[1] = var8;
                float var16 = var13 ? 1.0F : 0.0F;
                var14[0] = var14[0] < var16 ? Math.min(var16, var14[0] + var15 * 0.09F) : Math.max(var16, var14[0] - var15 * 0.07F);
                float var17 = var14[0];
                AstralArmor.full(
                    var1, var2, this.getParentModel(), ((double)var4.tickCount + (double)var7) / 20.0, (double)(var17 * var17 * (3.0F - 2.0F * var17))
                );
            }
        }
    }

    private static final class GodPlayerRenderer extends PlayerRenderer {
        GodPlayerRenderer(Context var1, boolean var2) {
            super(var1, var2);
            this.layers.clear();
            this.addLayer(new PlayerItemInHandLayer<>(this, var1.getItemInHandRenderer()));
            this.addLayer(new GodformRenderer.AstralLayer(this));
        }

        @Override
        public ResourceLocation getTextureLocation(AbstractClientPlayer var1) {
            return GodformRenderer.SKIN;
        }

        @Nullable
        protected RenderType getRenderType(AbstractClientPlayer var1, boolean var2, boolean var3, boolean var4) {
            if (!var2 && !var3) {
                return var4 ? RenderType.outline(GodformRenderer.SKIN) : null;
            } else {
                return RenderType.entityCutoutNoCull(GodformRenderer.SKIN);
            }
        }

        void renderGodArm(PoseStack var1, MultiBufferSource var2, AbstractClientPlayer var3, HumanoidArm var4) {
            PlayerModel var5 = this.getModel();
            var5.setAllVisible(true);
            var5.attackTime = 0.0F;
            var5.crouching = false;
            var5.swimAmount = 0.0F;
            var5.setupAnim(var3, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
            ModelPart var6 = var4 == HumanoidArm.RIGHT ? var5.rightArm : var5.leftArm;
            var6.xRot = 0.0F;
            var6.render(var1, SafeBuffer.of(var2, RenderType.entityCutoutNoCull(GodformRenderer.SKIN)), 15728880, OverlayTexture.NO_OVERLAY, -1);
            AstralArmor.pass(var1, var2, AstralArmor.time(var3), -1.0).part(var6, var4 == HumanoidArm.RIGHT ? 10 : 9);
        }
    }
}
