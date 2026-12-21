package com.theoreticalsciences.logistics;

import com.theoreticalsciences.registry.QHMenus;
import net.minecraft.core.Direction;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;

import javax.annotation.Nullable;

/**
 * 1.4.3: the settings window of an Entangled Link, Relay or Transceiver. It holds only the player's inventory (so an
 * item can be picked up and shown to a filter); the settings live in the block entity and reach the client with it.
 * Button ids: 0..5 cycle a side's mode, 10..15 the face used on that side, 20 items mode, 21 fluids mode, 22 energy,
 * 30..38 set an item filter slot from the carried item, 40..45 a fluid filter slot from the fluid the carried item holds.
 */
public class TransceiverMenu extends AbstractContainerMenu {
    public static final int W = 200, INV_Y = 184;
    @Nullable public final TransceiverBlockEntity be;

    public TransceiverMenu(int id, Inventory inv, @Nullable TransceiverBlockEntity be) {
        super(QHMenus.TRANSCEIVER.get(), id);
        this.be = be;
        int x0 = (W - 162) / 2 + 1;
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 9; c++) addSlot(new Slot(inv, c + r * 9 + 9, x0 + c * 18, INV_Y + r * 18));
        for (int c = 0; c < 9; c++) addSlot(new Slot(inv, c, x0 + c * 18, INV_Y + 58));
    }

    public static TransceiverMenu fromNetwork(int id, Inventory inv, RegistryFriendlyByteBuf buf) {
        var pos = buf.readBlockPos();
        return new TransceiverMenu(id, inv, inv.player.level().getBlockEntity(pos) instanceof TransceiverBlockEntity t ? t : null);
    }

    @Override
    public boolean clickMenuButton(Player p, int id) {
        if (be == null) return false;
        if (p.level().isClientSide) return true;      // the server changes it; the block entity brings it back
        Direction[] dirs = Direction.values();
        if (id >= 0 && id < 6) be.cycleMode(dirs[id], false);
        else if (id >= 10 && id < 16) be.cycleAccess(dirs[id - 10], false);
        else if (id == 20) be.cycleItemMode(false);
        else if (id == 21) be.cycleFluidMode(false);
        else if (id == 22) be.toggleEnergy();
        else if (id >= 30 && id < 30 + TransceiverBlockEntity.FILTER_ITEMS) be.setItemFilter(id - 30, getCarried());
        else if (id >= 40 && id < 40 + TransceiverBlockEntity.FILTER_FLUIDS) {
            ItemStack c = getCarried();
            if (c.isEmpty()) be.setFluidFilter(id - 40, FluidStack.EMPTY);
            else {
                FluidStack f = FluidUtil.getFluidContained(c).orElse(FluidStack.EMPTY);
                if (f.isEmpty()) return false;
                be.setFluidFilter(id - 40, f);
            }
        } else return false;
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack st = slot.getItem();
        ItemStack before = st.copy();
        boolean moved = index < 27 ? moveItemStackTo(st, 27, 36, false) : moveItemStackTo(st, 0, 27, false);
        if (!moved) return ItemStack.EMPTY;
        slot.setChanged();
        return before;
    }

    @Override
    public boolean stillValid(Player p) {
        return be != null && !be.isRemoved() && p.distanceToSqr(be.getBlockPos().getCenter()) < 64;
    }
}
