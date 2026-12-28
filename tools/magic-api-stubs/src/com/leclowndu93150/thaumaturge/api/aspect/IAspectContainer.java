package com.leclowndu93150.thaumaturge.api.aspect;

import net.minecraft.core.Holder;

/** Compile stub of Thaumaturge's API. */
public interface IAspectContainer {
    int amountOf(Holder<IAspect> aspect);

    boolean drain(Holder<IAspect> aspect, int amount);
}
