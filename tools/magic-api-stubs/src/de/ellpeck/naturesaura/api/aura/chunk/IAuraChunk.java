package de.ellpeck.naturesaura.api.aura.chunk;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

/** Compile stub of Nature's Aura's API. */
public interface IAuraChunk {
    int DEFAULT_AURA = 1000000;

    static IAuraChunk getAuraChunk(Level level, BlockPos pos) {
        throw new UnsupportedOperationException();
    }

    static int getAuraInArea(Level level, BlockPos pos, int radius) {
        throw new UnsupportedOperationException();
    }

    static BlockPos getHighestSpot(Level level, BlockPos pos, int radius, BlockPos defaultSpot) {
        throw new UnsupportedOperationException();
    }

    int drainAura(BlockPos pos, int amount);
}
