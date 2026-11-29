package com.theoreticalsciences.world;

import com.theoreticalsciences.QHConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;

/**
 * 1.4.2: the config option worldgen.buildingsUnderground. The Overworld buildings this mod builds in code (the
 * observatory, greenhouse and library ruins, dig sites, buried tells, BSL4 field stations and anomaly vaults) call
 * {@link #redirect} first: with the option on, a cavern is dug deep in the stone and the building is handed a world
 * whose "ground" is that cavern's floor, so it builds there exactly as it would on the surface. (The template
 * buildings move underground through the built-in data pack instead, see {@link UndergroundPack}.)
 */
public final class UndergroundBuildings {
    private UndergroundBuildings() {}

    public static boolean active(WorldGenLevel level) {
        try {
            if (!QHConfig.UNDERGROUND_BUILDINGS.get()) return false;
        } catch (IllegalStateException notLoaded) {
            return false;
        }
        return level.getLevel().dimension() == Level.OVERWORLD;
    }

    /**
     * The context to build with: the same one when the option is off (or outside the Overworld), one moved into a
     * freshly dug cavern when it is on, or {@code null} when there is no room underground here (build nothing).
     *
     * @param radius how far the building reaches from its centre, sideways
     * @param height how tall it stands above its floor
     */
    public static <FC extends FeatureConfiguration> FeaturePlaceContext<FC> redirect(FeaturePlaceContext<FC> ctx, int radius, int height) {
        WorldGenLevel level = ctx.level();
        if (!active(level)) return ctx;
        BlockPos o = ctx.origin();
        RandomSource r = ctx.random();
        int surface = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, o.getX(), o.getZ());
        int floor = Math.min(-44 + r.nextInt(48), surface - height - 14);
        if (floor < level.getMinBuildHeight() + 10) return null;
        dig(level, r, o.getX(), floor, o.getZ(), radius, height);
        final int ground = floor + 1;               // what a heightmap gives: the first open block above the floor
        final WorldGenLevel real = level;
        WorldGenLevel cavern = (WorldGenLevel) Proxy.newProxyInstance(WorldGenLevel.class.getClassLoader(), new Class<?>[]{WorldGenLevel.class},
                (proxy, m, a) -> {
                    if (a != null && a.length > 0 && a[0] instanceof Heightmap.Types) {
                        if (a.length == 3 && m.getName().equals("getHeight")) return ground;
                        if (a.length == 2 && m.getName().equals("getHeightmapPos")) {
                            BlockPos q = (BlockPos) a[1];
                            return new BlockPos(q.getX(), ground, q.getZ());
                        }
                    }
                    try {
                        return m.invoke(real, a);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                });
        return new FeaturePlaceContext<>(ctx.topFeature(), cavern, ctx.chunkGenerator(), r, new BlockPos(o.getX(), ground, o.getZ()), ctx.config());
    }

    /** A cavern with a solid floor and a domed roof; water or lava at its edges is walled off with stone. */
    private static void dig(WorldGenLevel level, RandomSource r, int cx, int floor, int cz, int radius, int height) {
        int rr = radius + 2, hh = height + 2;
        BlockState rock = floor < 0 ? Blocks.DEEPSLATE.defaultBlockState() : Blocks.STONE.defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        for (int dx = -rr - 1; dx <= rr + 1; dx++)
            for (int dz = -rr - 1; dz <= rr + 1; dz++) {
                double d = Math.max(Math.abs(dx), Math.abs(dz)) + 0.35 * Math.min(Math.abs(dx), Math.abs(dz)) / Math.max(1, rr);
                // the roof rises towards the middle, a little uneven, like a natural cavern
                int roof = (int) Math.round(hh - 3.0 * (d / rr) * (d / rr)) + (r.nextInt(5) == 0 ? 1 : 0);
                boolean inside = d <= rr;
                for (int dy = -1; dy <= hh + 2; dy++) {
                    BlockPos p = new BlockPos(cx + dx, floor + dy, cz + dz);
                    if (!level.ensureCanWrite(p)) continue;
                    boolean open = inside && dy >= 1 && dy <= roof;
                    if (open) {
                        level.setBlock(p, air, 2);
                    } else if (dy <= 0 && inside) {
                        if (!level.getBlockState(p).isSolid() || !level.getFluidState(p).isEmpty()) level.setBlock(p, rock, 2);
                    } else if (!level.getFluidState(p).isEmpty()) {
                        level.setBlock(p, rock, 2);           // no flooding from an aquifer or a lava lake next door
                    }
                }
            }
    }
}
