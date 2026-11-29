package com.theoreticalsciences.world;

import com.theoreticalsciences.QHConfig;
import com.theoreticalsciences.TheoreticalSciences;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;

/**
 * 1.4.2: with worldgen.buildingsUnderground on, a built-in data pack (always enabled) moves the template buildings of
 * the Overworld (the abandoned observatory, the crashed satellite, the magnetic anomaly site and the meteorite crater)
 * deep into the stone; the templates hollow out their own rooms. The buildings made in code go through
 * {@link UndergroundBuildings} instead.
 */
@EventBusSubscriber(modid = TheoreticalSciences.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class UndergroundPack {
    private UndergroundPack() {}

    @SubscribeEvent
    public static void onAddPacks(AddPackFindersEvent e) {
        if (e.getPackType() != PackType.SERVER_DATA) return;
        try {
            if (!QHConfig.UNDERGROUND_BUILDINGS.get()) return;
        } catch (IllegalStateException notLoaded) {
            return;
        }
        e.addPackFinders(ResourceLocation.fromNamespaceAndPath(TheoreticalSciences.MODID, "datapacks/underground_buildings"), PackType.SERVER_DATA,
                Component.literal("Theoretical Sciences: buildings underground"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
}
