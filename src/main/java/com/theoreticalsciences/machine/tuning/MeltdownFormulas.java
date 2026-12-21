package com.theoreticalsciences.machine.tuning;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.machine.physics.Expr;

import javax.annotation.Nullable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/**
 * 1.4.3: the formula each machine asks before it melts down on purpose (data/theoreticalsciences/ts_meltdown/formulas.json,
 * read from the mod jar on both sides, so the screen and the server agree; made by tools/meltdown_formulas.py).
 * <p>A puzzle is drawn from a seed: every input at random inside its range, rounded as it is shown, and the answer
 * worked out from those shown values. The client picks the seed and sends it back with the answer; the server draws
 * the same puzzle again and checks. Anything within 1 % (or the formula's own absolute tolerance) counts.
 */
public final class MeltdownFormulas {
    public record Var(String id, String sym, String name, String unit, double min, double max, int dp, int sig, @Nullable String below, List<Alt> alts) {}

    /** Another unit a value can be shown in: value in the formula's unit = shown * f + o. */
    public record Alt(String unit, double f, double o, int dp) {}

    public record Formula(String machine, String concept, String ask, String unit, String lhs, String rhs, Expr expr, double abs, List<Var> vars, boolean exact) {}

    /** 1.4.3: answers are asked to this many significant figures (one unit in the last of them either way counts). */
    public static final int SIG_FIGS = 3;

    /**
     * One drawn puzzle: the shown value of each input (as text, in order), the unit each is shown in, whether that is
     * not the unit the formula takes (so the player must convert it), and the answer.
     */
    public record Puzzle(Formula formula, List<String> shown, List<String> units, List<Boolean> converted, double answer) {
        public boolean anyConverted() {
            return converted.contains(Boolean.TRUE);
        }
    }

    /** How often a value that can be shown in another unit is. */
    private static final double CONVERT = 0.6;

    private static Map<String, Formula> formulas;

    private MeltdownFormulas() {}

    private static synchronized Map<String, Formula> all() {
        if (formulas != null) return formulas;
        Map<String, Formula> out = new HashMap<>();
        try (InputStream in = MeltdownFormulas.class.getResourceAsStream("/data/theoreticalsciences/ts_meltdown/formulas.json")) {
            if (in == null) throw new IllegalStateException("formulas.json is missing");
            JsonArray arr = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonArray();
            for (JsonElement e : arr) {
                JsonObject o = e.getAsJsonObject();
                String machine = o.get("machine").getAsString();
                try {
                    List<Var> vars = new ArrayList<>();
                    Map<String, Integer> slots = new LinkedHashMap<>();
                    for (JsonElement ve : o.getAsJsonArray("vars")) {
                        JsonObject v = ve.getAsJsonObject();
                        String id = v.get("id").getAsString();
                        slots.put(id, slots.size());
                        List<Alt> alts = new ArrayList<>();
                        if (v.has("alts"))
                            for (JsonElement ae : v.getAsJsonArray("alts")) {
                                JsonObject a = ae.getAsJsonObject();
                                alts.add(new Alt(a.get("unit").getAsString(), a.get("f").getAsDouble(), a.get("o").getAsDouble(), a.get("dp").getAsInt()));
                            }
                        vars.add(new Var(id, v.get("sym").getAsString(), v.get("name").getAsString(), v.get("unit").getAsString(),
                                v.get("min").getAsDouble(), v.get("max").getAsDouble(), v.get("dp").getAsInt(),
                                v.has("sig") ? v.get("sig").getAsInt() : 0,
                                v.has("below") ? v.get("below").getAsString() : null, List.copyOf(alts)));
                    }
                    Formula fm = new Formula(machine, o.get("concept").getAsString(), o.get("ask").getAsString(), o.get("unit").getAsString(),
                            o.get("lhs").getAsString(), o.get("rhs").getAsString(), Expr.parse(o.get("expr").getAsString(), slots),
                            o.has("abs") ? o.get("abs").getAsDouble() : 0, List.copyOf(vars), false);
                    out.put(machine, wholeNumbers(fm) ? new Formula(fm.machine(), fm.concept(), fm.ask(), fm.unit(), fm.lhs(), fm.rhs(), fm.expr(),
                            fm.abs(), fm.vars(), true) : fm);
                } catch (RuntimeException bad) {
                    TheoreticalSciences.LOGGER.error("Theoretical Sciences: meltdown formula for {} is broken: {}", machine, bad.getMessage());
                }
            }
        } catch (Exception e) {
            TheoreticalSciences.LOGGER.error("Theoretical Sciences: could not read the meltdown formulas", e);
        }
        formulas = out;
        return out;
    }

    /** A formula whose answer is always a whole number (whole inputs, whole result) is answered exactly, not to significant figures. */
    private static boolean wholeNumbers(Formula f) {
        for (Var v : f.vars()) if (v.dp() != 0 || v.sig() != 0 || !v.alts().isEmpty()) return false;
        for (long seed = 1; seed <= 40; seed++) {
            Puzzle p = draw(f, seed * 7919);
            if (p == null) return false;
            double a = p.answer();
            if (Math.abs(a) < 1 || Math.abs(a) > 1e9 || Math.abs(a - Math.rint(a)) > 1e-9) return false;
        }
        return true;
    }

    @Nullable
    public static Formula of(String machine) {
        return all().get(machine);
    }

    /** The puzzle a seed gives for this machine; null if it has no formula. Draws again (seed + 1, ...) if the answer is not a number. */
    @Nullable
    public static Puzzle draw(String machine, long seed) {
        Formula f = of(machine);
        return f == null ? null : draw(f, seed);
    }

    @Nullable
    private static Puzzle draw(Formula f, long seed) {
        for (int attempt = 0; attempt < 16; attempt++) {
            Random r = new Random(seed * 31 + attempt);
            int n = f.vars().size();
            double[] raw = new double[n], env = new double[n];
            Alt[] alt = new Alt[n];
            Map<String, Integer> index = new HashMap<>();
            for (int i = 0; i < n; i++) {
                Var v = f.vars().get(i);
                index.put(v.id(), i);
                double lo = v.min(), hi = v.max();
                if (v.below() != null && index.containsKey(v.below())) hi = Math.min(hi, env[index.get(v.below())] - 1);
                raw[i] = lo >= hi ? lo : lo + r.nextDouble() * (hi - lo);
                // 1.4.3: often shown in another unit, so it has to be converted before it goes into the formula
                if (!v.alts().isEmpty() && r.nextDouble() < CONVERT) alt[i] = v.alts().get(r.nextInt(v.alts().size()));
                env[i] = shownValue(raw[i], v, alt[i]);
            }
            // at least one value to convert, where the formula has any that can be
            boolean any = false;
            List<Integer> can = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                any |= alt[i] != null;
                if (!f.vars().get(i).alts().isEmpty()) can.add(i);
            }
            if (!any && !can.isEmpty()) {
                int i = can.get(r.nextInt(can.size()));
                Var v = f.vars().get(i);
                alt[i] = v.alts().get(r.nextInt(v.alts().size()));
                env[i] = shownValue(raw[i], v, alt[i]);
            }
            List<String> shown = new ArrayList<>(), units = new ArrayList<>();
            List<Boolean> conv = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                Var v = f.vars().get(i);
                if (alt[i] == null) {
                    shown.add(v.sig() > 0 ? sigFormat(env[i], v.sig()) : format(env[i], v.dp()));
                    units.add(v.unit());
                    conv.add(false);
                } else {
                    shown.add(format(Math.round(((env[i] - alt[i].o()) / alt[i].f()) * Math.pow(10, alt[i].dp())) / Math.pow(10, alt[i].dp()), alt[i].dp()));
                    units.add(alt[i].unit());
                    conv.add(true);
                }
            }
            double a = f.expr().eval(env);
            if (Double.isFinite(a)) return new Puzzle(f, List.copyOf(shown), List.copyOf(units), List.copyOf(conv), a);
        }
        return null;
    }

    /** The value, rounded as it is shown (in its own unit, or in the other one), back in the formula's unit. */
    private static double shownValue(double x, Var v, @Nullable Alt a) {
        if (a == null) {
            if (v.sig() > 0) return x == 0 ? 0 : new java.math.BigDecimal(x).round(new java.math.MathContext(v.sig())).doubleValue();
            double scale = Math.pow(10, v.dp());
            return Math.round(x * scale) / scale;
        }
        double scale = Math.pow(10, a.dp());
        double inAlt = Math.round(((x - a.o()) / a.f()) * scale) / scale;
        return inAlt * a.f() + a.o();
    }

    /** Whether {@code given} answers the puzzle: within 1 %, or within the formula's absolute tolerance. */
    public static boolean correct(Puzzle p, double given) {
        if (!Double.isFinite(given)) return false;
        return Math.abs(given - p.answer()) <= tolerance(p.answer(), p.formula().exact(), p.formula().abs());
    }

    /**
     * 1.4.3: how far off an answer may be: one unit in its third significant figure (so 4.56e-26 takes 4.55e-26 to
     * 4.57e-26), half a unit for a whole number answer, or the formula's own absolute tolerance near zero.
     */
    public static double tolerance(double answer, boolean exact, double abs) {
        double t = exact ? 0.5 : answer == 0 ? 0 : Math.pow(10, Math.floor(Math.log10(Math.abs(answer))) - (SIG_FIGS - 1));
        return Math.max(t, abs) * (1 + 1e-9) + 1e-300;
    }

    /** Reads what the player typed: plain numbers, a comma for the decimal point, and 3.2e9 or 3.2×10^9 for powers of ten. */
    public static double parse(String s) {
        String t = s.trim().replace(" ", "").replace(",", ".").replace("−", "-");
        t = t.replace("×10^", "e").replace("x10^", "e").replace("*10^", "e");
        try {
            return Double.parseDouble(t);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /** A value to {@code sig} significant figures: 0.0452, 3.20e26, 4.06e-21 (the screen typesets the e as × 10). */
    public static String sigFormat(double x, int sig) {
        if (x == 0) return "0";
        java.math.BigDecimal b = new java.math.BigDecimal(x).round(new java.math.MathContext(sig));
        int e = b.precision() - b.scale() - 1;
        if (e < -2 || e >= 5) {
            java.math.BigDecimal m = b.movePointLeft(e);
            return m.setScale(sig - 1, java.math.RoundingMode.HALF_UP).toPlainString() + "e" + e;
        }
        return b.setScale(Math.max(0, sig - 1 - e), java.math.RoundingMode.HALF_UP).toPlainString();
    }

    public static String format(double x, int dp) {
        return String.format(Locale.ROOT, "%." + Math.max(0, dp) + "f", x);
    }
}
