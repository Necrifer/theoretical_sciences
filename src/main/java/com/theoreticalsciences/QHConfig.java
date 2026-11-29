package com.theoreticalsciences;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class QHConfig {
    public static final ModConfigSpec COMMON_SPEC;
    public static final ModConfigSpec CLIENT_SPEC;
    /** 1.16.0: show every machine's equations from the start instead of after its first watched cycle. */
    public static final ModConfigSpec.BooleanValue EQUATIONS_AT_ONCE;

    public static final ModConfigSpec.BooleanValue ITEM_DESCRIPTIONS;
    public static final ModConfigSpec.DoubleValue ENERGY_COST_MULTIPLIER;
    public static final ModConfigSpec.DoubleValue GENERATOR_OUTPUT_MULTIPLIER;
    public static final ModConfigSpec.DoubleValue DURATION_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue RESEARCH_REQUIRED;
    public static final ModConfigSpec.DoubleValue RESEARCH_TIME_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue RESEARCH_PUZZLES;
    public static final ModConfigSpec.BooleanValue PUZZLE_VALUES_PER_WORLD;
    public static final ModConfigSpec.BooleanValue BRANE_SHIFTER_NEEDS_RESEARCH;
    /** Round 33: a new player gets the Quantum Codex the first time they join a world. */
    public static final ModConfigSpec.BooleanValue GIVE_CODEX_ON_FIRST_JOIN;
    public static final ModConfigSpec.IntValue SINGULARITY_PULL_RADIUS;
    public static final ModConfigSpec.DoubleValue TUNING_DIFFICULTY;
    public static final ModConfigSpec.DoubleValue TUNING_WEAR;
    public static final ModConfigSpec.BooleanValue FAILURE_HAZARDS;
    public static final ModConfigSpec.IntValue NANITE_CAP;
    public static final ModConfigSpec.IntValue CODEX_WORLD_LAWS_PERMISSION;
    public static final ModConfigSpec.IntValue EDGE_ERASURE_RADIUS;
    public static final ModConfigSpec.BooleanValue EDGE_ERASURE_ALL;
    public static final ModConfigSpec.DoubleValue GREAVES_SPEED;
    public static final ModConfigSpec.BooleanValue FAILURE_DESTROYS_BLOCKS;
    public static final ModConfigSpec.BooleanValue RADIATION_SICKNESS;
    /** 1.13.0 */
    public static final ModConfigSpec.BooleanValue SPACE_DEBRIS, DECONDITIONING;
    public static final ModConfigSpec.BooleanValue RADIATION_SHARE;
    public static final ModConfigSpec.DoubleValue INGREDIENT_MULTIPLIER;
    public static final ModConfigSpec.IntValue CHRONAL_MAX_SPEED, CHRONAL_MAX_RADIUS;
    public static final ModConfigSpec.BooleanValue AUTO_SINGULARITIES;
    public static final ModConfigSpec.IntValue AUTO_SINGULARITY_COUNT;
    public static final ModConfigSpec.ConfigValue<java.util.List<? extends String>> AUTO_SINGULARITY_BLACKLIST;
    public static final ModConfigSpec.ConfigValue<java.util.List<? extends String>> ESSENCE_BLACKLIST;
    /** 1.16.3: whether other mods' Essences go into Anima Mundi at all, and which mods' are left out. */
    public static final ModConfigSpec.BooleanValue ANIMA_MOD_ESSENCES;
    public static final ModConfigSpec.ConfigValue<java.util.List<? extends String>> ANIMA_SKIP_MODS;
    public static final ModConfigSpec.IntValue CHRONAL_ENERGY_PER_TICK, CHRONAL_ENERGY_PER_RANDOM_TICK;   // (int: config screens such as Jupiter can show it)

    public static final ModConfigSpec.BooleanValue LENSING_ENABLED;
    public static final ModConfigSpec.IntValue LENSING_MAX_DISTANCE;
    public static final ModConfigSpec.BooleanValue ANIMATED_MULTIBLOCKS;
    public static final ModConfigSpec.BooleanValue MOVING_PARTS;
    public static final ModConfigSpec.IntValue ANIMATION_DISTANCE;
    public static final ModConfigSpec.IntValue ANIMATION_FREEZE_DISTANCE;
    public static final ModConfigSpec.BooleanValue MOVING_PARTS_COMPAT;
    public static final ModConfigSpec.BooleanValue FANCY_SKY;
    public static final ModConfigSpec.IntValue PARTICLE_DENSITY;
    public static final ModConfigSpec.BooleanValue STRUCTURE_DISTORTION;
    public static final ModConfigSpec.BooleanValue STRIP_CREATIVE_RECIPES;
    public static final ModConfigSpec.ConfigValue<java.util.List<? extends String>> KEEP_CREATIVE_RECIPES;
    public static final ModConfigSpec.BooleanValue UNDERGROUND_BUILDINGS;

    /** Whether space bends inside higher-dimensional structures (safe default before the config loads). */
    public static boolean distortionEnabled() {
        try {
            return STRUCTURE_DISTORTION.get();
        } catch (IllegalStateException e) {
            return true;
        }
    }

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();
        b.push("machines");
        ENERGY_COST_MULTIPLIER = b.comment("Multiplier on FE/t consumed by every Theoretical Sciences machine.").defineInRange("energyCostMultiplier", 1.0, 0.0, 1000.0);
        GENERATOR_OUTPUT_MULTIPLIER = b.comment("Multiplier on FE/t produced by generators (Zero-Point Extractor, Penrose Ergosphere).").defineInRange("generatorOutputMultiplier", 1.0, 0.0, 1000.0);
        DURATION_MULTIPLIER = b.comment("Multiplier on recipe durations.").defineInRange("durationMultiplier", 1.0, 0.01, 100.0);
        INGREDIENT_MULTIPLIER = b.comment("Multiplier on every machine recipe's item and fluid inputs (not generator fuel), applied when recipes load (/reload after changing).",
                "Item inputs are capped at what one slot holds, fluids at what one tank holds (2,147,483,647 each). Use it to tune the whole mod's cost for a pack.").defineInRange("recipeIngredientMultiplier", 1.0, 0.01, 64.0);
        MOVING_PARTS = b.comment("1.2.0: formed multiblocks hand their moving parts (rings, rotors, rams, dishes) to the renderer, which draws them moving while the machine runs.",
                "Off: those blocks stay as ordinary still blocks (nothing else changes).").define("movingMultiblockParts", true);
        b.pop();
        b.push("codex");
        CODEX_WORLD_LAWS_PERMISSION = b.comment("1.2.0: the permission level a player needs to set the Lawgiver's Codex's laws over a whole dimension (gravity, time,",
                "weather, spawning, mob strength, and restoring them). 2 = operators (the default), 0 = anyone. In single player the world's owner",
                "always may; LAN guests follow this. The Codex's other powers (creating and rewriting creatures) follow claimed land instead.").defineInRange("codexWorldLawsPermissionLevel", 2, 0, 4);
        b.pop();
        b.push("endgame_gear");
        EDGE_ERASURE_RADIUS = b.comment("1.2.0: how far the Omnipotent Edge's Erasure reaches (blocks, all round the wielder).").defineInRange("edgeErasureRadius", 64, 8, 256);
        EDGE_ERASURE_ALL = b.comment("If true, Erasure takes every creature in reach that is not a player, a villager or someone else's pet (still not in others' claims). False: hostile creatures only.").define("edgeErasureAllCreatures", false);
        GREAVES_SPEED = b.comment("How strongly the Greaves of the Absolute drive their wearer on (1 = as fast as Avaritia's Infinity Boots, 0 = only the plain speed bonus).").defineInRange("greavesSpeed", 1.0, 0.0, 4.0);
        b.pop();
        b.push("tuning");
        TUNING_DIFFICULTY = b.comment("How fast multiblock tuning targets drift (0 = never drifts: tuning is set-and-forget).").defineInRange("driftSpeed", 1.0, 0.0, 10.0);
        TUNING_WEAR = b.comment("How fast containment integrity wears down while multiblocks run (0 = never: no recalibration needed).").defineInRange("containmentWear", 1.0, 0.0, 10.0);
        FAILURE_HAZARDS = b.comment("If true, a containment failure releases its hazard (reality destabilisation, ruptures, nanites, paradox echoes, law wraiths).").define("containmentFailureHazards", true);
        NANITE_CAP = b.comment("Hard cap on how many Nanite Swarms may exist in one dimension at once (they stop replicating at the cap).")
                .defineInRange("naniteSwarmCap", 40, 0, 1000);
        FAILURE_DESTROYS_BLOCKS = b.comment("If true, explosions and spacetime ruptures from containment failures destroy blocks (the mobGriefing game rule is also respected).").define("containmentFailureDestroysBlocks", true);
        b.pop();
        b.push("research");
        RESEARCH_REQUIRED = b.comment("If false, recipes that name a research entry can run without it.").define("researchRequired", true);
        RESEARCH_TIME_MULTIPLIER = b.comment("Multiplier on how long research entries take to study after paying for them (0 = instant).")
                .defineInRange("researchTimeMultiplier", 1.0, 0.0, 100.0);
        RESEARCH_PUZZLES = b.comment("If true, research entries with a derivation puzzle must have it solved (equation built and answer found) before they can be researched.")
                .define("researchPuzzles", true);
        PUZZLE_VALUES_PER_WORLD = b.comment("If true, the given values of every research question are different in each world (drawn from the world seed), so answers cannot be shared or looked up. Constants of nature never change.")
                .define("puzzleValuesPerWorld", true);
        BRANE_SHIFTER_NEEDS_RESEARCH = b.comment("If true, the Brane Shifter needs the 'Brane Cosmology' research.").define("braneShifterNeedsResearch", true);
        GIVE_CODEX_ON_FIRST_JOIN = b.comment("If true, every player gets a Quantum Codex (the mod's guide book, which opens on its Getting Started steps) the first time they join a world.")
                .define("giveCodexOnFirstJoin", true);
        b.pop();
        b.push("singularities");
        AUTO_SINGULARITIES = b.comment("Every item tagged c:ingots (of any mod but this one) gets a singularity, which the Omniscience Catalyst then needs too. Packs add their own in data/<ns>/ts_singularities/*.json.")
                .define("autoSingularities", true);
        AUTO_SINGULARITY_COUNT = b.comment("How many of the ingot the Singularity Compactor needs for an automatic singularity (a pack file can set its own count).")
                .defineInRange("autoSingularityCount", 16384, 1, Integer.MAX_VALUE);
        AUTO_SINGULARITY_BLACKLIST = b.comment("Ingots that never get an automatic singularity (\"modid:item\", or \"modid:*\" for a whole mod).")
                .defineListAllowEmpty("autoSingularityBlacklist", java.util.List.of("avaritia:infinity_ingot", "extendedcrafting:the_ultimate_ingot", "avaritia_integration:*",
                        "projectexpansion:*", "extendedcrafting:ultimate_ingot"), () -> "modid:item", o -> o instanceof String);
        ESSENCE_BLACKLIST = b.comment("Fluids that are not distilled into a mod's Essence (and so are not needed for Pleroma): \"modid:fluid\", or \"modid:*\" for a whole mod. Only fluids with a bucket count at all.")
                .defineListAllowEmpty("essenceBlacklist", java.util.List.of(), () -> "modid:fluid", o -> o instanceof String);
        ANIMA_MOD_ESSENCES = b.comment("1.16.3: Anima Mundi (one of Pleroma's five fluids) is distilled from water, lava, Basaltic Magma, Deep Brine and the Essence of every other mod installed. Set to false to make it from those four world fluids only: other mods' Essences can still be distilled, but Anima Mundi (and so Pleroma) no longer needs them.")
                .define("animaMundiNeedsModEssences", true);
        ANIMA_SKIP_MODS = b.comment("1.16.3: mods whose Essence Anima Mundi does not need, by mod id (the part before the colon in their item names, for example \"mekanism\" or \"gtceu\"). Their Essence can still be distilled. Leave empty to need every mod's. Takes effect after a restart.")
                .defineListAllowEmpty("animaMundiSkipMods", java.util.List.of(), () -> "modid", o -> o instanceof String);
        b.pop();
        b.push("creative_items");
        STRIP_CREATIVE_RECIPES = b.comment("1.4.2: the creative items the Core's Forge makes (every mod's creative items, and Avaritia's infinity gear) are made only there. With this on, every other recipe for them is removed when recipes load, so it no longer shows in JEI or EMI: Avaritia's Extreme Crafting recipes for other mods' creative items and for its infinity gear, and the creative recipes mods give their own items (Botania's Everlasting Guilty Pool, for example). Items tagged theoreticalsciences:forge_exempt keep all their recipes.")
                .define("removeOtherCreativeRecipes", true);
        KEEP_CREATIVE_RECIPES = b.comment("Recipes that are kept anyway: a recipe id (\"modid:path\"), or \"modid:*\" for every recipe of that mod or pack. Recipes made by KubeJS scripts are kept by default, so a pack can still add its own routes.")
                .defineListAllowEmpty("keepCreativeRecipesFrom", java.util.List.of("kubejs:*"), () -> "modid:*", o -> o instanceof String);
        b.pop();
        b.push("worldgen");
        UNDERGROUND_BUILDINGS = b.comment("1.4.2: if true, this mod's buildings in the Overworld (the abandoned observatory, the crashed satellite, the magnetic anomaly site, the meteorite crater, the observatory, greenhouse and library ruins, the dig sites, the buried tells, the BSL4 field stations and the anomaly vaults) are built underground, in caverns deep in the stone, instead of on the surface. The survey benchmarks stay on the surface, where surveyors set them. Only newly generated chunks change; restart the world after changing it.")
                .define("buildingsUnderground", false);
        b.pop();
        b.push("chronal_accelerator");
        CHRONAL_MAX_SPEED = b.comment("Highest time acceleration the Chronal Accelerator may be set to (2..256).").defineInRange("maxSpeed", 256, 2, 256);
        CHRONAL_MAX_RADIUS = b.comment("Largest field radius (the field is a cube of side 2r+1).").defineInRange("maxRadius", 4, 1, 8);
        CHRONAL_ENERGY_PER_TICK = b.comment("FE per extra tick given to one block entity in the field.").defineInRange("energyPerExtraTick", 65536, 0, Integer.MAX_VALUE);
        CHRONAL_ENERGY_PER_RANDOM_TICK = b.comment("FE per extra random tick given to a growing block in the field.").defineInRange("energyPerRandomTick", 16384, 0, Integer.MAX_VALUE);
        b.pop();
        b.push("hazards");
        SINGULARITY_PULL_RADIUS = b.comment("Radius in blocks within which an active singularity pulls loose items and mobs (0 disables).").defineInRange("singularityPullRadius", 6, 0, 32);
        b.pop();
        b.push("radiation");
        RADIATION_SICKNESS = b.comment("If true, carrying radioactive items (item tags theoreticalsciences:radioactive and theoreticalsciences:strongly_radioactive) builds up a dose that gives this mod's Radiation Sickness. Turn off for packs that rely on another mod's radiation.")
                .define("radiationSickness", true);
        RADIATION_SHARE = b.comment("If true and Mekanism or GregTech is installed, the same dose is also handed to that mod's own radiation system (Mekanism radiation, GregTech's carcinogen condition), so its detectors and protective gear apply. NuclearRadiation (NuclearCraft) reads this mod's data files under data/theoreticalsciences/nuclear_radiation/bindings instead; override those with a datapack to change or remove them.")
                .define("shareRadiationWithOtherMods", true);
        b.pop();
        b.push("space");
        SPACE_DEBRIS = b.comment("1.13.0: orbital debris. Every launch leaves some; while it is thick, strikes hurt players outside the Orbital Station's hub without a Whipple bumper, and can destroy satellites. Turn off to have no debris at all (it never breaks blocks either way).")
                .define("spaceDebris", true);
        DECONDITIONING = b.comment("1.13.0: long stays in the Orbital Station's free fall weaken bone and muscle (Slowness, then Weakness, back in gravity, until you recover). A Habitat Ring Module prevents it. Turn off to have no such effect.")
                .define("microgravityDeconditioning", true);
        b.pop();
        COMMON_SPEC = b.build();

        ModConfigSpec.Builder c = new ModConfigSpec.Builder();
        c.push("effects");
        LENSING_ENABLED = c.comment("Screen-space gravitational lensing around black/white holes. Turn off if it conflicts with a shader pack.").define("gravitationalLensing", true);
        LENSING_MAX_DISTANCE = c.comment("Maximum distance (blocks) at which lensing and singularity effects are drawn.").defineInRange("effectDistance", 128, 16, 512);
        FANCY_SKY = c.comment("Custom animated sky in The Bulk.").define("fancyBulkSky", true);
        PARTICLE_DENSITY = c.comment("Particle density for machine effects (0 = none, 3 = maximum).").defineInRange("particleDensity", 2, 0, 3);
        STRUCTURE_DISTORTION = c.comment("Inside higher-dimensional structures (tesseracts, fractals, Platonic solids, the Hilbert Hotel...) the view itself is folded to match. Turn off if it conflicts with a shader pack or causes discomfort.").define("structureDistortion", true);
        ANIMATED_MULTIBLOCKS = c.comment("1.2.0: moving parts of this mod's multiblocks and their working effects (star, shell, orbiters, beams and the rest).").define("animatedMultiblocks", true);
        ANIMATION_DISTANCE = c.comment("How far away (blocks, to the nearest edge of the effect) animated multiblocks are still drawn.").defineInRange("animationDistance", 256, 32, 1024);
        ANIMATION_FREEZE_DISTANCE = c.comment("Beyond this distance (blocks) animated parts are still drawn, but stop moving.").defineInRange("animationFreezeDistance", 160, 16, 1024);
        MOVING_PARTS_COMPAT = c.comment("Draw multiblocks' moving parts through the game's own block buffers (slower) instead of from cached buffers on the graphics card. Only for a mod that moves block entities about (it is used anyway with Sable installed). Takes effect when resources are next reloaded (F3+T) or the world is rejoined.").define("movingPartsCompatibility", false);
        c.pop();
        c.push("learning");
        EQUATIONS_AT_ONCE = c.comment("1.16.0: a machine's console first explains its quantities in words, and shows the equations behind them after you have watched it finish one cycle. Turn on to see every equation from the start.")
                .define("showEquationsAtOnce", false);
        c.pop();
        c.push("tooltips");
        ITEM_DESCRIPTIONS = c.comment("1.3.1: the mod's items and blocks describe themselves in the Quantum Codex only, and their tooltips show just what is live about that one item (what it holds, its charge, its mode, its wear...). Turn on to also see the old descriptions, uses and \"where found\" lines in tooltips.")
                .define("itemDescriptionsInTooltips", false);
        c.pop();
        CLIENT_SPEC = c.build();
    }

    private QHConfig() {}
}
