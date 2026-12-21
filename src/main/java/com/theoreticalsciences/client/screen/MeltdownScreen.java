package com.theoreticalsciences.client.screen;

import com.theoreticalsciences.machine.ControllerBlockEntity;
import com.theoreticalsciences.machine.tuning.MeltdownFormulas;
import com.theoreticalsciences.network.MeltdownPayload;
import com.theoreticalsciences.research.FormExpr;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.neoforged.neoforge.network.PacketDistributor;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * 1.4.2: Initiate Meltdown. Shows the machine's own formula with freshly drawn values; the right answer (within 1 %)
 * makes its containment fail at once. A wrong one draws new values. Not part of progression: it is there for packs.
 */
public class MeltdownScreen extends Screen {
    private static final int ACCENT = 0xFF3050;
    private static final int W = 320;
    private final Screen parent;
    private final ControllerBlockEntity be;
    private long seed;
    @Nullable
    private MeltdownFormulas.Puzzle puzzle;
    private EditBox answer;
    private Component feedback = Component.empty();
    private int H = 220;
    private List<FormattedCharSequence> conceptLines = List.of();

    public MeltdownScreen(Screen parent, ControllerBlockEntity be) {
        super(Component.translatable("gui.theoreticalsciences.meltdown_title", Component.translatable("block.theoreticalsciences." + be.type.id())));
        this.parent = parent;
        this.be = be;
        draw(new java.util.Random().nextLong());
    }

    private void draw(long s) {
        seed = s;
        puzzle = MeltdownFormulas.draw(be.type.id(), s);
    }

    private int x() {
        return (width - W) / 2;
    }

    private int y() {
        return Math.max(4, (height - H) / 2);
    }

    @Override
    protected void init() {
        if (puzzle == null) {
            H = 80;
            addRenderableWidget(HoloButton.of(x() + W / 2 - 40, y() + H - 24, 80, 16, Component.translatable("gui.theoreticalsciences.meltdown_cancel"), ACCENT, this::onClose));
            return;
        }
        conceptLines = font.split(Component.literal(puzzle.formula().concept()), W - 20);
        int rows = puzzle.formula().vars().size();
        H = 44 + conceptLines.size() * 10 + 34 + 14 + rows * 14 + 64 + 22;
        int x = x(), y = y();
        int ay = y + H - 62;
        String typed = answer == null ? "" : answer.getValue();
        answer = new EditBox(font, x + 10, ay, 150, 16, Component.translatable("gui.theoreticalsciences.meltdown_answer"));
        answer.setMaxLength(32);
        answer.setValue(typed);
        answer.setHint(Component.translatable("gui.theoreticalsciences.meltdown_answer").withStyle(ChatFormatting.DARK_GRAY));
        addRenderableWidget(answer);
        setInitialFocus(answer);
        addRenderableWidget(HoloButton.of(x + W - 170, y + H - 24, 80, 16, Component.translatable("gui.theoreticalsciences.meltdown_confirm").withStyle(ChatFormatting.RED),
                ACCENT, this::submit));
        addRenderableWidget(HoloButton.of(x + W - 86, y + H - 24, 76, 16, Component.translatable("gui.theoreticalsciences.meltdown_cancel"), 0x909090, this::onClose));
    }

    private void submit() {
        if (puzzle == null) return;
        double a = MeltdownFormulas.parse(answer.getValue());
        if (Double.isNaN(a)) {
            feedback = Component.translatable("gui.theoreticalsciences.meltdown_unreadable").withStyle(ChatFormatting.GOLD);
            return;
        }
        if (!MeltdownFormulas.correct(puzzle, a)) {
            // the containment holds: new values, a fresh try
            feedback = Component.translatable("gui.theoreticalsciences.meltdown_wrong").withStyle(ChatFormatting.GOLD);
            draw(seed + 7919);
            answer.setValue("");
            return;
        }
        PacketDistributor.sendToServer(new MeltdownPayload(be.getBlockPos(), seed, a));
        minecraft.setScreen(null);
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if ((key == 257 || key == 335) && answer != null && answer.isFocused()) {     // Enter submits
            submit();
            return true;
        }
        // while typing the answer, letters go to it (so 'E' does not close the screen)
        if (answer != null && answer.isFocused() && key != 256) return answer.keyPressed(key, scan, mods) || true;
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent instanceof MachineScreen ? parent : null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void renderBackground(GuiGraphics g, int mx, int my, float pt) {
        super.renderBackground(g, mx, my, pt);
        HoloStyle.window(g, x(), y(), W, H, ACCENT, HoloStyle.LATE, HoloStyle.time(pt), 14);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        super.render(g, mx, my, pt);
        int x = x(), y = y();
        g.drawString(font, title, x + 10, y + 6, HoloStyle.bright(ACCENT), false);
        if (puzzle == null) {
            g.drawString(font, Component.translatable("gui.theoreticalsciences.meltdown_none"), x + 10, y + 26, 0xFFC0B0B0, false);
            return;
        }
        MeltdownFormulas.Formula f = puzzle.formula();
        g.drawString(font, Component.translatable("gui.theoreticalsciences.meltdown_warning"), x + 10, y + 18, 0xFFC04040, false);
        int ty = y + 34;
        for (FormattedCharSequence line : conceptLines) {
            g.drawString(font, line, x + 10, ty, 0xFFC8B8B8, false);
            ty += 10;
        }
        // the formula, typeset as the consoles print it
        ty += 6;
        MathTypeset.Box eq = MathTypeset.equation(font, FormExpr.tokens(f.lhs()), FormExpr.tokens(f.rhs()), 1.15F, W - 24);
        if (eq != null) {
            float ex = x + (W - eq.w) / 2F;
            MathTypeset.draw(g, font, eq, ex, ty + eq.asc, W - 24, 0xFFFFE0E0);
            ty += (int) Math.ceil(eq.h()) + 8;
        } else {
            g.drawString(font, f.lhs() + " = " + f.rhs(), x + 10, ty, 0xFFFFE0E0, false);
            ty += 18;
        }
        g.drawString(font, Component.translatable("gui.theoreticalsciences.meltdown_where"), x + 10, ty, 0xFF907070, false);
        if (puzzle.anyConverted()) {
            Component c = Component.translatable("gui.theoreticalsciences.meltdown_convert");
            g.drawString(font, font.plainSubstrByWidth(c.getString(), W - 30 - font.width(Component.translatable("gui.theoreticalsciences.meltdown_where"))),
                    x + 16 + font.width(Component.translatable("gui.theoreticalsciences.meltdown_where")), ty, 0xFFFFB060, false);
        }
        ty += 12;
        for (int i = 0; i < f.vars().size(); i++) {
            MeltdownFormulas.Var v = f.vars().get(i);
            String shown = puzzle.shown().get(i);
            List<String> val = new ArrayList<>();
            if (shown.startsWith("-")) {
                val.add("-");
                val.add(shown.substring(1));
            } else val.add(shown);
            MathTypeset.Box b = MathTypeset.equation(font, FormExpr.tokens(v.sym()), val, 1F, 150);
            float bw = 0;
            if (b != null) {
                MathTypeset.draw(g, font, b, x + 16, ty + 8, 150, 0xFFFFD0C0);
                bw = b.w;
            } else {
                g.drawString(font, v.sym() + " = " + shown, x + 16, ty + 1, 0xFFFFD0C0, false);
                bw = font.width(v.sym() + " = " + shown);
            }
            int tx = x + 16 + (int) bw + 4;
            String unit = puzzle.units().get(i);
            if (puzzle.converted().get(i)) {
                // 1.4.2: shown in another unit; the arrow names the unit the formula takes
                g.drawString(font, unit, tx, ty + 1, 0xFFFFB060, false);
                tx += font.width(unit) + 3;
                String to = "\u2192 " + v.unit();
                g.drawString(font, to, tx, ty + 1, 0xFF7A6A6A, false);
                tx += font.width(to) + 6;
                g.drawString(font, font.plainSubstrByWidth(v.name(), Math.max(0, x + W - 10 - tx)), tx, ty + 1, 0xFF9A8A8A, false);
            } else {
                String rest = (unit.isEmpty() ? "" : unit + "  ") + v.name();
                g.drawString(font, font.plainSubstrByWidth(rest, x + W - 10 - tx), tx, ty + 1, 0xFF9A8A8A, false);
            }
            ty += 14;
        }
        int ay = y + H - 62;
        Component find = f.unit().isEmpty() ? Component.translatable("gui.theoreticalsciences.meltdown_find_plain", f.ask())
                : Component.translatable("gui.theoreticalsciences.meltdown_find", f.ask(), f.unit());
        g.drawString(font, font.plainSubstrByWidth(find.getString(), W - 20), x + 10, ay - 13, 0xFFFFC080, false);
        g.drawString(font, f.unit(), x + 166, ay + 4, 0xFFC8B8B8, false);
        g.drawString(font, Component.translatable("gui.theoreticalsciences.meltdown_hint"), x + 10, ay + 20, 0xFF706060, false);
        g.drawString(font, feedback, x + 10, ay + 31, 0xFFFFC080, false);
    }
}
