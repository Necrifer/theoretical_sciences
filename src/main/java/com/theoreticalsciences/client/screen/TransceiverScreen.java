package com.theoreticalsciences.client.screen;

import com.theoreticalsciences.logistics.TransceiverBlockEntity;
import com.theoreticalsciences.logistics.TransceiverMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

/**
 * 1.4.3: the settings of an Entangled Link, Relay or Transceiver. Six rows, one per block around it (send, receive or
 * off, and which face of that block), then the item and fluid filters and the energy switch.
 */
public class TransceiverScreen extends AbstractContainerScreen<TransceiverMenu> {
    private static final int ACCENT = 0x50D0FF, SEND = 0x60E08A, RECEIVE = 0xFFB050, OFF = 0x8090A0;
    /** Rows top to bottom. */
    private static final Direction[] ORDER = {Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
    private static final int ROW_Y = 18, ROW_H = 14, ITEMS_Y = 104, FLUIDS_Y = 137, CELL_X = 20;

    private final HoloButton[] mode = new HoloButton[6], face = new HoloButton[6];
    private HoloButton items, fluids, energy;

    public TransceiverScreen(TransceiverMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        imageWidth = TransceiverMenu.W;
        imageHeight = TransceiverMenu.INV_Y + 82;
        inventoryLabelX = CELL_X;
        inventoryLabelY = TransceiverMenu.INV_Y - 11;
    }

    private void press(int id) {
        if (minecraft != null && minecraft.gameMode != null) minecraft.gameMode.handleInventoryButtonClick(menu.containerId, id);
    }

    @Override
    protected void init() {
        super.init();
        for (int r = 0; r < 6; r++) {
            Direction d = ORDER[r];
            int y = topPos + ROW_Y + r * ROW_H;
            mode[r] = addRenderableWidget(HoloButton.of(leftPos + 104, y, 46, 13, Component.empty(), ACCENT, () -> press(d.ordinal()))
                    .tipKey("gui.theoreticalsciences.tx.mode_tip"));
            face[r] = addRenderableWidget(HoloButton.of(leftPos + 152, y, 40, 13, Component.empty(), ACCENT, () -> press(10 + d.ordinal()))
                    .tipKey("gui.theoreticalsciences.tx.face_tip"));
        }
        items = addRenderableWidget(HoloButton.of(leftPos + 104, topPos + ITEMS_Y, 88, 12, Component.empty(), ACCENT, () -> press(20))
                .tipKey("gui.theoreticalsciences.tx.filter_tip"));
        fluids = addRenderableWidget(HoloButton.of(leftPos + 104, topPos + FLUIDS_Y, 88, 12, Component.empty(), ACCENT, () -> press(21))
                .tipKey("gui.theoreticalsciences.tx.filter_tip"));
        energy = addRenderableWidget(HoloButton.of(leftPos + CELL_X + 6 * 18 + 4, topPos + FLUIDS_Y + 14, 192 - (CELL_X + 6 * 18 + 4), 16, Component.empty(), ACCENT, () -> press(22))
                .tipKey("gui.theoreticalsciences.tx.energy_tip"));
        refresh();
    }

    /** Button labels follow the block entity, which the server keeps up to date. */
    private void refresh() {
        TransceiverBlockEntity be = menu.be;
        if (be == null) return;
        for (int r = 0; r < 6; r++) {
            Direction d = ORDER[r];
            int m = be.mode(d);
            mode[r].setMessage(Component.translatable("gui.theoreticalsciences.tx.mode." + m));
            mode[r].accent(m == TransceiverBlockEntity.SEND ? SEND : m == TransceiverBlockEntity.RECEIVE ? RECEIVE : OFF);
            int a = be.access[d.ordinal()];
            face[r].setMessage(Component.translatable("gui.theoreticalsciences.tx.face." + a));
            face[r].accent(a == 0 ? OFF : ACCENT);
        }
        items.setMessage(Component.translatable("gui.theoreticalsciences.tx.filter." + be.itemMode));
        fluids.setMessage(Component.translatable("gui.theoreticalsciences.tx.filter." + be.fluidMode));
        energy.setMessage(Component.translatable(be.energyOn ? "gui.theoreticalsciences.tx.energy.on" : "gui.theoreticalsciences.tx.energy.off"));
        energy.accent(be.energyOn ? SEND : OFF);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        refresh();
    }

    @Override
    protected void renderBg(GuiGraphics g, float pt, int mx, int my) {
        int x = leftPos, y = topPos;
        float time = HoloStyle.time(pt);
        HoloStyle.window(g, x, y, imageWidth, imageHeight, ACCENT, HoloStyle.LATE, time, 14);
        HoloStyle.slots(g, x, y, menu.slots, 0, i -> false, ACCENT, false, time);
        g.drawManaged(() -> {
            for (int i = 0; i < TransceiverBlockEntity.FILTER_ITEMS; i++)
                HoloStyle.slot(g, x + CELL_X - 1 + i * 18, y + ITEMS_Y + 13, ACCENT, false, false, false, time);
            for (int i = 0; i < TransceiverBlockEntity.FILTER_FLUIDS; i++)
                HoloStyle.slot(g, x + CELL_X - 1 + i * 18, y + FLUIDS_Y + 13, ACCENT, false, false, false, time);
            // faint lines between the side rows and the filters
            g.fill(x + 8, y + ITEMS_Y - 3, x + imageWidth - 8, y + ITEMS_Y - 2, HoloStyle.argb(0x40, ACCENT));
        });
        HoloStyle.divider(g, x, y + inventoryLabelY - 3, imageWidth, x + inventoryLabelX, font.width(playerInventoryTitle), ACCENT);
        TransceiverBlockEntity be = menu.be;
        if (be == null) return;
        for (int i = 0; i < TransceiverBlockEntity.FILTER_ITEMS; i++) {
            ItemStack s = be.itemFilter[i];
            if (!s.isEmpty()) g.renderItem(s, x + CELL_X + i * 18, y + ITEMS_Y + 14);
        }
        for (int i = 0; i < TransceiverBlockEntity.FILTER_FLUIDS; i++) {
            FluidStack f = be.fluidFilter[i];
            if (!f.isEmpty()) fluid(g, f, x + CELL_X + i * 18, y + FLUIDS_Y + 14);
        }
    }

    private static void fluid(GuiGraphics g, FluidStack f, int x, int y) {
        var ext = IClientFluidTypeExtensions.of(f.getFluid());
        TextureAtlasSprite sp = net.minecraft.client.Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(ext.getStillTexture(f));
        int c = ext.getTintColor(f);
        g.blit(x, y, 0, 16, 16, sp, ((c >> 16) & 0xFF) / 255F, ((c >> 8) & 0xFF) / 255F, (c & 0xFF) / 255F, 1F);
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mx, int my) {
        g.drawString(font, title, titleLabelX + 2, titleLabelY - 1, HoloStyle.bright(ACCENT), false);
        TransceiverBlockEntity be = menu.be;
        if (be != null) {
            String ch = be.frequency == 0 ? Component.translatable("gui.theoreticalsciences.tx.no_channel").getString()
                    : Component.translatable("gui.theoreticalsciences.tx.channel", Integer.toHexString(be.frequency).toUpperCase()).getString();
            g.drawString(font, ch, imageWidth - 8 - font.width(ch), titleLabelY - 1, 0xFF8AB0C0, false);
            for (int r = 0; r < 6; r++) {
                Direction d = ORDER[r];
                var lvl = be.getLevel();
                BlockState st = lvl == null ? null : lvl.getBlockState(be.getBlockPos().relative(d));
                Component what = st == null || st.isAir() ? Component.translatable("gui.theoreticalsciences.tx.nothing") : st.getBlock().getName();
                String side = Component.translatable("gui.theoreticalsciences.tx.side." + d.getSerializedName()).getString() + ": ";
                int sy = ROW_Y + r * ROW_H + 3;
                g.drawString(font, side, 8, sy, HoloStyle.bright(ACCENT), false);
                String name = font.plainSubstrByWidth(what.getString(), 94 - font.width(side));
                g.drawString(font, name, 8 + font.width(side), sy, st == null || st.isAir() ? 0xFF607080 : 0xFFD0DCE4, false);
            }
        }
        g.drawString(font, Component.translatable("gui.theoreticalsciences.tx.items"), 8, ITEMS_Y + 2, HoloStyle.bright(ACCENT), false);
        g.drawString(font, Component.translatable("gui.theoreticalsciences.tx.fluids"), 8, FLUIDS_Y + 2, HoloStyle.bright(ACCENT), false);
        g.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, HoloStyle.mix(0x8899AA, ACCENT, 0.35F), false);
    }

    /** -1 when (mx, my) is on no filter cell; 30+i for item cell i, 40+i for fluid cell i. */
    private int cell(double mx, double my) {
        double rx = mx - leftPos - CELL_X, ry;
        if (rx < 0) return -1;
        int i = (int) (rx / 18);
        if (rx - i * 18 >= 16) return -1;
        ry = my - topPos - ITEMS_Y - 14;
        if (ry >= 0 && ry < 16 && i < TransceiverBlockEntity.FILTER_ITEMS) return 30 + i;
        ry = my - topPos - FLUIDS_Y - 14;
        if (ry >= 0 && ry < 16 && i < TransceiverBlockEntity.FILTER_FLUIDS) return 40 + i;
        return -1;
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int c = cell(mx, my);
        if (c >= 0 && (button == 0 || button == 1)) {
            press(c);
            if (minecraft != null)
                minecraft.getSoundManager().play(net.minecraft.client.resources.sounds.SimpleSoundInstance.forUI(com.theoreticalsciences.registry.QHSounds.UI_CLICK.get(), 1.0F, 0.6F));
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        super.render(g, mx, my, pt);
        renderTooltip(g, mx, my);
        int c = cell(mx, my);
        TransceiverBlockEntity be = menu.be;
        if (c < 0 || be == null || !menu.getCarried().isEmpty()) return;
        int cx = leftPos + CELL_X + (c % 10) * 18, cy = topPos + (c < 40 ? ITEMS_Y : FLUIDS_Y) + 14;
        g.fill(cx, cy, cx + 16, cy + 16, 0x60FFFFFF);
        java.util.List<Component> tip = new java.util.ArrayList<>();
        if (c < 40 && !be.itemFilter[c - 30].isEmpty()) tip.add(be.itemFilter[c - 30].getHoverName());
        if (c >= 40 && !be.fluidFilter[c - 40].isEmpty()) tip.add(be.fluidFilter[c - 40].getHoverName());
        tip.add(Component.translatable(c < 40 ? "gui.theoreticalsciences.tx.item_cell" : "gui.theoreticalsciences.tx.fluid_cell").withStyle(net.minecraft.ChatFormatting.GRAY));
        g.renderComponentTooltip(font, tip, mx, my);
    }
}
