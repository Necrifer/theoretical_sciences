// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

final class Hardware {
    static String model(String var0, String var1, String var2, double var3, double var5, double var7) {
        if (var1.equals("link")) {
            return "shaft";
        } else if (var1.equals("leaf")) {
            return "bud";
        } else if (var1.startsWith("mesh_")) {
            return var1.substring(5);
        } else {
            switch (var2) {
                case "steel":
                case "ceramic":
                case "rim":
                case "alloy":
                case "copper":
                case "gold":
                case "bus":
                case "graphite":
                case "lens":
                case "solar":
                    if (var1.equals("roller")) {
                        return "motor";
                    } else if (var1.equals("taper")) {
                        return !var0.equals("drill") && !var0.equals("core") ? "bell" : "prism";
                    } else if (var1.equals("round")) {
                        if (var2.equals("lens")) {
                            return "objective";
                        } else if (var0.equals("escapement") && var2.equals("alloy")) {
                            return "gear";
                        } else if (var2.equals("copper") && var3 > var5 * 2.7) {
                            return "winding";
                        } else if (var5 > 3.0 * var3) {
                            return "shaft";
                        } else if (var3 < 0.29) {
                            return "shaft";
                        } else {
                            if (var5 > var3 * 0.58) {
                                return "motor";
                            }

                            return "bearing";
                        }
                    } else if (!var1.equals("plate") && !var1.equals("hinge")) {
                        return "";
                    } else if (var0.equals("invert") && var2.equals("ceramic")) {
                        return "";
                    } else if ((var0.equals("press") || var0.equals("crucible") || var0.equals("anvil")) && var2.equals("graphite")) {
                        return "jaw";
                    } else if (var1.equals("hinge")) {
                        return !var0.equals("mirror") && !var0.equals("sail") ? "fin" : "beam";
                    } else if ((var0.equals("shutter") || var0.equals("iris") || var0.equals("lens") || var0.equals("detector")) && var5 < 0.3) {
                        return "blade";
                    } else {
                        if (!var0.equals("turbine") && !var0.equals("habitat") && !var0.equals("mix")) {
                            if (!var2.equals("bus") && !var2.equals("solar") && !var2.equals("lens")) {
                                if (Math.max(var3, Math.max(var5, var7)) > 4.0 * Math.min(var3, Math.min(var5, var7))) {
                                    return "beam";
                                }

                                if ((var0.equals("register") || var0.equals("compile") || var0.equals("printer")) && var2.equals("rim")) {
                                    return "slider";
                                }

                                return "housing";
                            }

                            return "beam";
                        }

                        return "fin";
                    }
                default:
                    return "";
            }
        }
    }
}
