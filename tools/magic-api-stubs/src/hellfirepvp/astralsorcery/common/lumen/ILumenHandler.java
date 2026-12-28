package hellfirepvp.astralsorcery.common.lumen;

import java.util.List;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.BlockCapability;

/** Compile stub of Astral Sorcery's API. */
public interface ILumenHandler {
    BlockCapability<ILumenHandler, Direction> BLOCK = null;

    List<LumenStack> getContainedLumen();

    LumenStack drain(LumenLike lumen, int amount, Action action);

    enum Action { EXECUTE, SIMULATE }
}
