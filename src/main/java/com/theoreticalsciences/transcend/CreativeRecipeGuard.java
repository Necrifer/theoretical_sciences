package com.theoreticalsciences.transcend;

import com.theoreticalsciences.QHConfig;
import com.theoreticalsciences.TheoreticalSciences;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 1.4.2: the creative items the Core's Forge makes are made only there. When recipes load (the world starting, and
 * every /reload), any recipe one mod adds for another mod's creative item is taken out of the recipe list, before the
 * list is sent to players, so JEI and EMI never show it. Avaritia, for one, adds Extreme Crafting recipes for
 * Mekanism's, AE2's, Botania's, Ender IO's and Draconic Evolution's creative items.
 * <p>Kept: a mod's recipe for its own item (Avaritia's infinity gear keeps Avaritia's recipes), this mod's recipes,
 * recipes the config lists (KubeJS's by default), and every recipe for an item tagged theoreticalsciences:forge_exempt
 * (such items are not on the Forge's list at all).
 */
@EventBusSubscriber(modid = TheoreticalSciences.MODID)
public final class CreativeRecipeGuard {
    private CreativeRecipeGuard() {}

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent e) {
        strip(e.getServer());
    }

    /** /reload: the new recipes and tags are in place here, and players are sent the recipes only afterwards. */
    @SubscribeEvent
    public static void onTagsUpdated(TagsUpdatedEvent e) {
        if (e.getUpdateCause() != TagsUpdatedEvent.UpdateCause.SERVER_DATA_LOAD) return;
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) strip(server);
    }

    static void strip(MinecraftServer server) {
        boolean on;
        List<? extends String> keep;
        try {
            on = QHConfig.STRIP_CREATIVE_RECIPES.get();
            keep = QHConfig.KEEP_CREATIVE_RECIPES.get();
        } catch (IllegalStateException notLoaded) {
            on = true;
            keep = List.of("kubejs:*");
        }
        if (!on) return;
        Set<Item> creative = new HashSet<>(TranscendentalBuilder.relics());
        if (creative.isEmpty()) return;
        RecipeManager rm = server.getRecipeManager();
        List<RecipeHolder<?>> kept = new ArrayList<>();
        List<String> removed = new ArrayList<>();
        for (RecipeHolder<?> h : rm.getRecipes()) {
            if (shouldRemove(h, creative, keep, server)) removed.add(h.id().toString());
            else kept.add(h);
        }
        if (removed.isEmpty()) return;
        rm.replaceRecipes(kept);
        TheoreticalSciences.LOGGER.info("Theoretical Sciences: removed {} recipes for creative items the Core's Forge makes: {}", removed.size(), removed);
    }

    private static boolean shouldRemove(RecipeHolder<?> h, Set<Item> creative, List<? extends String> keep, MinecraftServer server) {
        ItemStack out;
        try {
            out = h.value().getResultItem(server.registryAccess());
        } catch (RuntimeException special) {
            return false;                       // a recipe that only knows its result when crafted: left alone
        }
        if (out == null || out.isEmpty() || !creative.contains(out.getItem())) return false;
        ResourceLocation id = h.id();
        String recipeMod = id.getNamespace();
        String itemMod = BuiltInRegistries.ITEM.getKey(out.getItem()).getNamespace();
        if (recipeMod.equals(itemMod) || recipeMod.equals(TheoreticalSciences.MODID)) return false;
        for (String k : keep) {
            if (k.equals(id.toString())) return false;
            if (k.endsWith(":*") && k.substring(0, k.length() - 2).equals(recipeMod)) return false;
        }
        return true;
    }
}
