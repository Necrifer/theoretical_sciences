// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

import com.theoreticalsciences.client.render.Tesseract4D;

final class WorkCycle {
    static final double T = Math.PI * 2;
    final WorkCycle.Sink out;
    final double t;
    final double p;
    final Flow flow;

    static double frac(double var0) {
        return var0 - Math.floor(var0);
    }

    static double ease(double var0) {
        var0 = Math.max(0.0, Math.min(1.0, var0));
        return var0 * var0 * (3.0 - 2.0 * var0);
    }

    static double ramp(double var0, double var2, double var4) {
        return ease((var0 - var2) / (var4 - var2));
    }

    static double ram(double var0) {
        return 2.58 * ramp(var0, 0.12, 0.39) * (1.0 - ramp(var0, 0.57, 0.8));
    }

    static double pulse(double var0) {
        return Math.sin(Math.PI * var0);
    }

    WorkCycle(WorkCycle.Sink var1, double var2, double var4, Flow var6) {
        this.out = var1;
        this.t = var2;
        this.p = var4;
        this.flow = var6;
    }

    void put(String var1, String var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
        if (Math.min(var9, Math.min(var11, var13)) > 0.003) {
            this.out.part(var1, var2, var3, var5, var7, var9, var11, var13, var15);
        }
    }

    void box(String var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
        this.put("plate", var1, var2, var4, var6, var8, var10, var12, var14);
    }

    void turn(String var1, double var2, double var4, double var6, double var8, double var10, double var12) {
        this.put("round", var1, var2, var4, var6, 2.0 * var8, var10, 2.0 * var8, var12);
    }

    void tube(String var1, double var2, double var4, double var6) {
        this.turn(var1, 0.0, var4 + var6 * 0.5, 0.0, var2, var6, 0.0);
    }

    void hub(double var1, double var3) {
        this.tube("graphite", var1, 0.0, var3 * 0.65);
        this.tube("rim", var1 * 0.9, var3 * 0.64, var3 * 0.36);
    }

    void teeth(int var1, String var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
        for (int var17 = 0; var17 < var1; var17++) {
            double var18 = var13 + (double)var17 * (Math.PI * 2) / (double)var1;
            this.box(var2, var3 * Math.cos(var18), var5, var3 * Math.sin(var18), var7, var9, var11, var18 + var15);
        }
    }

    void stack(String var1, double var2, double var4, double var6) {
        this.put("stack", var1, 0.0, var2, 0.0, var4, var4, var4, var6);
    }

    void machine(WorkCycle.Site var1, int var2) {
        double var3 = Math.min(var1.radius, 2.1);
        double var5 = var1.reach;
        double var7 = this.flow.load;
        double var9 = this.flow.stroke(1, (double)(var2 % 7) / 7.0);
        String var11 = var1.tool;
        switch (var11) {
            case "culture":
            case "grow":
                this.put("mesh_race", "ceramic", 0.0, 0.12, 0.0, 0.92, 0.18, 0.92, this.t * 0.42);
                double var31 = 0.2 + 0.42 * var9;
                this.put("mesh_prism", "lens", 0.0, var31 * 0.5 + 0.08, 0.0, 0.39, var31, 0.39, this.t * 0.66);
                this.teeth(5, "gold", 0.31, 0.15, 0.12, 0.21, 0.08, this.t * 0.42, 0.2);
                break;
            case "fruit":
                double var30 = 0.34 + 0.66 * ramp(this.p, 0.08 + 0.004 * (double)var1.y, 0.33 + 0.004 * (double)var1.y) * (1.0 - ramp(this.p, 0.76, 0.99));
                double var34 = 0.59 * Math.min(var5, 4.0) * var30;
                double var35 = 0.46 + 0.28 * var30;

                for (byte var19 = -1; var19 <= 1; var19 += 2) {
                    this.put("hinge", "bark", 0.0, 0.69 * var34, (double)var19 * 0.22 * var30, 0.105, 0.59 * var34, 0.11, (double)var19 * var35);
                    this.put("mesh_prism", "optic", 0.0, 0.91 * var34, (double)var19 * 0.42 * var30, 0.32 * var30, 0.68 * var30, 0.32 * var30, this.t * 0.24);
                }
                break;
            case "reflux":
            case "condenser":
                double var29 = Math.min(var5 * 0.72, 2.8);
                this.put("mesh_auger", "copper", 0.0, var29 * 0.5 + 0.14, 0.0, var3 * 1.94, var29, var3 * 1.94, 0.0);
                this.put("mesh_impeller", "ceramic", 0.0, 0.18, 0.0, var3 * 1.55, 0.18, var3 * 1.55, this.t * 1.2);
                break;
            case "joint":
            case "tear":
            case "split":
                if (var1.tool.equals("joint") && var2 == 0) {
                    this.projection(var1);
                }

                double var28 = var1.tool.equals("joint") ? 1.32 : 0.2;
                this.put("roller", "rim", 0.0, var28, 0.0, 0.4, 0.97, 0.4, var9 * 1.5);
                break;
            case "anvil":
                double var27 = 3.9 * var7;
                this.put("mesh_race", "copper", 0.0, 0.5 + var27 * 0.5, 0.0, 3.45, 0.34, 3.45, this.t);
                this.teeth(6, "alloy", 1.35, 0.5 + var27 * 0.5, 0.59, 0.22, 0.22, this.t, 0.0);
                break;
            case "injector":
            case "exhaust":
            case "scoop":
            case "nozzle":
            case "spray":
                double var26 = var1.tool.equals("injector") ? 1.13 : Math.min(1.25, var3);
                this.put("mesh_race", "copper", 0.0, 0.47, 0.0, 1.87 * var26, 0.24, 1.87 * var26, var9 * 1.8);
                if (var5 > 2.0) {
                    double var33 = 0.35 + var9 * 0.39;

                    for (int var17 = 0; var17 < 6; var17++) {
                        double var18 = (Math.PI * 2) * (double)var17 / 6.0;
                        this.put(
                            "mesh_fin",
                            "rim",
                            var33 * var26 * Math.cos(var18),
                            0.65,
                            var33 * var26 * Math.sin(var18),
                            0.56 * var26,
                            0.19,
                            0.24 * var26,
                            var18 + var9 * 0.87
                        );
                    }
                }
                break;
            case "iris":
            case "lens":
            case "detector":
            case "probe":
            case "shutter":
                double var25 = var1.tool.equals("shutter") ? 2.25 : var3;
                double var32 = var1.tool.equals("shutter") ? Math.min(11.0, var5 * 0.4) : 0.26;
                this.put("mesh_race", "steel", 0.0, var32, 0.0, 2.08 * var25, 0.22, 2.08 * var25, var9 * 0.69);
                break;
            case "collector":
            case "siphon":
            case "vacuum":
            case "capture":
                double var24 = Math.min(var5, 4.0) * 0.74;
                this.put("mesh_race", "alloy", 0.0, var24, 0.0, 2.0 * var3, 0.27, 2.0 * var3, this.t * 0.28);
                this.put("mesh_auger", "copper", 0.0, var24 * 0.52, 0.0, 1.22 * var3, var24 * 0.82, 1.22 * var3, -this.t * 2.0);
                break;
            case "printer":
                double var23 = 2.55 * this.flow.stroke(3, 0.24);

                for (byte var15 = -1; var15 <= 1; var15 += 2) {
                    this.put("mesh_auger", "rim", (double)var15 * 0.66, 1.52, 0.0, 0.33, 2.75, 0.33, var23 * 5.0);
                    this.turn("graphite", (double)var15 * 0.66, 1.5, 0.0, 0.08, 2.89, 0.0);
                    this.put("mesh_slider", "ceramic", (double)var15 * 0.66, var23 + 0.39, 0.0, 0.41, 0.3, 0.62, 0.0);
                }
                break;
            case "register":
            case "compile":
                double var22 = Math.min(var5 * 0.75, 4.76);
                this.put("mesh_race", "gold", 0.0, 0.19 + (var22 - 0.29) * this.flow.scan(var2), 0.0, 1.06, 0.19, 1.06, this.flow.scan(var2) * Math.PI);
                break;
            case "mix":
                this.put("mesh_impeller", "gold", 0.0, 1.71, 0.0, 3.96, 0.43, 3.96, -this.t * 1.12);
                this.put("mesh_race", "ceramic", 0.0, 0.36, 0.0, 4.99, 0.43, 4.99, this.t * 0.3);
                break;
            case "feed0":
            case "feed1":
            case "feed2":
            case "feed3":
            case "feed4":
                this.put("mesh_impeller", "gold", 0.0, 0.15, 0.0, 0.74, 0.21, 0.74, this.t * 2.1 + (double)var2);
                break;
            case "genesis":
            case "socket":
            case "pedestal":
                this.put("mesh_flywheel", "ceramic", 0.0, 0.21, 0.0, 1.77 * Math.min(var3, 1.22), 0.19, 1.77 * Math.min(var3, 1.22), var9 * Math.PI);
                break;
            case "turbine":
            case "rotor":
                this.put("mesh_race", "steel", 0.0, 0.26, 0.0, 2.0 * Math.min(var3, 1.27), 0.44, 2.0 * Math.min(var3, 1.27), 0.0);
                break;
            case "neutron":
                double var21 = 1.45 + 2.77 * ramp(this.p, 0.15, 0.55) * (1.0 - ramp(this.p, 0.68, 0.89));
                this.put("mesh_race", "gold", 0.0, var21, 0.0, 4.35, 0.35, 4.35, this.t * 0.84);
                this.put("mesh_flywheel", "steel", 0.0, var21 * 0.64, 0.0, 3.68, 0.32, 3.68, -this.t * 1.2);
                break;
            case "drill":
            case "core":
                double var20 = 0.38 + Math.min(3.65, var5 * 0.55) * var7;
                this.put("mesh_auger", "steel", 0.0, 0.13 + var20 * 0.5, 0.0, Math.min(var3, 0.82) * 1.64, var20, Math.min(var3, 0.82) * 1.64, this.t * 3.0);
                break;
            case "escapement":
                double var13 = Math.min(var3, 1.6);
                this.put("mesh_gear", "copper", 0.0, 0.19, 0.0, 1.43 * var13, 0.2, 1.43 * var13, -this.t * 0.65);
        }
    }

    void projection(WorkCycle.Site var1) {
        double var2 = 17.5 - (double)var1.x;
        double var4 = (double)(var1.z - 18);
        double var6 = 10.5 - (double)var1.y;
        double var8 = 1.16 + 1.95 * this.flow.load;
        float[][] var10 = Tesseract4D.project((float)(this.t + 0.86 * this.flow.load), 3.5F);

        for (int var11 = 0; var11 < var10.length; var11++) {
            double var12 = 0.16 + 0.12 * this.flow.stroke(1, (double)(var11 % 8) / 8.0);
            this.put(
                "mesh_prism",
                var11 < 8 ? "optic" : "gold",
                var2 + var8 * (double)var10[var11][0],
                var4 + var8 * (double)var10[var11][1],
                var6 + var8 * (double)var10[var11][2],
                var12,
                var12,
                var12,
                this.t
            );
        }

        for (int[] var14 : Tesseract4D.EDGES) {
            float[] var15 = var10[var14[0]];
            float[] var16 = var10[var14[1]];
            double var17 = (double)(var16[0] - var15[0]);
            double var19 = (double)(var16[1] - var15[1]);
            double var21 = (double)(var16[2] - var15[2]);
            double var23 = Math.sqrt(var17 * var17 + var19 * var19 + var21 * var21);
            if (!(var23 < 0.003)) {
                double var25 = Math.acos(Math.max(-1.0, Math.min(1.0, var19 / var23)));
                this.put(
                    "link",
                    var14[1] - var14[0] == 8 ? "arc" : "rim",
                    var2 + var8 * (double)(var15[0] + var16[0]) * 0.5,
                    var4 + var8 * (double)(var15[1] + var16[1]) * 0.5,
                    var6 + var8 * (double)(var15[2] + var16[2]) * 0.5,
                    0.082,
                    var8 * var23,
                    0.01 + var25,
                    Math.atan2(var21, var17)
                );
            }
        }
    }

    void work(WorkCycle.Site var1, int var2, double var3) {
        double var5 = Math.min(var1.radius, 2.25);
        double var7 = Math.min(var1.reach, 4.0);
        double var9 = (double)var2 * 2.39996;
        double var11 = frac(this.t * 0.34 + 0.5 * (double)var1.y / 32.0);
        double var13 = pulse(var11);
        double var15 = ramp(this.p, 0.1, 0.76);
        double var17 = ramp(this.p, 0.74, 0.94);
        double var19 = this.flow.reset;
        double var21 = this.flow.load;
        double var23 = (0.5 - 0.5 * Math.cos((Math.PI * 2) * var11)) * (0.18 + 0.82 * this.flow.load);
        String var25 = var1.tool;
        this.machine(var1, var2);
        switch (var25) {
            case "press":
                double var79 = Math.max(0.45, var1.reach - var3);
                double var104 = Math.min(var5, var1.block.equals("press_ram") ? 0.95 : 2.1);
                boolean var135 = var1.block.equals("press_ram");
                double var152 = var135 ? 0.16 : 0.29;
                double var168 = var135 ? ramp(var3, 2.8, 5.0) : ramp(var3, 1.15, 2.6);
                double var176 = var79 - var152;
                double var178 = var135 ? 0.29 : var1.reach - 4.55;
                double var179 = var17 * var19 * (1.0 - var168);
                this.box("graphite", 0.0, var152 * 0.5, 0.0, 1.86 * var104, var152, 1.86 * var104, 0.0);
                this.tube("rim", 0.76 * var104, var152, var178 * 0.48);
                this.tube("copper", 0.69 * var104, var152 + var178 * 0.48, var178 * 0.22);
                this.tube("alloy", 0.64 * var104, var152 + var178 * 0.7, var178 * 0.3);
                this.box("steel", 0.0, var79 - var152 * 0.5, 0.0, 1.9 * var104, var152, 1.9 * var104, 0.0);

                for (byte var180 = -1; var180 <= 1; var180 += 2) {
                    this.box("graphite", (double)var180 * 0.73 * var104, var176 - 0.11, 0.0, 0.16 * var104, 0.22, 1.85 * var104, 0.0);

                    for (byte var44 = -1; var44 <= 1; var44 += 2) {
                        double var182 = Math.min(var79 - 2.0 * var152, var135 ? 0.61 : 1.64);
                        this.turn("gold", (double)var180 * 0.81 * var104, var176 - var182 / 2.0, (double)var44 * 0.76 * var104, 0.082 * var104, var182, 0.0);
                    }
                }

                double var181 = Math.min(var135 ? 1.32 : 1.72, Math.max(0.03, var176 - var152 - var178));
                double var183 = var104 * (0.38 + 0.22 * var168);

                for (int var184 = 0; var184 < 3; var184++) {
                    double var48 = var181 / 3.0;
                    this.turn(
                        var184 == 1 ? "hot" : "alloy",
                        0.0,
                        var176 - ((double)var184 + 0.5) * var48,
                        0.0,
                        var183 * (var184 == 1 ? 1.05 : 0.97),
                        var48 * 0.995,
                        Math.PI / 8
                    );
                }

                double var185 = var104 * (0.68 + 0.88 * var179);
                this.box("rim", 0.0, var176 - 0.035, var185, 0.98 * var104, 0.085, var104 * (0.74 + var179), 0.0);
                if (var2 == 0 || var135 || this.flow.fill > 0.1) {
                    double var186 = 0.7 * var104 * (var2 != 0 && !var135 ? this.flow.fill : var19) * (1.0 - var168);
                    this.put(
                        "stack",
                        this.p < 0.66 ? "input" : "output",
                        0.0,
                        var176 - 0.1 - var186 * 0.48,
                        var185 + 0.28 * var104,
                        var186,
                        var186,
                        var186,
                        this.t * 0.45
                    );
                }
                break;
            case "reflux":
                double var78 = Math.min(var5, 2.4);
                double var103 = 0.07 + 0.48 * this.flow.stroke(1, 1.0 - (double)var1.y / 40.0);
                this.tube("rim", var78, 0.0, 0.16);
                this.tube("inFluid", var78 * 0.9, 0.16, var103);

                for (int var134 = 0; var134 < 4; var134++) {
                    double var151 = (double)var134 * Math.PI * 0.5;
                    double var167 = var78 * 0.68 * Math.cos(var151);
                    double var175 = var78 * 0.68 * Math.sin(var151);
                    this.turn("copper", var167, 0.54, var175, 0.17, 0.82, 0.0);
                    double var177 = frac(var11 + (double)var134 * 0.25);
                    this.turn("inFluid", var167, 0.95 + (var7 - 1.0) * var177, var175, 0.105, 0.25 * pulse(var177), 0.0);
                }

                if (var1.y == 2) {
                    this.stack("output", 1.15, 1.25 * var17 * var19, this.t);
                }
                break;
            case "invert":
                int var77 = (var1.x - 8) / 4;
                double var81 = ramp(this.p, 0.04 + 0.084 * (double)var77, 0.2 + 0.084 * (double)var77) * (1.0 - ramp(this.p, 0.81, 0.99));
                this.box("graphite", 0.0, 0.13, 0.0, 1.85, 0.26, 1.14, 0.0);

                for (byte var110 = -1; var110 <= 1; var110 += 2) {
                    this.box("gold", (double)var110 * 0.82, 0.59, 0.0, 0.14, 0.98, 0.32, 0.0);
                }

                double var111 = Math.PI * var81;
                this.box("ceramic", 0.0, 0.68, 0.0, 1.25, 0.84, 0.12, var111);

                for (byte var150 = -1; var150 <= 1; var150 += 2) {
                    double var156 = 0.076 * (double)var150;
                    if (var150 == 1 == (var77 % 2 == 0)) {
                        this.box("ink", -var156 * Math.sin(var111), 0.68, var156 * Math.cos(var111), 0.13, 0.63, 0.04, var111);
                    } else {
                        for (byte var173 = -1; var173 <= 1; var173 += 2) {
                            this.box(
                                "ink",
                                (double)var173 * 0.25 * Math.cos(var111) - var156 * Math.sin(var111),
                                0.68,
                                (double)var173 * 0.25 * Math.sin(var111) + var156 * Math.cos(var111),
                                0.1,
                                0.58,
                                0.04,
                                var111
                            );
                            this.box("ink", -var156 * Math.sin(var111), 0.68 + (double)var173 * 0.28, var156 * Math.cos(var111), 0.52, 0.1, 0.04, var111);
                        }
                    }
                }
                break;
            case "socket":
            case "pedestal":
                double var76 = Math.min(var5, 1.12);
                this.hub(var76, 0.22);
                double var102 = var25.equals("pedestal") ? 0.25 + 1.01 * this.flow.fill : 0.32 + 0.55 * this.flow.load;
                this.tube("gold", var76 * 0.48, 0.22, var102);
                this.teeth(4, "ceramic", var76 * (0.89 - 0.34 * var21), 0.25 + var102, 0.24 * var76, 0.35, 0.58 * var76, 0.0, 0.1);
                if (var25.equals("socket")) {
                    this.tube("lens", var76 * 0.41, var102 + 0.19, 0.15);
                }

                if (var25.equals("pedestal")) {
                    this.stack(this.p > 0.84 ? "output" : "input", var102 + 0.53, 0.64 * var19, this.t);
                }
                break;
            case "compile":
            case "register":
                double var75 = Math.min(var1.reach * 0.75, 4.76);
                double var101 = this.flow.scan(var2);
                this.hub(0.45, 0.18);

                for (byte var131 = -1; var131 <= 1; var131 += 2) {
                    this.box("graphite", (double)var131 * 0.38, var75 * 0.5, 0.0, 0.105, var75, 0.18, 0.0);
                }

                for (int var132 = 0; var132 < 8; var132++) {
                    boolean var149 = (var2 * 19 + 73 >> var132 % 7 & 1) > 0;
                    double var154 = 0.2 + var75 * 0.106 * (double)var132;
                    double var172 = (Math.PI / 2) * ramp(var101, (double)var132 * 0.104, 0.12 + (double)var132 * 0.104);
                    this.box(var149 ? "gold" : "ceramic", 0.0, var154, 0.0, 0.69, 0.12, 0.15, var172);
                }

                double var133 = 0.19 + (var75 - 0.29) * var101;

                for (byte var155 = -1; var155 <= 1; var155 += 2) {
                    this.box("rim", (double)var155 * 0.38, var133, 0.0, 0.21, 0.26, 0.47, 0.0);
                }

                this.box("bus", 0.0, var133, 0.25, 0.94, 0.18, 0.12, 0.0);
                break;
            case "synapse":
            case "qubit":
            case "dice":
                double var74 = Math.min(1.3, var5);
                double var100 = var25.equals("compile") ? Math.min(var7 * 0.55, 3.7) * this.flow.stroke(1, 0.5) : 0.16 * var23;
                this.box("graphite", 0.0, 0.08, 0.0, 1.9 * var74, 0.16, 1.86 * var74, 0.0);
                this.box("bus", 0.0, 0.18 + var100 * 0.5, 0.0, 0.95 * var74, var100 + 0.09, 0.66 * var74, 0.0);
                this.box("ceramic", 0.0, 0.25 + var100, 0.0, 1.68 * var74, 0.105, 1.58 * var74, 0.0);

                for (int var130 = 0; var130 < 9; var130++) {
                    double var148 = ease(0.5 + 0.5 * Math.sin(this.t * (2.3 + (double)var130 * 0.31) + (double)var2 * 2.4 + (double)var130 * 1.7));
                    this.box(
                        var130 % 2 == 0 ? "gold" : "ink",
                        (double)(var130 % 3 - 1) * 0.51 * var74,
                        0.34 + var100 + var148 * 0.045,
                        (double)(var130 / 3 - 1) * 0.47 * var74,
                        0.36 * var74,
                        0.08 + 0.1 * var148,
                        0.33 * var74,
                        0.0
                    );
                }
                break;
            case "printer":
                double var73 = 2.55 * this.flow.stroke(3, 0.24);
                double var99 = 0.48 * Math.sin((Math.PI * 8) * ramp(this.p, 0.56, 0.93)) * this.flow.release;
                this.hub(0.46, 0.3);
                this.tube("gold", 0.24, 0.3, var73 + 0.12);
                this.box("graphite", 0.0, var73 + 0.49, 0.0, 1.8, 0.22, 0.94, 0.0);

                for (int var128 = -3; var128 <= 3; var128++) {
                    this.box("bus", (double)var128 * 0.23, var73 + 0.64 + 0.08 * Math.sin(this.t * 5.0 + (double)var128), var99, 0.16, 0.25, 0.19, 0.0);
                }

                for (byte var129 = -1; var129 <= 1; var129 += 2) {
                    this.box("rim", (double)var129 * 0.84, var73 + 0.51, 0.0, 0.11, 0.27, 1.28, 0.0);
                }

                this.box("steel", 0.0, var73 + 0.53, var99, 1.62, 0.18, 0.28, 0.0);
                this.stack(this.p < 0.69 ? "input" : "output", var73 + 1.03, 0.88 * var19, this.t * 0.6);
                break;
            case "neutron":
                double var72 = ramp(this.p, 0.15, 0.55) * (1.0 - ramp(this.p, 0.68, 0.89));
                double var98 = 1.45 + 2.77 * var72;
                this.hub(2.1, 0.24);
                this.tube("graphite", 1.21, 0.23, var98 - 0.26);

                for (int var127 = 0; var127 < 6; var127++) {
                    this.tube("copper", 1.46, 0.24 + (double)var127 * (var98 - 0.31) / 6.0, 0.1);
                }

                this.tube("ceramic", 1.88, var98 - 0.08, 0.25);
                this.teeth(8, "rim", 1.65 - 0.44 * var72, var98 + 0.32, 0.48, 0.45, 0.37, this.t * 0.7, 0.17);
                if (var1.dy > 0) {
                    this.turn("plasma", 0.5, 5.0, 0.5, 1.22 - 0.58 * var72, (9.6 - 2.0 * var98) * this.flow.load, this.t);
                    this.put("stack", "output", 0.5, var98 + 0.91, 0.5, 1.2 * this.flow.release, 1.0, 1.0, 0.0);
                }
                break;
            case "genesis":
                this.hub(0.84, 0.22);
                this.tube("gold", 0.21, 0.2, 1.1);
                double var71 = ramp(this.p, 0.37, 0.73) * (1.0 - ramp(this.p, 0.89, 1.0));

                for (int var97 = 0; var97 < 6; var97++) {
                    double var109 = (Math.PI * 2) * (double)var97 / 6.0;
                    double var147 = 0.36 + 0.63 * var71;
                    this.box("ceramic", var147 * Math.cos(var109), 1.33, var147 * Math.sin(var109), 1.19, 0.18, 0.31, var109);
                }

                this.turn("lens", 0.0, 1.55 + 2.5 * var71, 0.0, 0.51 * var21, 0.78 * var21, this.t);
                this.stack("output", 1.61 + 2.5 * var71, 0.81 * this.flow.release, this.t);
                break;
            case "joint":
                this.hub(0.45, 0.21);
                this.tube("steel", 0.22, 0.2, 1.12);
                double var70 = (Math.PI / 2) * this.flow.stroke(1, (double)(var2 % 4) * 0.25);
                double var96 = Math.min(3.4, var1.reach * 0.48);

                for (byte var126 = -1; var126 <= 1; var126 += 2) {
                    this.box("rim", (double)var126 * 0.34, 0.76, 0.0, 0.11, 1.21, 0.28, 0.0);
                    this.put(
                        "hinge",
                        "gold",
                        (double)var126 * 0.21,
                        1.35 + 0.5 * var96 * Math.cos(var70),
                        (double)var126 * 0.5 * var96 * Math.sin(var70),
                        0.18,
                        var96,
                        0.19,
                        (double)var126 * var70
                    );
                    this.box("bus", (double)var126 * 0.21, 1.35 + var96 * Math.cos(var70), (double)var126 * var96 * Math.sin(var70), 0.37, 0.32, 0.33, 0.0);
                }
                break;
            case "tear":
            case "split":
            case "iris":
            case "shutter":
                double var68 = Math.min(var5, 2.19);
                boolean var95 = var25.equals("tear") || var25.equals("split");
                double var108 = this.flow.stroke(1, 0.36);
                if (var95) {
                    double var145 = var25.equals("tear") ? 4.3 : Math.min(2.35, var1.reach * 0.55);
                    this.hub(var68, 0.16);

                    for (byte var165 = -1; var165 <= 1; var165 += 2) {
                        double var171 = (double)var165 * (0.08 + 0.61 * var108);
                        this.put(
                            "hinge",
                            "alloy",
                            0.0,
                            0.17 + var145 * 0.5 * Math.cos(var171),
                            (double)var165 * 0.21 * var68 + var145 * 0.5 * Math.sin(var171),
                            var68 * 0.59,
                            var145,
                            0.27 * var68,
                            var171
                        );
                        this.turn(
                            "bus", 0.0, 0.17 + var145 * Math.cos(var171), (double)var165 * 0.21 * var68 + var145 * Math.sin(var171), 0.22 * var68, 0.21, 0.0
                        );
                    }
                } else if (var25.equals("shutter")) {
                    double var146 = Math.min(11.0, var1.reach * 0.4);
                    this.tube("steel", 0.28, 0.0, var146);

                    for (int var166 = 0; var166 < 5; var166++) {
                        this.tube("rim", 0.43, (double)var166 * var146 / 5.0, 0.18);
                    }

                    var68 = 2.25;
                    this.teeth(8, "gold", 0.7 * var68, var146, 0.78 * var68, 0.19, 0.32 * var68, 0.0, 0.0);
                    this.teeth(8, "ceramic", var68 * (0.39 + 0.37 * var108), var146 + 0.16, 0.86 * var68, 0.14, 0.34 * var68, var108 * 0.32, 0.82 * var108);
                } else {
                    this.hub(var68, 0.15);
                    this.tube("lens", 0.84 * var68, 0.14, 0.09);
                    this.teeth(10, "alloy", var68 * (0.45 + 0.3 * var108), 0.29, 0.87 * var68, 0.09, 0.29 * var68, 0.29 * var108, 0.96 * var108);
                    this.teeth(10, "gold", 0.88 * var68, 0.36, 0.09 * var68, 0.11, 0.09 * var68, 0.0, 0.0);
                }
                break;
            case "nozzle":
            case "injector":
            case "exhaust":
            case "spray":
            case "scoop":
                boolean var67 = var25.equals("injector") || var25.equals("exhaust");
                double var80 = var25.equals("injector") ? 1.13 : Math.min(var5, 1.25);
                this.hub(var80, 0.19);
                this.put("taper", "steel", 0.0, 0.32, 0.0, var80 * 1.58, 0.28, var80 * 1.58, 0.0);
                double var107 = this.flow.stroke(0, (double)(var2 % 7) / 7.0);
                this.teeth(6, "copper", var80 * (0.39 + 0.24 * var107), 0.36, var80 * 0.17, 0.38, var80 * 0.27, 0.16 * var107, 0.31 * var107);
                if (var25.equals("injector")) {
                    double var143 = 14.5 + 3.9 * var21 + 1.53;
                    double var163 = var1.dx == 0 ? (double)(60 - var1.x) : (double)(-var1.dx) * (var143 - (double)var1.y);
                    double var174 = (double)(var1.dx == 0 ? (60 - var1.z) * var1.dz : (60 - var1.x) * var1.dx) - 0.5;
                    double var39 = var1.dx == 0 ? (double)(-var1.dz) * (var143 - (double)var1.y) : (double)(60 - var1.z);
                    double var41 = Math.sqrt(var163 * var163 + (var174 - 0.66) * (var174 - 0.66) + var39 * var39);
                    double var43 = 0.01 + Math.acos((var174 - 0.66) / var41);
                    double var45 = Math.atan2(var39, var163);
                    double var47 = ramp(this.p, 0.15, 0.32) * (1.0 - ramp(this.p, 0.61, 0.73));
                    this.put("link", "alloy", var163 * 0.044, 0.66 + (var174 - 0.66) * 0.044, var39 * 0.044, 0.72, 0.088 * var41, var43, var45);
                    this.put("link", "arc", var163 * 0.544, 0.66 + (var174 - 0.66) * 0.544, var39 * 0.544, 0.29 * var47, 0.912 * var41, var43, var45);

                    for (int var49 = 0; var49 < 4; var49++) {
                        double var50 = frac(this.t * 1.04 + (double)var49 * 0.25);
                        double var52 = 0.13 + 0.84 * var50;
                        this.put(
                            "link",
                            "optic",
                            var163 * var52,
                            0.66 + (var174 - 0.66) * var52,
                            var39 * var52,
                            0.49 * var47 * pulse(var50) * pulse(var50),
                            0.75 * pulse(var50),
                            var43,
                            var45
                        );
                    }
                } else if (var25.equals("nozzle")) {
                    this.tube("copper", var80 * 0.51, 0.51, 0.12);
                    this.tube("plasma", var80 * 0.28, 0.61, 0.06 + 0.21 * var107);
                } else {
                    double var144 = (var67 ? Math.min(var1.reach - 1.0, 8.0) : var7 - 0.65) * (0.08 + 0.21 * var23 + 0.69 * this.flow.load);
                    this.put("taper", var67 ? "plasma" : "inFluid", 0.0, 0.46 + var144 * 0.5, 0.0, var80 * 0.79, var144, var80 * 0.79, 0.0);
                    if (var67) {
                        for (int var164 = 0; var164 < 4; var164++) {
                            this.tube("hot", var80 * (0.46 - (double)var164 * 0.065), 0.45 + var144 * (double)var164 / 4.0, 0.075);
                        }
                    }
                }
                break;
            case "anvil":
                double var66 = 3.9 * this.flow.load;
                this.hub(2.25, 0.45);
                this.tube("graphite", 1.12, 0.45, var66 + 0.19);

                for (int var93 = 0; var93 < 4; var93++) {
                    this.tube("copper", 1.23, 0.52 + var66 * (double)var93 / 4.0, 0.085);
                }

                this.box("alloy", 0.0, var66 + 0.83, 0.0, 4.4, 0.43, 3.35, 0.0);

                for (byte var94 = -1; var94 <= 1; var94 += 2) {
                    double var106 = 0.47 + 0.93 * (1.0 - var21);
                    this.box("steel", 0.0, var66 + 1.36, (double)var94 * var106, 3.65, 0.66, 0.38, 0.0);
                    this.box("copper", 0.0, var66 + 1.7, (double)var94 * var106, 3.4, 0.085, 0.34, 0.0);
                }

                this.box(this.p > 0.76 ? "alloy" : "plasma", 0.0, var66 + 1.16, 0.0, 2.98, 0.26, (2.34 - 1.84 * var21) * var19, 0.0);
                this.stack(this.p < 0.68 ? "input" : "output", var66 + 1.83, 1.55 * var19, this.t * 0.6);
                break;
            case "canal0":
            case "canal1":
            case "canal2":
            case "canal3":
            case "canal4":
                double var65 = (34.0 - var1.reach) * 0.013;
                double var92 = 0.035 + 0.34 * ramp(this.p, var65, var65 + 0.15) * (1.0 - ramp(this.p, var65 + 0.48, var65 + 0.6));
                this.box("feed" + var25.charAt(5), 0.0, var92 * 0.5, 0.0, 0.996, var92, 0.996, 0.0);
                break;
            case "gate":
            case "mix":
                if (var25.equals("mix")) {
                    this.tube("outFluid", 2.42, 0.0, 0.09 + this.flow.stroke(2, 0.95) * 1.67);
                    this.tube("gold", 0.28, 0.0, 2.14);
                    this.teeth(4, "ceramic", 1.13, 1.08, 2.16, 0.29, 0.32, this.t * 0.87, 0.18);
                    this.stack("output", 2.76, 1.3 * var17 * var19, this.t * 0.65);
                } else {
                    this.hub(0.45, 0.15);
                    this.tube("gold", 0.18, 0.15, 0.36);
                    this.turn("ceramic", 0.0, 0.53, 0.0, 0.42, 0.12, this.t);
                    double var64 = Math.atan2((double)(40 - var1.z), (double)(45 - var1.x));
                    double var91 = 1.6 * this.flow.stroke(2, 0.4);
                    this.box("gold", var91 * 0.5 * Math.cos(var64), 0.65, var91 * 0.5 * Math.sin(var64), var91 + 0.38, 0.11, 0.2, var64);
                }
                break;
            case "feed0":
            case "feed1":
            case "feed2":
            case "feed3":
            case "feed4":
                double var63 = this.flow.stroke(0, 1.0 - Math.min(1.0, (double)var1.y / 16.0));
                this.tube("graphite", 0.46, 0.0, 0.13);
                this.tube(var25, 0.37, 0.13, 0.1 + var63 * Math.min(var7 * 0.62, 1.2));

                for (byte var90 = -1; var90 <= 1; var90 += 2) {
                    this.box("gold", (double)var90 * 0.37, 0.4, 0.0, 0.08, 0.59, 0.48, 0.0);
                }

                this.put("hinge", "ceramic", 0.0, 0.26 + 0.29 * Math.sin(var63 * 1.47), -0.29 + 0.29 * Math.cos(var63 * 1.47), 0.72, 0.1, 0.58, -var63 * 1.47);
                break;
            case "fruit":
            case "grow":
                double var62 = 0.34 + 0.66 * ramp(this.p, 0.08 + 0.004 * (double)var1.y, 0.33 + 0.004 * (double)var1.y) * (1.0 - ramp(this.p, 0.76, 0.99));
                double var89 = var25.equals("fruit") ? Math.min(1.75, var5 * 1.85) : Math.min(0.76, var5);
                this.tube("bark", 0.12 * var89, 0.0, 0.59 * var7 * var62);

                for (int var124 = 0; var124 < 5; var124++) {
                    double var142 = var9 + (double)var124 * 2.4;
                    this.put(
                        "leaf",
                        "leaf",
                        var89 * 0.38 * Math.cos(var142) * var62,
                        0.59 * var7 * var62 * (0.53 + 0.11 * (double)var124),
                        var89 * 0.38 * Math.sin(var142) * var62,
                        var89 * var62,
                        0.69 * var62,
                        var89 * var62,
                        var142
                    );
                }

                if (var2 % 3 == 0) {
                    double var125 = ramp(this.p, 0.71, 0.96);
                    this.put(
                        "stack",
                        "seed",
                        0.32 * var125,
                        0.59 * var7 * var62 + 0.23 - 2.5 * var125 * var125,
                        0.0,
                        0.61 * var62 * (1.0 - var125) * ramp(this.p, 0.0, 0.09),
                        0.61,
                        0.61,
                        this.t * 0.36
                    );
                }
                break;
            case "tide":
                this.put("water", "law", 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 0.0);
                break;
            case "membrane":
                this.turn("broth", 0.0, 0.033, 0.0, 0.32 + 0.08 * var23, 0.04, 0.0);
                break;
            case "culture":
            case "vat":
            case "filter":
            case "kiln":
            case "condenser":
            case "collector":
            case "siphon":
            case "capture":
            case "vacuum":
                boolean var61 = var25.equals("kiln");
                double var29 = Math.min(var5, 1.35);
                this.hub(var29, 0.15);
                if (!var25.equals("collector") && !var25.equals("capture") && !var25.equals("vacuum") && !var25.equals("siphon")) {
                    double var105 = 0.08 + Math.min(var7 * 0.57, 1.7) * (0.27 + 0.64 * var21);
                    this.tube(var61 ? "hot" : (this.p < 0.67 ? "inFluid" : "outFluid"), var29 * 0.8, 0.15, var105);
                    double var141 = 0.28 + Math.min(var7 * 0.57, 1.7);
                    this.teeth(4, "copper", var29 * 0.84, 0.15 + var141 * 0.5, 0.12 * var29, var141, 0.3 * var29, 0.0, 0.0);
                    if (!var25.equals("condenser")) {
                        if (var25.equals("filter")) {
                            this.tube("steel", var29 * 0.82, 0.2 + var141 * (1.0 - 0.78 * var21), 0.084);
                            this.tube("rim", var29 * 0.12, 0.16, var141);
                        } else {
                            this.tube("rim", 0.12 * var29, 0.15, var141);
                            this.teeth(4, var61 ? "alloy" : "ceramic", 0.44 * var29, 0.22 + var141 * 0.46, 0.71 * var29, 0.13, 0.14, this.t * 0.88, 0.19);
                        }
                    } else {
                        for (int var160 = 0; var160 < 9; var160++) {
                            this.tube("rim", var29 * 0.87, 0.18 + (double)var160 * var141 / 9.0, 0.055);
                        }

                        double var161 = frac(this.t * 0.87);
                        this.turn("outFluid", 0.0, 0.21 + var141 * (1.0 - var161), 0.0, 0.16 * var29 * pulse(var161), 0.21 * pulse(var161), 0.0);
                    }

                    for (int var162 = 0; var162 < 3; var162++) {
                        double var170 = var9 + (double)var162 * (Math.PI * 2) / 3.0;
                        double var38 = frac(this.t * 0.64 + (double)var162 * 0.33);
                        this.turn(
                            var61 ? "alloy" : "lens",
                            Math.cos(var170) * var29 * 0.36,
                            var105 + 0.17 + 0.16 * var38,
                            Math.sin(var170) * var29 * 0.36,
                            var29 * 0.115 * pulse(var38),
                            0.13 * pulse(var38),
                            0.0
                        );
                    }
                } else {
                    double var31 = Math.min(4.0, var7 * 0.74);

                    for (byte var139 = -1; var139 <= 1; var139 += 2) {
                        this.box("steel", (double)var139 * 0.86 * var29, var31 * 0.5, 0.0, 0.14 * var29, var31, 0.18 * var29, 0.0);
                    }

                    this.teeth(7, "gold", var29 * 0.57, var31, 0.78 * var29, 0.085, 0.19 * var29, this.t * 2.0, 0.3);

                    for (int var140 = 0; var140 < 4; var140++) {
                        double var153 = frac(this.t * 0.59 + (double)var140 * 0.25);
                        double var169 = this.t * 2.0 + (double)var140 * Math.PI * 0.5;
                        this.turn(
                            "lens",
                            var29 * 0.47 * Math.cos(var169) * (1.0 - var153),
                            0.21 + (var31 - 0.21) * (1.0 - var153),
                            var29 * 0.47 * Math.sin(var169) * (1.0 - var153),
                            0.16 * var29 * pulse(var153),
                            0.23 * pulse(var153),
                            0.0
                        );
                    }

                    this.tube("outFluid", 0.69 * var29, 0.15, 0.49 * this.flow.release);
                }
                break;
            case "lens":
            case "probe":
            case "detector":
            case "mirror":
            case "sail":
            case "polish":
                double var60 = Math.min(1.35, var5);
                double var88 = 0.12 + 0.23 * var23;
                if (!var25.equals("sail") && !var25.equals("mirror")) {
                    this.hub(var60, 0.12);
                    this.tube("steel", var60 * 0.71, 0.12, var88);
                    this.tube("lens", var60 * 0.62, var88 + 0.12, 0.095);
                    this.teeth(6, "graphite", var60 * (0.54 + 0.16 * var23), var88 + 0.22, 0.55 * var60, 0.05, 0.35 * var60, this.t * 0.3, 0.64 * var23);
                } else {
                    this.box("steel", 0.0, 0.25, 0.0, 0.35, 0.5, 0.35, 0.0);
                    this.box("alloy", 0.0, 0.49, 0.0, 1.54 * var60, 0.09, 0.11, 0.0);

                    for (int var123 = -1; var123 <= 1; var123++) {
                        double var138 = (double)var123 * var60 * 0.56;
                        double var159 = 0.39 * Math.sin(this.t * 0.71 + var9) + 0.075 * (double)var123;
                        this.put("hinge", "rim", var138, 0.54, 0.0, 0.52 * var60, 0.12, 1.68 * var60, var159);
                        this.put(
                            "hinge",
                            var25.equals("sail") ? "solar" : "lens",
                            var138,
                            0.54 + 0.092 * Math.cos(var159),
                            0.092 * Math.sin(var159),
                            0.46 * var60,
                            0.055,
                            1.6 * var60,
                            var159
                        );
                    }
                }
                break;
            case "drill":
            case "core":
            case "boule":
            case "fibre":
                double var59 = Math.min(var5, 0.82);
                double var87 = Math.min(var1.reach - 0.3, 7.0) * (0.13 + 0.78 * var21);
                this.hub(var59, 0.18);
                if (!var25.equals("drill") && !var25.equals("core")) {
                    this.turn("lens", 0.0, 0.18 + var87 * 0.5, 0.0, var25.equals("fibre") ? 0.055 : var59 * 0.58, var87, this.t);
                    if (var25.equals("fibre")) {
                        for (byte var122 = -1; var122 <= 1; var122 += 2) {
                            this.put("roller", "copper", 0.0, 0.27 + var87, (double)var122 * 0.29, 0.48, 0.79, 0.48, (double)var122 * this.t * 3.0);
                        }
                    } else {
                        this.turn("steel", 0.0, var87 + 0.21, 0.0, var59 * 0.63, 0.13, this.t);
                        this.teeth(3, "gold", 0.56 * var59, var87 + 0.17, 0.26 * var59, 0.34, 0.22 * var59, this.t, 0.0);
                    }
                } else {
                    double var121 = 0.38 + Math.min(3.65, var1.reach * 0.55) * var21;
                    this.tube("alloy", var59 * 0.31, 0.13, var121);
                    this.put("taper", "rim", 0.0, 0.23 + var121, 0.0, 1.36 * var59, 0.36, 1.36 * var59, this.t * 3.0);
                    this.stack("output", var121 + 0.73, 0.51 * this.flow.release, 0.0);
                }
                break;
            case "escapement":
                double var58 = Math.min(var5, 1.6);
                double var86 = this.t * 3.0;
                double var120 = (Math.floor(var86) + ease(Math.min(1.0, frac(var86) * 1.42))) * (Math.PI * 2) / 16.0;
                this.hub(0.36 * var58, 0.28);
                this.tube("alloy", var58 * 0.86, 0.23, 0.11);
                this.teeth(16, "gold", var58 * 0.91, 0.32, 0.24 * var58, 0.15, 0.13 * var58, var120, 0.25);
                this.teeth(6, "rim", var58 * 0.47, 0.4, 0.77 * var58, 0.09, 0.13 * var58, var120, 0.0);
                double var34 = 0.19 * Math.cos(Math.PI * var86);
                this.box("copper", 0.91 * var58, 0.55, 0.0, 0.13 * var58, 0.09, 1.04 * var58, var34);

                for (byte var36 = -1; var36 <= 1; var36 += 2) {
                    this.box(
                        "ceramic",
                        (0.91 - (double)var36 * 0.47 * Math.sin(var34)) * var58,
                        0.44,
                        (double)var36 * 0.47 * var58 * Math.cos(var34),
                        0.14 * var58,
                        0.24,
                        0.16 * var58,
                        var34
                    );
                }
                break;
            case "shuttle":
            case "lift":
                double var57 = Math.min(var1.reach * 0.72, 6.0);
                double var85 = 0.23 + var57 * (0.5 - 0.5 * Math.cos((Math.PI * 2) * this.p));

                for (byte var118 = -1; var118 <= 1; var118 += 2) {
                    this.box("steel", (double)var118 * var5 * 0.78, var57 * 0.5 + 0.18, 0.0, 0.13, var57 + 0.35, 0.22, 0.0);
                }

                this.box("alloy", 0.0, var85, 0.0, 1.57 * var5, 0.18, 1.4 * var5, 0.0);

                for (byte var119 = -1; var119 <= 1; var119 += 2) {
                    this.box("gold", (double)var119 * 0.72 * var5, var85 + 0.17, 0.0, 0.14, 0.38, 0.54 * var5, 0.0);
                }

                this.stack(this.p < 0.5 ? "input" : "output", var85 + 0.52, 0.73 * var5 * this.flow.reset, 0.0);
                break;
            case "magnet":
            case "electrode":
                double var56 = Math.min(var5, 1.28);
                double var84 = Math.min(1.52, var7 * 0.68);
                this.hub(var56, 0.16);

                for (byte var117 = -1; var117 <= 1; var117 += 2) {
                    double var137 = (double)var117 * (0.71 - 0.33 * this.flow.stroke(1, (double)(var2 % 5) * 0.18)) * var56;
                    this.box("graphite", var137, var84 * 0.46, 0.0, var56 * 0.45, var84 * 0.86, 0.88 * var56, 0.0);

                    for (int var158 = 0; var158 < 4; var158++) {
                        this.turn("copper", var137, 0.17 + (double)var158 * var84 * 0.19, 0.0, 0.295 * var56, 0.083, 0.0);
                    }

                    this.box("alloy", var137, var84, 0.0, 0.6 * var56, 0.15, 1.12 * var56, 0.0);
                }

                this.turn("plasma", 0.0, var84 * 0.67, 0.0, 0.092 * var56 * var21, var84 * var21, 0.0);
                break;
            case "bellows":
            case "piston":
            case "rod":
            case "driver":
                double var55 = Math.min(var5, 1.27);
                double var83 = 0.35
                    + Math.min(1.8, var7 * 0.52)
                        * (var25.equals("driver") ? ramp(this.p, 0.12, 0.65) * (1.0 - ramp(this.p, 0.66, 0.755)) : (var25.equals("rod") ? 1.0 - var21 : var23));
                this.hub(var55, 0.16);
                this.tube("graphite", var55 * 0.42, 0.13, var83 - 0.1);
                if (var25.equals("bellows")) {
                    for (int var116 = 0; var116 < 8; var116++) {
                        this.tube(
                            var116 % 2 == 0 ? "copper" : "rim",
                            var55 * (var116 % 2 == 0 ? 0.74 : 0.94),
                            0.12 + (double)var116 * (var83 - 0.12) / 8.0,
                            (var83 - 0.12) / 8.0
                        );
                    }
                } else {
                    for (byte var115 = -1; var115 <= 1; var115 += 2) {
                        this.turn("copper", (double)var115 * 0.72 * var55, var83 * 0.5, 0.0, 0.11 * var55, var83, 0.0);
                    }
                }

                this.tube("steel", var55, var83, 0.1);
                break;
            case "turbine":
            case "rotor":
            case "valve":
            case "habitat":
                double var54 = Math.min(var5, 1.27);
                double var82 = var25.equals("valve") ? (Math.PI / 2) * var21 : this.t * (var25.equals("habitat") ? 0.45 : 2.1);
                this.hub(0.33 * var54, 0.21);
                this.tube("steel", 0.23 * var54, 0.15, 0.29);
                if (var25.equals("rotor")) {
                    for (int var114 = 0; var114 < 6; var114++) {
                        double var136 = var82 + (double)var114 * (Math.PI * 2) / 6.0;
                        double var157 = 0.66 * var54 * Math.cos(var136);
                        double var37 = 0.66 * var54 * Math.sin(var136);
                        this.box("alloy", var157 * 0.5, 0.32, var37 * 0.5, 0.68 * var54, 0.09, 0.1, var136);
                        this.turn("ceramic", var157, 0.45, var37, 0.18 * var54, 0.67, var136);
                        this.turn("inFluid", var157, 0.79, var37, 0.136 * var54, 0.12 * this.flow.fill, var136);
                    }
                } else if (var25.equals("valve")) {
                    this.box("copper", 0.0, 0.47, 0.0, 1.73 * var54, 0.15, 0.29 * var54, var82);
                } else {
                    this.teeth(9, "rim", 0.58 * var54, 0.29, 0.8 * var54, 0.18, 0.16 * var54, var82, 0.41);
                }
                break;
            case "assembly":
            case "belt":
                double var28 = Math.min(var5, 0.96);
                double var30 = frac(this.t * 0.38 + 0.13 * (double)(var1.x + var1.z));

                for (byte var32 = -1; var32 <= 1; var32 += 2) {
                    this.box("steel", 0.87 * (double)var32 * var28, 0.22, 0.0, 0.14 * var28, 0.44, 1.98 * var28, 0.0);
                }

                for (int var112 = 0; var112 < 6; var112++) {
                    double var33 = var28 * ((double)var112 - 2.5) * 0.32;
                    this.put("roller", "graphite", 0.0, 0.25, var33, var28 * 0.29, 1.62 * var28, var28 * 0.29, this.t * 7.5);
                    double var35 = (Math.PI * 2) * frac(var30 + (double)var112 / 6.0);
                    this.box("rim", 0.0, 0.26 + 0.16 * Math.sin(var35), -0.9 * var28 * Math.cos(var35), 1.56 * var28, 0.07, 0.18 * var28, 0.0);
                }

                this.put("stack", this.p > 0.78 ? "output" : "input", 0.0, 0.69, (var30 - 0.5) * 1.76 * var28, 0.66 * var28 * pulse(var30), 0.66, 0.66, 0.0);
                if (var25.equals("assembly")) {
                    for (byte var113 = -1; var113 <= 1; var113 += 2) {
                        this.box("alloy", (double)var113 * 0.88 * var28, 0.83, 0.0, 0.12, 1.21, 0.16, 0.0);
                    }

                    this.box("rim", 0.0, 1.43, 0.0, 1.9 * var28, 0.13, 0.21, 0.0);
                    this.box("gold", 0.0, 1.27 - 0.17 * pulse(var30), 0.0, 0.28, 0.32 + 0.34 * pulse(var30), 0.28, 0.0);
                }
                break;
            default:
                throw new IllegalArgumentException(var25);
        }
    }

    interface Sink {
        void part(String var1, String var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15);
    }

    static record Site(String tool, int x, int y, int z, int dx, int dy, int dz, double radius, double reach, boolean moving, String block) {
    }
}
