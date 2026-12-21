package com.theoreticalsciences.logistics;

import com.theoreticalsciences.registry.QHLogistics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class TransceiverBlockEntity extends BlockEntity {
    /** Every loaded transceiver on the server, by frequency. */
    static final Map<Integer, Set<TransceiverBlockEntity>> CHANNELS = com.theoreticalsciences.world.SessionMaps.perServer(new ConcurrentHashMap<>());   // 1.3.0: cleared when the server stops

    public int frequency;
    private int rr;      // round-robin start among receivers

    // 1.4.3: each of the six blocks around a transceiver can be sent from, received into, or left alone, through any
    // face of that block, and what may pass is filtered. A transceiver from before 1.4.3 works on the block it sits on
    // only, as it always did, until someone changes its settings.
    public static final byte OFF = 0, SEND = 1, RECEIVE = 2;
    public static final byte ALL = 0, ONLY = 1, EXCEPT = 2, NONE = 3;
    public static final int FILTER_ITEMS = 9, FILTER_FLUIDS = 6;
    /** Per side of the transceiver (Direction ordinal): OFF, SEND or RECEIVE. */
    public final byte[] sideMode = new byte[6];
    /** Per side: which face of the block there is used; 0 = the face that touches the transceiver, 1..6 = Direction ordinal + 1. */
    public final byte[] access = new byte[6];
    private boolean configured;
    public byte itemMode = ALL, fluidMode = ALL;
    public boolean energyOn = true;
    public final ItemStack[] itemFilter = new ItemStack[FILTER_ITEMS];
    public final FluidStack[] fluidFilter = new FluidStack[FILTER_FLUIDS];

    {
        java.util.Arrays.fill(itemFilter, ItemStack.EMPTY);
        java.util.Arrays.fill(fluidFilter, FluidStack.EMPTY);
    }

    /** 1.3.0: the tier, read once from the block (it was two registry lookups and string compares per call). */
    private final int tier;

    public TransceiverBlockEntity(BlockPos pos, BlockState state) {
        super(QHLogistics.TRANSCEIVER.get(), pos, state);
        String path = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
        tier = path.equals("entangled_transceiver") ? 2 : path.equals("entangled_link") ? 0 : 1;
    }

    boolean tier2() {
        return tier == 2;
    }

    /** 1.2.0: the Entangled Link, the first tier (right after Quantum Entanglement): it crosses dimensions as the others do. */
    boolean tier0() {
        return tier == 0;
    }

    // 1.3.0: the handlers of the blocks this transceiver works on, cached (the game invalidates a cache when that block
    // changes). 1.4.3: one set per side, rebuilt when the settings change.
    @SuppressWarnings("unchecked")
    private final net.neoforged.neoforge.capabilities.BlockCapabilityCache<IItemHandler, Direction>[] itemCache = new net.neoforged.neoforge.capabilities.BlockCapabilityCache[6];
    @SuppressWarnings("unchecked")
    private final net.neoforged.neoforge.capabilities.BlockCapabilityCache<IFluidHandler, Direction>[] fluidCache = new net.neoforged.neoforge.capabilities.BlockCapabilityCache[6];
    @SuppressWarnings("unchecked")
    private final net.neoforged.neoforge.capabilities.BlockCapabilityCache<IEnergyStorage, Direction>[] energyCache = new net.neoforged.neoforge.capabilities.BlockCapabilityCache[6];
    private final Direction[] cachedFace = new Direction[6];

    /** The mode of side d: before any setting is changed, the side the transceiver sits on follows the sneak toggle. */
    public byte mode(Direction d) {
        if (!configured) return d == facing() ? (sending() ? SEND : RECEIVE) : OFF;
        return sideMode[d.ordinal()];
    }

    /** The face of the block on side d that is used. */
    public Direction accessFace(Direction d) {
        int a = access[d.ordinal()];
        return a == 0 ? d.getOpposite() : Direction.from3DDataValue(a - 1);
    }

    private void caches(Direction d) {
        int i = d.ordinal();
        Direction face = accessFace(d);
        if (itemCache[i] != null && cachedFace[i] == face) return;
        cachedFace[i] = face;
        net.minecraft.server.level.ServerLevel sl = (net.minecraft.server.level.ServerLevel) level;
        BlockPos t = worldPosition.relative(d);
        itemCache[i] = net.neoforged.neoforge.capabilities.BlockCapabilityCache.create(Capabilities.ItemHandler.BLOCK, sl, t, face);
        fluidCache[i] = net.neoforged.neoforge.capabilities.BlockCapabilityCache.create(Capabilities.FluidHandler.BLOCK, sl, t, face);
        energyCache[i] = net.neoforged.neoforge.capabilities.BlockCapabilityCache.create(Capabilities.EnergyStorage.BLOCK, sl, t, face);
    }

    @javax.annotation.Nullable
    IItemHandler items(Direction d) {
        caches(d);
        return itemCache[d.ordinal()].getCapability();
    }

    @javax.annotation.Nullable
    IFluidHandler fluids(Direction d) {
        caches(d);
        return fluidCache[d.ordinal()].getCapability();
    }

    @javax.annotation.Nullable
    IEnergyStorage energy(Direction d) {
        caches(d);
        return energyCache[d.ordinal()].getCapability();
    }

    // ---- filters ----

    public boolean passes(ItemStack s) {
        if (itemMode == ALL) return true;
        if (itemMode == NONE) return false;
        boolean listed = false;
        for (ItemStack f : itemFilter)
            if (!f.isEmpty() && f.is(s.getItem())) { listed = true; break; }
        return itemMode == ONLY ? listed : !listed;
    }

    public boolean passes(FluidStack s) {
        if (fluidMode == ALL) return true;
        if (fluidMode == NONE) return false;
        boolean listed = false;
        for (FluidStack f : fluidFilter)
            if (!f.isEmpty() && f.getFluid().isSame(s.getFluid())) { listed = true; break; }
        return fluidMode == ONLY ? listed : !listed;
    }

    // ---- settings, changed from the transceiver's window ----

    private void configure() {
        if (configured) return;
        for (Direction d : Direction.values()) sideMode[d.ordinal()] = mode(d);
        configured = true;
    }

    public void cycleMode(Direction d, boolean back) {
        configure();
        int i = d.ordinal();
        sideMode[i] = (byte) ((sideMode[i] + (back ? 2 : 1)) % 3);
        changed();
    }

    public void cycleAccess(Direction d, boolean back) {
        configure();
        int i = d.ordinal();
        access[i] = (byte) ((access[i] + (back ? 6 : 1)) % 7);
        changed();
    }

    public void cycleItemMode(boolean back) {
        itemMode = (byte) ((itemMode + (back ? 3 : 1)) % 4);
        changed();
    }

    public void cycleFluidMode(boolean back) {
        fluidMode = (byte) ((fluidMode + (back ? 3 : 1)) % 4);
        changed();
    }

    public void toggleEnergy() {
        energyOn = !energyOn;
        changed();
    }

    /** Sets item filter slot i to one of s (or clears it when s is empty). */
    public void setItemFilter(int i, ItemStack s) {
        itemFilter[i] = s.isEmpty() ? ItemStack.EMPTY : s.copyWithCount(1);
        if (!s.isEmpty() && itemMode == ALL) itemMode = ONLY;
        changed();
    }

    /** Sets fluid filter slot i to the fluid s holds (or clears it). */
    public void setFluidFilter(int i, FluidStack s) {
        fluidFilter[i] = s.isEmpty() ? FluidStack.EMPTY : s.copyWithAmount(1000);
        if (!s.isEmpty() && fluidMode == ALL) fluidMode = ONLY;
        changed();
    }

    /** The tuner's sneak toggle: on a transceiver with its own settings it swaps every sending side with every receiving one. */
    public void swapSendReceive() {
        if (!configured) return;
        for (int i = 0; i < 6; i++)
            sideMode[i] = sideMode[i] == SEND ? RECEIVE : sideMode[i] == RECEIVE ? SEND : OFF;
        changed();
    }

    public boolean isConfigured() {
        return configured;
    }

    private void changed() {
        java.util.Arrays.fill(itemCache, null);
        java.util.Arrays.fill(fluidCache, null);
        java.util.Arrays.fill(energyCache, null);
        setChanged();
        if (level != null && !level.isClientSide) {
            BlockState st = getBlockState();
            if (configured) {
                boolean anySend = false;
                for (byte m : sideMode) anySend |= m == SEND;
                if (st.getValue(BlockStateProperties.ENABLED) != anySend) {
                    level.setBlock(worldPosition, st.setValue(BlockStateProperties.ENABLED, anySend), 3);
                    st = getBlockState();
                }
            }
            level.sendBlockUpdated(worldPosition, st, st, 3);
        }
    }

    public int itemRate() {
        return tier2() ? 8192 : tier0() ? 16 : 256;
    }

    public int fluidRate() {
        return tier2() ? 4_096_000 : tier0() ? 4_000 : 64_000;
    }

    public int energyRate() {
        return tier2() ? Integer.MAX_VALUE : tier0() ? 262_144 : 64_000_000;
    }

    public boolean sending() {
        return getBlockState().getValue(BlockStateProperties.ENABLED);
    }

    Direction facing() {
        return getBlockState().getValue(BlockStateProperties.FACING);
    }

    BlockPos target() {
        return worldPosition.relative(facing());
    }

    public void setFrequency(int f) {
        unregister();
        frequency = f;
        register();
        setChanged();
    }

    void register() {
        if (level != null && !level.isClientSide && frequency != 0) CHANNELS.computeIfAbsent(frequency, k -> ConcurrentHashMap.newKeySet()).add(this);
    }

    void unregister() {
        var set = CHANNELS.get(frequency);
        if (set != null) set.remove(this);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        register();
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        unregister();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        unregister();
    }

    boolean hasMode(byte m) {
        for (Direction d : Direction.values()) if (mode(d) == m) return true;
        return false;
    }

    /** Every transceiver on the channel with a receiving side (this one too: it may send from one side into another). */
    List<TransceiverBlockEntity> receivers() {
        var set = CHANNELS.get(frequency);
        if (set == null) return List.of();
        List<TransceiverBlockEntity> out = new ArrayList<>();
        for (TransceiverBlockEntity t : set)
            if (!t.isRemoved() && t.level != null && t.level.getServer() == level.getServer() && t.hasMode(RECEIVE)) out.add(t);
        if (out.size() > 1) Collections.rotate(out, -(rr++ % out.size()));
        return out;
    }

    void serverTick() {
        if (frequency == 0 || level == null || !hasMode(SEND)) return;
        List<TransceiverBlockEntity> rx = receivers();
        if (rx.isEmpty()) return;
        int[] itemBudget = {itemRate()}, fluidBudget = {fluidRate()};
        long[] energyBudget = {energyRate()};
        for (Direction sd : Direction.values()) {
            if (mode(sd) != SEND || !level.isLoaded(worldPosition.relative(sd))) continue;
            IItemHandler items = items(sd);
            IFluidHandler fluids = fluids(sd);
            IEnergyStorage energy = energyOn ? energy(sd) : null;
            if (items == null && fluids == null && energy == null) continue;
            for (TransceiverBlockEntity r : rx) {
                var rl = r.level;
                if (rl == null) continue;
                for (Direction rd : Direction.values()) {
                    if (r.mode(rd) != RECEIVE) continue;
                    BlockPos dst = r.worldPosition.relative(rd);
                    if (!rl.isLoaded(dst)) continue;
                    if (r == this && rd == sd) continue;
                    if (items != null && itemBudget[0] > 0 && itemMode != NONE && r.itemMode != NONE) {
                        IItemHandler d = r.items(rd);
                        if (d != null && d != items) itemBudget[0] -= moveItems(items, d, itemBudget[0], s -> passes(s) && r.passes(s), this::spill);
                    }
                    if (fluids != null && fluidBudget[0] > 0 && fluidMode != NONE && r.fluidMode != NONE) {
                        IFluidHandler d = r.fluids(rd);
                        if (d != null && d != fluids) fluidBudget[0] -= moveFluids(fluids, d, fluidBudget[0], f -> passes(f) && r.passes(f));
                    }
                    if (energy != null && energyBudget[0] > 0 && r.energyOn && energy.canExtract()) {
                        IEnergyStorage d = r.energy(rd);
                        if (d != null && d != energy && d.canReceive()) {
                            int can = energy.extractEnergy((int) Math.min(Integer.MAX_VALUE, energyBudget[0]), true);
                            int took = d.receiveEnergy(can, true);
                            if (took > 0) {
                                int real = energy.extractEnergy(took, false);
                                int got = d.receiveEnergy(real, false);
                                // 1.2.0: energy the target did not take after all goes back (if the source will hold it)
                                if (got < real && energy.canReceive()) energy.receiveEnergy(real - got, false);
                                energyBudget[0] -= got;
                            }
                        }
                    }
                }
            }
        }
    }

    /** Last resort for items that neither side would take back: they drop out of the transceiver, never vanish. */
    private void spill(ItemStack s) {
        if (level != null && !s.isEmpty())
            net.minecraft.world.Containers.dropItemStack(level, worldPosition.getX() + 0.5, worldPosition.getY() + 1.0, worldPosition.getZ() + 0.5, s);
    }

    static int moveItems(IItemHandler src, IItemHandler dst, int budget, java.util.function.Consumer<ItemStack> spill) {
        return moveItems(src, dst, budget, s -> true, spill);
    }

    static int moveItems(IItemHandler src, IItemHandler dst, int budget, java.util.function.Predicate<ItemStack> filter, java.util.function.Consumer<ItemStack> spill) {
        int moved = 0;
        for (int slot = 0; slot < src.getSlots() && moved < budget; slot++) {
            ItemStack peek = src.getStackInSlot(slot);
            if (!peek.isEmpty() && !filter.test(peek)) continue;
            ItemStack sim = src.extractItem(slot, budget - moved, true);
            if (sim.isEmpty() || !filter.test(sim)) continue;
            ItemStack rem = ItemHandlerHelper.insertItemStacked(dst, sim, true);
            int n = sim.getCount() - rem.getCount();
            if (n <= 0) continue;
            ItemStack real = src.extractItem(slot, n, false);
            ItemStack left = ItemHandlerHelper.insertItemStacked(dst, real, false);
            moved += real.getCount() - left.getCount();
            if (!left.isEmpty()) {
                // the target took less than it said it would: put the rest back where it came from (or any slot of the
                // source), and only if nothing will hold it, drop it - before, the rest was silently lost
                left = src.insertItem(slot, left, false);
                if (!left.isEmpty()) left = ItemHandlerHelper.insertItemStacked(src, left, false);
                if (!left.isEmpty()) spill.accept(left);
            }
        }
        return moved;
    }

    static int moveFluids(IFluidHandler src, IFluidHandler dst, int budget) {
        return moveFluids(src, dst, budget, f -> true);
    }

    /** 1.4.3: tank by tank, so a filter can pick one fluid out of a machine with several (before, only the first moved). */
    static int moveFluids(IFluidHandler src, IFluidHandler dst, int budget, java.util.function.Predicate<FluidStack> filter) {
        int moved = 0;
        for (int tank = 0; tank < src.getTanks() && moved < budget; tank++) {
            FluidStack in = src.getFluidInTank(tank);
            if (in.isEmpty() || !filter.test(in)) continue;
            FluidStack sim = src.drain(in.copyWithAmount(budget - moved), IFluidHandler.FluidAction.SIMULATE);
            if (sim.isEmpty() || !filter.test(sim)) continue;
            int fit = dst.fill(sim, IFluidHandler.FluidAction.SIMULATE);
            if (fit <= 0) continue;
            FluidStack real = src.drain(sim.copyWithAmount(fit), IFluidHandler.FluidAction.EXECUTE);
            if (real.isEmpty()) continue;
            int filled = dst.fill(real.copy(), IFluidHandler.FluidAction.EXECUTE);
            if (filled < real.getAmount()) {
                // the target took less than it promised: pour what is left back into the source instead of losing it
                src.fill(real.copyWithAmount(real.getAmount() - filled), IFluidHandler.FluidAction.EXECUTE);
            }
            moved += filled;
        }
        return moved;
    }

    @Override
    protected void saveAdditional(CompoundTag t, HolderLookup.Provider r) {
        super.saveAdditional(t, r);
        t.putInt("Frequency", frequency);
        writeSettings(t, r);
    }

    private void writeSettings(CompoundTag t, HolderLookup.Provider r) {
        if (configured) {
            t.putByteArray("Sides", sideMode.clone());
            t.putByteArray("Access", access.clone());
        }
        t.putByte("ItemMode", itemMode);
        t.putByte("FluidMode", fluidMode);
        t.putBoolean("EnergyOff", !energyOn);
        net.minecraft.nbt.ListTag il = new net.minecraft.nbt.ListTag();
        for (int i = 0; i < FILTER_ITEMS; i++)
            if (!itemFilter[i].isEmpty()) {
                CompoundTag e = (CompoundTag) itemFilter[i].save(r, new CompoundTag());
                e.putByte("Slot", (byte) i);
                il.add(e);
            }
        t.put("ItemFilter", il);
        net.minecraft.nbt.ListTag fl = new net.minecraft.nbt.ListTag();
        for (int i = 0; i < FILTER_FLUIDS; i++)
            if (!fluidFilter[i].isEmpty()) {
                CompoundTag e = (CompoundTag) fluidFilter[i].save(r, new CompoundTag());
                e.putByte("Slot", (byte) i);
                fl.add(e);
            }
        t.put("FluidFilter", fl);
    }

    @Override
    protected void loadAdditional(CompoundTag t, HolderLookup.Provider r) {
        super.loadAdditional(t, r);
        frequency = t.getInt("Frequency");
        readSettings(t, r);
    }

    private void readSettings(CompoundTag t, HolderLookup.Provider r) {
        byte[] sides = t.getByteArray("Sides"), acc = t.getByteArray("Access");
        configured = sides.length == 6;
        if (configured) System.arraycopy(sides, 0, sideMode, 0, 6);
        else java.util.Arrays.fill(sideMode, OFF);
        if (acc.length == 6) System.arraycopy(acc, 0, access, 0, 6);
        else java.util.Arrays.fill(access, (byte) 0);
        itemMode = t.getByte("ItemMode");
        fluidMode = t.getByte("FluidMode");
        energyOn = !t.getBoolean("EnergyOff");
        java.util.Arrays.fill(itemFilter, ItemStack.EMPTY);
        java.util.Arrays.fill(fluidFilter, FluidStack.EMPTY);
        for (net.minecraft.nbt.Tag e : t.getList("ItemFilter", net.minecraft.nbt.Tag.TAG_COMPOUND)) {
            CompoundTag c = (CompoundTag) e;
            int i = c.getByte("Slot");
            if (i >= 0 && i < FILTER_ITEMS) itemFilter[i] = ItemStack.parseOptional(r, c);
        }
        for (net.minecraft.nbt.Tag e : t.getList("FluidFilter", net.minecraft.nbt.Tag.TAG_COMPOUND)) {
            CompoundTag c = (CompoundTag) e;
            int i = c.getByte("Slot");
            if (i >= 0 && i < FILTER_FLUIDS) fluidFilter[i] = FluidStack.parseOptional(r, c);
        }
        java.util.Arrays.fill(itemCache, null);
        java.util.Arrays.fill(fluidCache, null);
        java.util.Arrays.fill(energyCache, null);
    }

    /** 1.4.3: the window shows the settings, so the client gets them. */
    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider r) {
        CompoundTag t = new CompoundTag();
        t.putInt("Frequency", frequency);
        writeSettings(t, r);
        return t;
    }

    @Override
    public net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> getUpdatePacket() {
        return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(this);
    }
}
