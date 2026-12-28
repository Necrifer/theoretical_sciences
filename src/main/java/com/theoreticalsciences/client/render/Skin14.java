// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.theoreticalsciences.TheoreticalSciences;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.resources.ResourceLocation;

final class Skin14 {
    private static final Map<String, ResourceLocation> skins = new ConcurrentHashMap<>();

    static ResourceLocation base(String var0) {
        return TheoreticalSciences.id("textures/entity/" + var0 + ".png");
    }

    static ResourceLocation get(String var0) {
        return skins.get(var0);
    }

    static ResourceLocation mob(String var0, String var1) {
        ResourceLocation var2 = get(var0);
        return var2 != null ? var2 : skins.computeIfAbsent(var1, Skin14::base);
    }

    static {
        for (String var3 : "alpha_omega annihilator antihydrogen_wisp axiom_sentinel binary_serpent boltzmann_brain brane_strider brine_jelly cherub choir_seraph destabilised_husk dreaming_colony dweller euclids_automaton fourier_wisp fractal_wyrm geodynamo_wraith graviton_wisp hawking_imp hypercube_drifter karman_wraith law_wraith macrophage methane_skater mirror_microbe moduli_crawler nanite_swarm nebuloid ouroboros paradox_echo paradox_shade plume_elemental polymerase pulsar_wisp random_walker red_cell siphonophore storm_elemental t_cell tessellate threshold_warden tidal_horror tumour_hydra virtual_pair void_wraith"
            .split(" ")) {
            skins.put(var3, base("v14/" + var3));
        }
    }
}
