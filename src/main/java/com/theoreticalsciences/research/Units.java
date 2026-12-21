package com.theoreticalsciences.research;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 1.4.2: other units a research value can be given in, so the player has to convert it before it fits the formula.
 * Only SI units with their usual prefixes and widely used units. value in the usual unit = shown * f + o.
 */
public final class Units {
    public record Alt(String unit, double f, double o) {}

    private static final Map<String, List<Alt>> ALT = new LinkedHashMap<>();

    private static void add(String usual, Object... alts) {
        List<Alt> l = new ArrayList<>();
        for (int i = 0; i < alts.length; i += 3) l.add(new Alt((String) alts[i], ((Number) alts[i + 1]).doubleValue(), ((Number) alts[i + 2]).doubleValue()));
        ALT.put(usual, List.copyOf(l));
    }

    static {
        add("K", "°C", 1, 273.15);
        add("°C", "K", 1, -273.15);
        add("m", "cm", 0.01, 0, "mm", 0.001, 0, "km", 1000, 0, "µm", 1e-6, 0);
        add("km", "m", 0.001, 0);
        add("cm", "mm", 0.1, 0, "m", 100, 0);
        add("mm", "µm", 0.001, 0, "cm", 10, 0);
        add("µm", "nm", 0.001, 0, "mm", 1000, 0);
        add("nm", "µm", 1000, 0, "Å", 0.1, 0, "pm", 0.001, 0);
        add("Å", "nm", 10, 0, "pm", 0.01, 0);
        add("m²", "cm²", 1e-4, 0, "mm²", 1e-6, 0, "km²", 1e6, 0);
        add("m³", "L", 0.001, 0, "cm³", 1e-6, 0);
        add("mL", "L", 1000, 0, "cm³", 1, 0);
        add("cm³", "mL", 1, 0, "L", 1000, 0);
        add("m/s", "km/h", 1 / 3.6, 0, "km/s", 1000, 0, "cm/s", 0.01, 0);
        add("km/s", "m/s", 0.001, 0);
        add("cm/s", "m/s", 100, 0, "mm/s", 0.1, 0);
        add("kg", "g", 0.001, 0, "t", 1000, 0);
        add("g", "kg", 1000, 0, "mg", 0.001, 0);
        add("mg", "g", 1000, 0, "µg", 0.001, 0);
        add("kg/m³", "g/cm³", 1000, 0, "g/L", 1, 0);
        add("g/cm³", "kg/m³", 0.001, 0, "g/mL", 1, 0);
        add("kg/mol", "g/mol", 0.001, 0);
        add("g/mol", "kg/mol", 1000, 0);
        add("s", "ms", 0.001, 0, "min", 60, 0);
        add("rad", "°", Math.PI / 180, 0);
        add("T", "mT", 0.001, 0, "G", 1e-4, 0);
        add("Pa", "kPa", 1000, 0, "mmHg", 133.322, 0, "bar", 1e5, 0, "atm", 101325, 0);
        add("atm", "kPa", 1 / 101.325, 0, "mmHg", 1 / 760.0, 0, "bar", 1 / 1.01325, 0);
        add("GPa", "MPa", 0.001, 0);
        add("Pa·s", "mPa·s", 0.001, 0);
        add("J", "kJ", 1000, 0, "mJ", 0.001, 0);
        add("J/mol", "kJ/mol", 1000, 0, "kcal/mol", 4184, 0);
        add("W", "kW", 1000, 0, "mW", 0.001, 0, "MW", 1e6, 0);
        add("V", "mV", 0.001, 0, "kV", 1000, 0);
        add("N", "kN", 1000, 0, "mN", 0.001, 0);
        add("eV", "keV", 1000, 0, "meV", 0.001, 0);
        add("MeV", "keV", 0.001, 0, "GeV", 1000, 0);
        add("GeV", "MeV", 0.001, 0, "TeV", 1000, 0);
        add("mol", "mmol", 0.001, 0);
        add("mol/L", "mM", 0.001, 0, "µM", 1e-6, 0);
        add("mM", "µM", 0.001, 0, "mol/L", 1000, 0);
        add("µM", "nM", 0.001, 0, "mM", 1000, 0);
        add("ppm", "%", 1e4, 0, "ppb", 0.001, 0);
    }

    /** Usual units, longest first, so "m/s" is read before "m". */
    private static final List<String> KEYS = ALT.keySet().stream().sorted(Comparator.comparingInt(String::length).reversed()).toList();

    private Units() {}

    public static List<Alt> alts(String usual) {
        return ALT.getOrDefault(usual, List.of());
    }

    /** The known unit that starts at {@code at} in {@code text} and ends there (not part of a longer word), or null. */
    public static String unitAt(String text, int at) {
        for (String k : KEYS) {
            if (!text.startsWith(k, at)) continue;
            int end = at + k.length();
            if (end < text.length()) {
                char c = text.charAt(end);
                if (Character.isLetterOrDigit(c) || "²³⁻¹·/^_(µ°".indexOf(c) >= 0) continue;
            }
            return k;
        }
        return null;
    }
}
