// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

final class Phenomena {
    final Phenomena.Ink out;
    final double p;
    final double t;
    final double active;
    final double load;
    final double release;
    final Phenomena.P c;
    final WorkCycle.Site[] sites;
    final int id;
    static final int W = 16775387;
    static final int G = 16763751;
    static final int A = 7006975;
    static final int B = 7703295;
    static final int V = 12484863;
    static final int R = 16738108;
    static final int M = 7798704;
    static final int[] dyes = new int[]{16763751, 7798704, 7703295, 12484863, 16738108};

    Phenomena(Phenomena.Ink var1, int var2, WorkCycle.Site[] var3, Phenomena.P var4, double var5, double var7) {
        this.out = var1;
        this.id = var2;
        this.sites = var3;
        this.c = var4;
        this.p = var5;
        this.t = var7;
        this.active = WorkCycle.ramp(var5, 0.0, 0.12) * (1.0 - WorkCycle.ramp(var5, 0.91, 1.0));
        this.load = WorkCycle.ramp(var5, 0.09, 0.48) * (1.0 - WorkCycle.ramp(var5, 0.73, 0.96));
        this.release = WorkCycle.ramp(var5, 0.59, 0.82) * (1.0 - WorkCycle.ramp(var5, 0.9, 1.0));
    }

    static double noise(int var0) {
        return WorkCycle.frac(Math.sin((double)var0 * 78.233 + 3.7) * 43758.545);
    }

    static Phenomena.P at(WorkCycle.Site var0, double var1) {
        return new Phenomena.P(
            (double)var0.x() + var1 * (double)var0.dx(), (double)var0.y() + var1 * (double)var0.dy(), (double)var0.z() + var1 * (double)var0.dz()
        );
    }

    void dot(Phenomena.P var1, double var2, int var4, double var5) {
        if (var5 > 0.005 && var2 > 0.003) {
            this.out.mark(var4, var5, var2, var1, null, null, null);
        }
    }

    void line(Phenomena.P var1, Phenomena.P var2, double var3, int var5, double var6) {
        if (var6 > 0.005) {
            this.out.mark(var5, var6, var3, var1, var2, null, null);
        }
    }

    void sheet(Phenomena.P var1, Phenomena.P var2, Phenomena.P var3, Phenomena.P var4, int var5, double var6) {
        if (var6 > 0.004) {
            this.out.mark(var5, var6, 0.0, var1, var2, var3, var4);
        }
    }

    void ring(Phenomena.P var1, double var2, double var4, double var6, int var8, double var9, double var11) {
        Phenomena.P var13 = null;

        for (int var14 = 0; var14 <= 32; var14++) {
            double var15 = (Math.PI * 2) * (double)var14 * var11 / 32.0;
            double var17 = var2 * Math.cos(var15);
            double var19 = var2 * Math.sin(var15) * Math.cos(var4);
            Phenomena.P var21 = var1.add(
                var17 * Math.cos(var6) - var19 * Math.sin(var6), var2 * Math.sin(var15) * Math.sin(var4), var19 * Math.cos(var6) + var17 * Math.sin(var6)
            );
            if (var13 != null) {
                this.line(var13, var21, 0.035 + 0.009 * var2, var8, var9);
            }

            var13 = var21;
        }
    }

    void orb(Phenomena.P var1, double var2, int var4, double var5) {
        if (!(var2 <= 0.002) && !(var5 <= 0.005)) {
            this.dot(var1, var2 * 1.9, var4, var5 * 0.65);
            this.dot(var1, var2 * 0.65, 16775387, var5 * 0.61);

            for (int var7 = 0; var7 < 5; var7++) {
                double var8 = Math.PI * ((double)var7 / 5.0 - 0.5);
                double var10 = var8 + (Math.PI / 5);
                Phenomena.P var12 = null;
                Phenomena.P var13 = null;

                for (int var14 = 0; var14 <= 12; var14++) {
                    double var15 = (Math.PI * 2) * (double)var14 / 12.0 + this.t * 0.29;
                    Phenomena.P var17 = var1.polar(var15, var2 * Math.cos(var8), var2 * Math.sin(var8));
                    Phenomena.P var18 = var1.polar(var15, var2 * Math.cos(var10), var2 * Math.sin(var10));
                    if (var14 > 0) {
                        this.sheet(var12, var17, var18, var13, var4, var5 * (0.11 + 0.09 * Math.cos(var15 + var8)));
                    }

                    var12 = var17;
                    var13 = var18;
                }
            }
        }
    }

    void run() {
        switch (this.id) {
            case 4:
            case 46:
            case 94:
                this.cosmos();
                break;
            case 5:
            case 33:
            case 55:
                this.resolve();
                break;
            case 6:
                this.fraction();
                break;
            case 7:
            case 58:
            case 100:
                this.portal();
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 31:
            case 32:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 56:
            case 57:
            case 59:
            case 61:
            case 62:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 89:
            case 92:
            case 95:
            case 97:
            case 99:
            default:
                this.ordinary();
                break;
            case 13:
                this.diagonal();
                break;
            case 14:
            case 91:
                this.clock();
                break;
            case 18:
            case 88:
                this.compress();
                break;
            case 21:
                this.converge();
                break;
            case 30:
            case 96:
                this.entropy();
                break;
            case 60:
            case 93:
                this.forge();
                break;
            case 63:
                this.tree();
                break;
            case 69:
                this.confluence();
                break;
            case 77:
                this.compile();
                break;
            case 90:
                this.fold();
                break;
            case 98:
                this.eject();
        }
    }

    void eject() {
        double var1 = 0.48 + 0.22 * this.load;
        this.orb(this.c, var1, 16775387, this.active);

        for (byte var3 = -1; var3 <= 1; var3 += 2) {
            for (int var4 = 0; var4 < 68; var4++) {
                double var5 = WorkCycle.frac((double)var4 * 0.618 + this.t * 0.46);
                double var7 = 8.1 * var5;
                double var9 = 0.29 + 0.21 * Math.sin(Math.PI * var5) + 1.94 * WorkCycle.ramp(var7, var3 > 0 ? 3.5 : 6.58, var3 > 0 ? 5.9 : 8.1);
                double var11 = (double)var4 * (Math.PI * 2) / 4.0 + (double)var3 * (var7 * 0.96 - this.t * 1.7);
                Phenomena.P var13 = this.c.polar(var11, var9 * (0.73 + 0.26 * Math.cos((double)var4 * 2.4)), (double)var3 * var7);
                this.dot(var13, 0.11 + 0.09 * var5, var4 % 4 == 0 ? 16763751 : (var4 % 2 == 0 ? 7006975 : 16775387), this.active * WorkCycle.pulse(var5));
            }
        }
    }

    void tree() {
        int var1 = 0;

        for (WorkCycle.Site var5 : this.sites) {
            if (var5.tool().equals("fruit")) {
                Phenomena.P var6 = at(var5, 0.86);
                WorkCycle.Site var7 = null;
                double var8 = 1.0E8;

                for (WorkCycle.Site var13 : this.sites) {
                    if (var13.tool().equals("tide")) {
                        double var14 = Math.pow((double)var13.x() - var6.x, 2.0) + Math.pow((double)var13.z() - var6.z, 2.0);
                        if (var14 < var8) {
                            var8 = var14;
                            var7 = var13;
                        }
                    }
                }

                if (var7 != null) {
                    Phenomena.P var24 = at(var7, 0.82);
                    double var25 = Math.atan2(var24.z - this.c.z, var24.x - this.c.x);
                    Phenomena.P var26 = new Phenomena.P(this.c.x, 7.0, this.c.z).polar(var25, 5.0, 0.0);
                    double var27 = WorkCycle.frac(this.p - (double)var1 * 0.009);
                    double var16 = WorkCycle.ramp(var27, 0.24, 0.56) * (1.0 - WorkCycle.ramp(var27, 0.74, 0.92));

                    for (int var18 = 0; var18 < 9; var18++) {
                        double var19 = WorkCycle.frac(var27 + (double)var18 * 0.023);
                        Phenomena.P var21;
                        if (var19 < 0.22) {
                            var21 = var24.mix(var26, var19 / 0.22);
                        } else if (var19 < 0.65) {
                            var21 = var26.mix(var6, (var19 - 0.22) / 0.43).polar(var25 + var19 * 5.0, 2.0 * Math.sin((var19 - 0.22) / 0.43 * Math.PI), 0.0);
                        } else {
                            var21 = var6.mix(var24, Math.pow((var19 - 0.65) / 0.35, 2.0))
                                .polar((double)var18 * 2.4, 1.34 * Math.sin(Math.PI * (var19 - 0.65) / 0.35), 0.0);
                        }

                        this.dot(var21, 0.54, var19 < 0.22 ? 7006975 : (var19 < 0.65 ? 16763751 : 16775387), 0.76);
                    }

                    for (int var28 = 0; var28 < 6; var28++) {
                        double var29 = var25 + (double)var28 * (Math.PI * 2) / 6.0;
                        Phenomena.P var30 = var6.polar(var29, var16 * 3.3, var16 * (1.2 + 0.32 * Math.sin(this.t + var29)));
                        Phenomena.P var22 = var6.polar(var29 - 0.48, var16 * 1.56, var16 * 1.83);
                        Phenomena.P var23 = var6.polar(var29 + 0.48, var16 * 1.56, var16 * 1.83);
                        this.sheet(var6, var22, var30, var23, var28 % 2 == 0 ? 16763751 : 7798704, var16 * 0.47);
                        this.line(var22, var30, 0.075, 16775387, var16 * 0.75);
                    }

                    this.dot(var6, 2.8, 16763751, var16 * 0.64);
                    if (var27 > 0.65) {
                        this.ring(var24, 0.1 + 4.0 * (var27 - 0.65) / 0.35, 0.0, 0.0, 7006975, (1.0 - var27) / 0.35, 1.0);
                    }

                    var1++;
                }
            }
        }
    }

    void confluence() {
        Phenomena.P var1 = new Phenomena.P(45.0, 1.9, 40.0);
        double[] var2 = new double[5];

        for (int var3 = 0; var3 < 5; var3++) {
            var2[var3] = WorkCycle.ramp(this.p, 0.04 * (double)var3, 0.25 + 0.04 * (double)var3) * (1.0 - WorkCycle.ramp(this.p, 0.58, 0.77));
        }

        Phenomena.P[] var27 = new Phenomena.P[5];

        for (WorkCycle.Site var7 : this.sites) {
            if (var7.tool().startsWith("canal")) {
                int var8 = var7.tool().charAt(5) - '0';
                Phenomena.P var9 = at(var7, 0.95);
                double var10 = Math.hypot(var9.x - 45.0, var9.z - 40.0);
                double var12 = this.p * 1.56 - (double)var8 * 0.052 - (34.0 - var10) * 0.011;
                double var14 = (Math.PI / 2) + (double)var8 * (Math.PI * 2) / 5.0;
                var9 = var1.polar(var14, var10, Math.max(0.0, Math.min(14.17, (var10 - 4.1) * 0.56)) + 0.16 * Math.sin(this.t * 3.0 + var10 * 0.7));
                double var16 = Math.sin(var14) * 0.46;
                double var18 = -Math.cos(var14) * 0.46;
                Phenomena.P var20 = var27[var8];
                var27[var8] = var9;
                if (var20 != null && var12 > 0.0 && var12 < 0.59) {
                    double var21 = Math.sin(var12 / 0.59 * Math.PI);

                    for (Phenomena.P var26 : new Phenomena.P[]{var9}) {
                        this.sheet(
                            var20.add(var16, 0.0, var18),
                            var20.add(-var16, 0.0, -var18),
                            var26.add(-var16, 0.0, -var18),
                            var26.add(var16, 0.0, var18),
                            dyes[var8],
                            0.69 * var21
                        );
                        this.line(var20, var26, 0.09, 16775387, 0.27 * var21);
                        this.sheet(
                            var20.add(var16, 0.0, var18),
                            var26.add(var16, 0.0, var18),
                            var26.add(var16, -0.24, var18),
                            var20.add(var16, -0.24, var18),
                            dyes[var8],
                            0.68 * var21
                        );
                    }

                    this.dot(var9, 0.44, dyes[var8], var21);
                }
            }
        }

        for (int var28 = 0; var28 < 5; var28++) {
            double var30 = (Math.PI / 2) + (double)var28 * (Math.PI * 2) / 5.0;
            Phenomena.P var31 = null;
            Phenomena.P var32 = null;
            if (var27[var28] != null) {
                Phenomena.P var34 = var27[var28];
                Phenomena.P var36 = var1.polar(var30, 2.78, 0.0);

                for (int var11 = 0; var11 < 9; var11++) {
                    double var38 = (double)var11 / 8.0;
                    Phenomena.P var40 = var34.mix(var36, var38).add(0.0, 1.37 * Math.sin(Math.PI * var38), 0.0);
                    Phenomena.P var15 = var40.polar(var30 + (Math.PI / 2), 0.34, 0.0);
                    Phenomena.P var42 = var40.polar(var30 - (Math.PI / 2), 0.34, 0.0);
                    if (var11 > 0) {
                        this.sheet(var31, var32, var42, var15, dyes[var28], 0.6 * var2[var28]);
                    }

                    var31 = var15;
                    var32 = var42;
                }
            }

            for (int var35 = 0; var35 <= 27; var35++) {
                double var37 = (double)var35 / 27.0;
                double var39 = var30 + (Math.PI * 2) * var37 * (1.9 - this.p);
                double var41 = (1.0 - var37) * 2.78 + 0.18;
                Phenomena.P var43 = var1.polar(var39, var41, var37 * (1.0 + 8.2 * this.load));
                Phenomena.P var17 = var1.polar(var39 + 0.42, var41, var37 * (1.0 + 8.2 * this.load));
                if (var35 > 0) {
                    this.sheet(var31, var32, var17, var43, dyes[var28], 0.52 * var2[var28]);
                }

                var31 = var43;
                var32 = var17;
            }
        }

        Phenomena.P var29 = var1.add(0.0, 1.0 + 8.2 * this.load + 6.0 * this.release, 0.0);
        this.orb(var29, 1.32 * this.load, 16775387, this.load);
        this.ring(var29, 2.3 * this.load, 1.1309733552923256, this.t, 16763751, this.load, 1.0);
    }

    void compile() {
        Phenomena.P var1 = new Phenomena.P(26.0, 51.0, 27.0);

        for (WorkCycle.Site var5 : this.sites) {
            if (var5.tool().equals("compile")) {
                for (int var6 = 0; var6 < 9; var6++) {
                    double var7 = WorkCycle.frac(this.p * 2.0 + (double)var6 * 0.112);
                    Phenomena.P var9 = at(var5, 0.7).mix(var1, var7);
                    this.line(
                        var9.add(0.0, -0.23, 0.0),
                        var9.add(0.0, 0.12 + 0.25 * noise(var6 + var5.x()), 0.0),
                        0.083,
                        var6 % 2 == 0 ? 16763751 : 7006975,
                        this.active * WorkCycle.pulse(var7)
                    );
                }
            }
        }

        for (int var10 = 0; var10 < 125; var10++) {
            int var11 = var10 % 5 - 2;
            int var12 = var10 / 25 - 2;
            int var13 = var10 / 5 % 5 - 2;
            if (var11 * var11 + var12 * var12 + var13 * var13 <= 7) {
                double var14 = WorkCycle.ramp(this.p, 0.15 + (double)var10 * 0.003, 0.26 + (double)var10 * 0.003);
                Phenomena.P var8 = var1.add((double)var11 * 0.63, (double)var12 * 0.63, (double)var13 * 0.63).mix(var1.add(0.0, 2.07, 0.0), this.release);
                this.dot(var8, 0.22, var12 == 0 ? 16775387 : 16763751, var14 * this.active);
                if (var12 < 2 && var11 * var11 + (var12 + 1) * (var12 + 1) + var13 * var13 <= 7) {
                    this.line(var8, var8.add(0.0, 0.63 * (1.0 - this.release), 0.0), 0.042, 7006975, var14 * this.active);
                }
            }
        }

        this.orb(var1.add(0.0, 2.07, 0.0), this.release * 0.49, 16775387, this.release);
    }

    void diagonal() {
        for (int var1 = 0; var1 < 8; var1++) {
            for (int var2 = 0; var2 < 8; var2++) {
                boolean var3 = (var1 * 73 + 125 >> var2 & 1) > 0;
                double var4 = WorkCycle.ramp(this.p, 0.19 + (double)var1 * 0.065, 0.32 + (double)var1 * 0.065);
                Phenomena.P var6 = new Phenomena.P((double)(8 + var2 * 4), 14.0 + 1.2 * Math.sin(Math.PI * var4), (double)(9 + var1 * 4));
                double var7 = this.active * WorkCycle.ramp(this.p, (double)var2 * 0.018, 0.12 + (double)var2 * 0.018);
                int var9 = var3 ? 7006975 : 7703295;
                if (var2 == var1) {
                    var6 = var6.add(0.0, 3.0 * var4, 0.0);
                    var9 = var4 > 0.5 ? 16763751 : 16775387;
                    var3 = var3 != var4 > 0.5;
                }

                if (var3) {
                    this.line(var6.add(0.0, -0.58, 0.0), var6.add(0.0, 0.58, 0.0), 0.17, var9, var7);
                } else {
                    this.ring(var6, 0.53, Math.PI / 2, 0.2, var9, var7, 0.999);
                }

                if (var2 == var1) {
                    this.dot(var6, 1.37, 16763751, var4 * this.active * 0.6);
                }
            }
        }
    }

    void fraction() {
        for (WorkCycle.Site var4 : this.sites) {
            double var5 = (double)(var4.y() - 2) / 36.0;
            double var7 = WorkCycle.ramp(this.p, var5 * 0.45, var5 * 0.45 + 0.16) * (1.0 - WorkCycle.ramp(this.p, 0.71, 0.98));

            for (int var9 = 0; var9 < 32; var9++) {
                double var10 = WorkCycle.frac((double)var9 * 0.137 + this.t * 0.4);
                double var12 = (Math.PI * 2) * ((double)var9 * 0.618 + var10 * 0.34);
                Phenomena.P var14 = at(var4, 1.0 + 4.0 * var10).polar(var12, (2.5 - 1.93 * var5) * (1.0 - var10 * 0.47), 0.0);
                this.dot(var14, 0.13 + 0.24 * var5, (double)var9 < 32.0 * var5 ? 16775387 : 12484863, var7 * Math.sin(Math.PI * var10));
            }

            this.orb(at(var4, 4.8), var7 * (0.28 + var5 * 0.44), 16763751, var7);
        }
    }

    void converge() {
        Phenomena.P var1 = new Phenomena.P(28.0, 10.0, 28.0);

        for (WorkCycle.Site var5 : this.sites) {
            if (var5.tool().equals("pedestal")) {
                Phenomena.P var6 = at(var5, 1.0);
                Phenomena.P var7 = at(var5, 3.0);
                double var8 = WorkCycle.ramp(this.p, 0.06, 0.34);
                double var10 = WorkCycle.ramp(this.p, 0.34, 0.71);
                Phenomena.P var12 = var6.mix(var7, var8).mix(var1, var10);
                this.orb(var12, 0.53, 16763751, this.active);
                this.ring(var12, 0.92 * (1.0 - var10), 1.382300767579509, this.t, 16775387, this.active, 1.0);
            }
        }

        this.orb(var1, 2.25 * this.release, 16775387, this.release);
    }

    void portal() {
        double var1 = this.id == 7 ? 9.0 : (this.id == 58 ? 6.9 : 8.0);
        double var3 = this.id == 7 ? 25.0 : var1 * 1.17;
        double var5 = 0.02 + 0.98 * this.load;
        int var7 = this.id == 7 ? 16763751 : (this.id == 58 ? 12484863 : 7006975);

        for (int var8 = 0; var8 < 44; var8++) {
            double var9 = (double)var8 * (Math.PI * 2) / 44.0;
            double var11 = (double)(var8 + 1) * (Math.PI * 2) / 44.0;
            Phenomena.P var13 = this.c.add(var1 * var5 * Math.cos(var9), var3 * Math.sin(var9), 0.0);
            Phenomena.P var14 = this.c.add(var1 * var5 * Math.cos(var11), var3 * Math.sin(var11), 0.0);
            this.line(var13, var14, 0.23, var7, this.active);

            for (int var15 = 0; var15 < 5; var15++) {
                double var16 = (double)(var15 + 1) / 5.0;
                double var18 = Math.sin(var16 * Math.PI * 0.5) * var1 * 0.68 * var5;
                double var20 = 1.0 - 0.88 * var16;
                double var22 = (0.34 * this.t + var16) * var16;
                Phenomena.P var24 = this.c.add(var1 * var20 * var5 * Math.cos(var9 + var22), var3 * var20 * Math.sin(var9 + var22), var18);
                Phenomena.P var25 = this.c.add(var1 * var20 * var5 * Math.cos(var11 + var22), var3 * var20 * Math.sin(var11 + var22), var18);
                this.sheet(
                    var13,
                    var14,
                    var25,
                    var24,
                    (var15 + var8) % 7 == 0 ? 16775387 : var7,
                    this.active * (0.11 + 0.07 * Math.sin((double)var8 * 0.47 + this.t + var16 * 9.0))
                );
                if (var15 == 3 && var8 % 3 == 0) {
                    this.dot(var24, 0.29, 16775387, this.active);
                }

                var13 = var24;
                var14 = var25;
            }
        }

        if (this.id == 7) {
            for (int var26 = 0; var26 < 26; var26++) {
                double var28 = var3 * ((double)var26 / 13.0 - 1.0);
                double var30 = var1 * Math.sqrt(Math.max(0.0, 1.0 - Math.pow(var28 / var3, 2.0))) * var5;

                for (int var34 : new int[]{-1, 1}) {
                    Phenomena.P var17 = this.c.add((double)var34 * var30, var28, 0.0);
                    Phenomena.P var35 = var17.add((double)var34 * noise(var26) * 4.0, 1.7, noise(var26 + 42) * 2.0);
                    this.line(var17, var35, 0.12, 16775387, this.load);
                    this.line(var35, var35.add((double)(var34 * 2), -0.8, 0.5), 0.057, 16763751, this.load);
                }
            }
        } else {
            for (int var27 = 0; var27 < 80; var27++) {
                double var29 = WorkCycle.frac(this.t * 0.24 + (double)var27 * 0.137);
                this.dot(
                    this.c.add(Math.cos((double)var27 * 6.72) * var1 * var29 * var5, Math.sin((double)var27 * 6.72) * var3 * var29, 0.5 + 5.0 * (1.0 - var29)),
                    0.16,
                    16775387,
                    this.load * Math.sin(Math.PI * var29)
                );
            }
        }
    }

    void cosmos() {
        if (this.id == 4) {
            double var17 = 11.0 + 1.8 * Math.cos(this.t * 2.0);

            for (int var20 = 0; var20 < 6; var20++) {
                for (int var23 = 0; var23 < 8; var23++) {
                    double var24 = (double)var20 * (Math.PI * 2) / 6.0;
                    double var26 = (double)(var20 + 1) * (Math.PI * 2) / 6.0;
                    double var27 = (double)(var23 - 4) * Math.PI / 8.0;
                    double var28 = var27 + (Math.PI / 8);
                    Phenomena.P var13 = this.c.polar(var24, var17 * Math.cos(var27), var17 * Math.sin(var27));
                    Phenomena.P var14 = this.c.polar(var26, var17 * Math.cos(var27), var17 * Math.sin(var27));
                    Phenomena.P var15 = this.c.polar(var26, var17 * Math.cos(var28), var17 * Math.sin(var28));
                    Phenomena.P var16 = this.c.polar(var24, var17 * Math.cos(var28), var17 * Math.sin(var28));
                    this.sheet(var13, var14, var15, var16, 7006975, (0.09 + 0.055 * Math.cos((double)(var20 + var23) + this.t)) * this.active);
                    this.line(var13, var16, 0.084, 16775387, this.load * 0.7);
                    this.line(var13, var14, 0.066, 7006975, this.load * 0.56);
                }
            }

            for (int var21 = 0; var21 < 5; var21++) {
                this.orb(
                    this.c.polar(this.t + (double)var21 * (Math.PI * 2) / 5.0, 5.0 * (1.0 - this.load), Math.sin((double)var21 + this.t) * 2.0),
                    1.36,
                    12484863,
                    this.active
                );
            }
        } else {
            double var1 = (double)(this.id == 46 ? 15 : 12) * WorkCycle.ramp(this.p, 0.14, 0.56);
            if (this.id == 46) {
                for (int var3 = 0; var3 < 8; var3++) {
                    this.orb(
                        this.c.polar((double)var3 * (Math.PI * 2) / 8.0, var1 * 0.63, Math.sin((double)var3 * 2.1) * var1 * 0.32),
                        var1 * (0.19 + 0.07 * Math.sin((double)var3 + this.t)),
                        var3 % 2 == 0 ? 7703295 : 7006975,
                        this.active
                    );
                }

                this.ring(this.c, var1, 0.16, this.t, 12484863, this.active, 1.0);
            } else {
                for (int var18 = 0; var18 < 180; var18++) {
                    double var4 = (double)var18 * 2.4 + this.t * 0.18;
                    double var6 = noise(var18 + 1) * 2.0 - 1.0;
                    double var8 = var1 * Math.sqrt(1.0 - var6 * var6);
                    Phenomena.P var10 = this.c.polar(var4, var8, var6 * var1);
                    this.dot(var10, 0.18 + 0.33 * noise(var18 + 7), var18 % 4 == 0 ? 16763751 : 7006975, this.active);
                    if (var18 % 3 == 0) {
                        this.line(this.c.mix(var10, 0.79), var10, 0.062, 16775387, this.active * (1.0 - this.release));
                    }
                }

                for (int var19 = 0; var19 < 6; var19++) {
                    Phenomena.P var22 = this.c.polar((double)var19 * (Math.PI * 2) / 6.0, var1 * 0.72, var1 * Math.sin((double)var19 * 2.45) * 0.48);
                    this.dot(var22, 1.19, 16763751, this.release);

                    for (int var5 = 0; var5 < 2; var5++) {
                        for (int var25 = 0; var25 < 34; var25++) {
                            double var7 = (double)var25 * 0.244 + this.t + Math.PI * (double)var5;
                            double var9 = (double)var25 * 0.119;
                            Phenomena.P var11 = var22.add(var9 * Math.cos(var7), var9 * Math.sin(var7) * 0.53, var9 * Math.sin(var7) * 0.82);
                            this.dot(var11, 0.24, var19 % 2 == 0 ? 16775387 : 12484863, this.release);
                        }
                    }
                }
            }

            this.orb(this.c, 2.8 * (1.0 - this.load) + 0.54, 16763751, this.active);
        }
    }

    void entropy() {
        double var1 = this.id == 30 ? 9.0 : 5.0;

        for (int var3 = 0; var3 < 98; var3++) {
            double var4 = noise(var3);
            double var6 = (Math.PI * 2) * noise(var3 + 300);
            double var8 = WorkCycle.ramp(this.p, 0.08 + 0.17 * var4, 0.56 + 0.18 * var4);
            if (this.id == 30) {
                Phenomena.P var10 = this.c.polar(var6 + this.t * (1.0 - var8), var1 * (0.6 + 0.35 * var4), Math.sin((double)var3) * var1 * 0.54);
                Phenomena.P var11 = this.c.polar((double)var3 * (Math.PI * 2) / 98.0, var1, 0.15);
                this.dot(var10.mix(var11, var8), 0.3, var8 > 0.67 ? 16738108 : (var3 % 2 == 0 ? 7006975 : 16775387), this.active * (1.0 - 0.77 * var8));
            } else {
                Phenomena.P var14 = this.c.polar(var6, var1 * var4, (noise(var3 + 67) - 0.5) * 6.0);
                double var15 = Math.sin(Math.PI * WorkCycle.frac(this.t * 0.52 + (double)var3 * 0.14));
                Phenomena.P var13 = at(this.sites[var3 % this.sites.length], 1.1);
                this.dot(var14.add(0.7 * var15, 0.0, 0.0).mix(var13, var8), 0.31, 7006975, this.active);
                this.dot(var14.add(-0.7 * var15, 0.0, 0.0), 0.27, 12484863, this.active * (1.0 - var8));
            }
        }
    }

    void compress() {
        for (WorkCycle.Site var4 : this.sites) {
            double var5 = this.id == 18 ? WorkCycle.frac(this.p - (double)((var4.x() - 7) / 12) * 0.036) : this.p;
            double var7 = this.id == 18 ? WorkCycle.ram(var5) / 2.58 : WorkCycle.ramp(var5, 0.15, 0.3) * (1.0 - WorkCycle.ramp(var5, 0.49, 0.78));
            Phenomena.P var9 = at(var4, var4.reach() - 0.6);

            for (int var10 = 0; var10 < 8; var10++) {
                double var11 = (1.0 - 0.58 * var7) * Math.min(1.9, var4.radius());
                Phenomena.P var13 = var9.add(0.0, (0.2 + (double)var10 * 0.32) * (1.0 - 0.86 * var7), 0.0);

                for (int var14 = 0; var14 < 5; var14++) {
                    double var15 = (double)(var14 - 2) * var11 * 0.39;
                    this.line(
                        var13.add(var15, 0.0, -var11 * 0.82),
                        var13.add(var15, 0.0, var11 * 0.82),
                        0.055,
                        var10 % 2 == 0 ? 16763751 : 7006975,
                        this.active * 0.65
                    );
                }
            }

            this.dot(var9, 1.45, 16775387, var7 * 0.58);
        }
    }

    void forge() {
        if (this.id == 60) {
            double var1 = 3.8 - 2.94 * this.load;
            this.orb(this.c, var1, 7006975, this.active);

            for (int var3 = 0; var3 < 92; var3++) {
                double var4 = this.t * 2.7 + (double)var3 * 2.4;
                this.dot(
                    this.c.polar(var4, var1 * (1.0 + 0.48 * noise(var3)), 0.19 * Math.sin((double)var3)), 0.22, var3 % 3 == 0 ? 16775387 : 7703295, this.active
                );
            }

            for (byte var14 = -1; var14 <= 1; var14 += 2) {
                this.line(
                    this.c,
                    this.c.add(5.5 * (double)var14 * this.load, 1.8 * (double)var14 * Math.cos(this.t), 1.8 * (double)var14 * Math.sin(this.t)),
                    0.24,
                    16775387,
                    this.load
                );
            }
        } else {
            Phenomena.P var12 = new Phenomena.P(60.0, 16.03 + 3.9 * this.load, 60.0);

            for (int var2 = 0; var2 < 3; var2++) {
                WorkCycle.Site var15 = null;
                int var16 = 0;

                for (WorkCycle.Site var8 : this.sites) {
                    if (var8.tool().equals("injector") && var16++ == var2) {
                        var15 = var8;
                        break;
                    }
                }

                if (var15 != null) {
                    Phenomena.P var17 = at(var15, 1.12);

                    for (int var18 = 0; var18 < 23; var18++) {
                        double var19 = WorkCycle.frac((double)var18 / 23.0 + this.t * 0.52);
                        double var9 = var19 * 12.0 + (double)var2 * (Math.PI * 2) / 3.0 + this.t;
                        Phenomena.P var11 = var17.mix(var12, var19)
                            .polar(var9, Math.sin(var19 * Math.PI) * 0.82, 0.38 * Math.cos(var9) * Math.sin(var19 * Math.PI));
                        this.dot(var11, 0.42 + 0.34 * var19, var2 == 0 ? 16738108 : (var2 == 1 ? 7006975 : 16763751), this.load);
                    }
                }
            }

            for (int var13 = 0; var13 < 3; var13++) {
                this.ring(var12, 1.7 + (double)var13 * 0.32, 0.31, this.t + (double)(var13 * 2), 16763751, this.load, 1.0);
            }

            this.dot(var12, 2.3, 16775387, this.load);
        }
    }

    void resolve() {
        if (this.id == 55) {
            Phenomena.P var12 = this.c;

            for (int var14 = 0; var14 < 52; var14++) {
                double var16 = WorkCycle.frac((double)var14 * 0.19 + this.t * 0.27);
                double var18 = Math.sin((double)var14) * 1.36;
                double var7 = Math.cos((double)var14) * 1.36;

                for (byte var9 = -1; var9 <= 1; var9 += 2) {
                    this.dot(
                        var12.add((double)var9 * (6.0 + var18 * var16), Math.sin((double)var14 * 2.4 + this.t) * 3.0 * var16, var7 * var16 * 1.9),
                        0.18,
                        var9 > 0 ? 16775387 : 7006975,
                        this.active
                    );
                }
            }
        } else {
            for (WorkCycle.Site var4 : this.sites) {
                for (int var5 = 0; var5 < 27; var5++) {
                    double var6 = WorkCycle.frac((double)var5 / 27.0 + this.t * 0.29);
                    double var8 = 0.36 + var6 * 1.2;
                    Phenomena.P var10 = at(var4, 0.58 + var6 * Math.min(var4.reach() * 0.78, 5.0))
                        .polar((double)var5 * (Math.PI * 2) / 9.0 + var6 * 4.0, Math.min(var8, var4.radius() * 0.86), 0.0);
                    this.dot(var10, 0.19, var5 % 2 == 0 ? 7006975 : 12484863, this.active * WorkCycle.pulse(var6));
                }
            }

            if (this.id == 5) {
                for (int var11 = 0; var11 < 3; var11++) {
                    Phenomena.P var13 = null;

                    for (int var15 = 0; var15 <= 64; var15++) {
                        double var17 = (double)var15 / 64.0;
                        double var19 = (Math.PI * 2) * (double)var11 / 3.0 + var17 * 19.0 - this.t;
                        double var20 = 9.0 + var17 * 69.0;
                        if (!(Math.abs(var20 - 24.0) < 0.78)
                            && !(Math.abs(var20 - 40.0) < 0.78)
                            && !(Math.abs(var20 - 56.0) < 0.78)
                            && !(Math.abs(var20 - 72.0) < 0.78)) {
                            Phenomena.P var21 = new Phenomena.P(34.0, var20, 34.0)
                                .polar(var19, (5.25 - 3.57 * var17) * (0.83 - 0.34 * this.load + 0.08 * Math.sin(this.t + var17 * 8.0)), 0.0);
                            if (var13 != null) {
                                this.line(var13, var21, 0.18, var11 == 0 ? 16763751 : 7703295, this.active);
                            }

                            var13 = var21;
                        } else {
                            var13 = null;
                        }
                    }
                }
            }
        }
    }

    void clock() {
        int var1 = 0;

        for (WorkCycle.Site var5 : this.sites) {
            if (this.id == 14 && var1 >= 2) {
                break;
            }

            Phenomena.P var6 = this.id == 14 ? this.c.add(var1 == 0 ? -27.0 : 27.0, -3.0, 0.0) : at(var5, Math.min(1.36, var5.reach() * 0.8));
            double var7 = this.id == 14 ? 13.8 : Math.min(2.3, var5.radius() + 0.45);

            for (int var9 = 0; var9 < 12; var9++) {
                double var10 = (Math.PI * 2) * (double)var9 / 12.0;
                this.line(var6.polar(var10, var7, 0.0), var6.polar(var10, var7 * 0.77, 0.0), 0.084, 16763751, this.active);
            }

            double var12 = this.t * (this.id == 14 ? (double)(var1 % 2 == 0 ? 1 : -1) : 0.3 + 0.42 * (double)var1);
            this.line(var6, var6.polar(var12, var7, 0.1), 0.12, 16775387, this.active);
            this.line(var6, var6.polar(var12 / 6.0, var7 * 0.56, 0.1), 0.16, 7006975, this.active);
            var1++;
        }
    }

    void fold() {
        for (int var1 = 0; var1 < 6; var1++) {
            double var2 = 2.45 - 1.33 * WorkCycle.ramp(this.p, (double)var1 * 0.07, 0.56 + (double)var1 * 0.052);
            this.ring(this.c, var2, (double)var1 * Math.PI / 6.0, this.t * 0.5 + (double)var1, 7703295, this.active * 0.52, 0.87);
        }
    }

    void ordinary() {
        int var1 = 0;

        for (WorkCycle.Site var5 : this.sites) {
            int var6 = var1++;
            double var7 = Math.min(6.0, var5.reach() * 0.79);
            double var9 = Math.min(1.86, Math.max(0.49, var5.radius()));
            double var11 = WorkCycle.frac(this.p - (double)var6 * 0.031);
            double var13 = WorkCycle.ramp(var11, 0.12, 0.6);
            double var15 = this.active;
            Phenomena.P var17 = at(var5, 0.61 + var7 * 0.38);
            switch (this.id) {
                case 0:
                case 34:
                case 43:
                case 80:
                    if (this.id == 0) {
                        var17 = this.c.mix(new Phenomena.P((double)var5.x(), (double)var5.y(), (double)var5.z()), 0.27);
                        var9 = 3.8;
                    }

                    for (int var41 = 0; var41 < 5; var41++) {
                        double var50 = WorkCycle.ramp(var11, (double)var41 * 0.1, (double)var41 * 0.1 + 0.36);
                        Phenomena.P var63 = var17.polar((double)var41 * 2.4, var50 * var9, (this.id == 43 ? var7 : 1.0) * var50 * 0.61);
                        this.line(var17, var63, 0.065, 7798704, var15);
                        this.orb(var63, (0.075 + var50 * 0.21) * var9, var41 % 2 == 0 ? 7798704 : 16763751, var15);
                    }
                    break;
                case 1:
                case 2:
                case 26:
                case 27:
                case 47:
                case 53:
                case 67:
                    if (var6 <= 0 || this.id == 26 || this.id == 2) {
                        Phenomena.P var40 = this.id == 2 ? var17 : (this.id == 26 ? this.c.add(0.0, -2.5, var6 == 0 ? -4.5 : 4.5) : this.c);
                        if (this.id != 26 || var6 <= 1) {
                            double var49 = this.id == 47
                                ? 4.4
                                : (
                                    this.id == 67
                                        ? 3.0
                                        : (this.id == 1 ? 2.25 : (this.id == 53 ? 2.24 : (this.id == 27 ? 2.89 : (this.id == 26 ? 1.85 : 0.39))))
                                );

                            for (int var62 = 0; var62 < 86; var62++) {
                                double var70 = WorkCycle.frac((double)var62 * 0.138 + this.t * 0.34);
                                double var81 = 1.0 - var70;
                                Phenomena.P var83 = var40.polar(
                                    (double)var62 * 2.4 + this.t * (2.0 - var81), var49 * (0.29 + 0.94 * var81), var49 * Math.sin((double)var62) * var81 * 0.23
                                );
                                this.dot(var83, var49 * 0.081, var62 % 3 == 0 ? 16763751 : 12484863, var15 * WorkCycle.pulse(var70));
                            }

                            this.orb(var40, var49 * (this.id == 53 ? 0.52 - 0.41 * var13 : 0.32), this.id == 26 ? 7703295 : 7006975, var15);
                        }
                    }
                    break;
                case 3:
                case 25:
                case 52:
                case 62:
                case 73:
                case 75:
                case 87:
                case 92:
                case 95:
                case 97:
                    double var39 = this.id != 87 && this.id != 95 && this.id != 97 ? var9 : (double)(this.id == 97 ? 5 : 8);
                    if (!(var39 > 3.0) || var6 <= 0) {
                        Phenomena.P var54 = var39 > 3.0 ? this.c : var17;

                        for (int var60 = 0; var60 < 48; var60++) {
                            double var69 = (Math.PI * 2) * (double)var60 / 48.0;
                            double var80 = this.id == 92 ? 0.25 * var39 * Math.sin(3.0 * var69 + this.t * 2.0) : 0.19 * var39 * Math.cos(2.0 * var69 + this.t);
                            this.dot(var54.polar(var69 + this.t, var39, var80), var39 * 0.13, var60 % 2 == 0 ? 16738108 : 7006975, var15 * 0.85);
                            if (var60 < 16) {
                                this.dot(var54.polar(-this.t * 2.0 + var69 * 0.17, var39, -var80), var39 * 0.14, 16775387, var15);
                            }
                        }

                        if (this.id == 3 || this.id == 62 || this.id == 75) {
                            double var61 = Math.pow(Math.abs(Math.cos(Math.PI * var11)), 0.68);

                            for (byte var77 = -1; var77 <= 1; var77 += 2) {
                                this.orb(var54.add((double)var77 * var39 * var61, 0.0, 0.0), var39 * 0.23, var77 > 0 ? 7006975 : 16738108, var15);
                            }

                            this.dot(var54, var39 * 2.0, 16775387, Math.pow(1.0 - var61, 3.0));
                        }
                    }
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 13:
                case 14:
                case 18:
                case 21:
                case 30:
                case 32:
                case 33:
                case 35:
                case 46:
                case 55:
                case 58:
                case 60:
                case 63:
                case 69:
                case 70:
                case 77:
                case 88:
                case 90:
                case 91:
                case 93:
                case 94:
                case 96:
                case 98:
                case 100:
                default:
                    throw new IllegalArgumentException("No cycle for " + this.id);
                case 8:
                case 9:
                case 22:
                case 23:
                case 37:
                case 45:
                case 56:
                case 82:
                case 85:
                    double var38 = var7 * (0.14 + 0.73 * var13);

                    for (int var53 = 0; var53 < 18; var53++) {
                        double var59 = (double)var53 * (Math.PI * 2) / 18.0;
                        if (this.id != 9 && this.id != 23 && this.id != 45 && this.id != 37) {
                            double var76 = WorkCycle.frac((double)var53 * 0.19 + this.t * 0.67);
                            this.dot(
                                at(var5, 0.59 + var76 * var7).polar(var59, var9 * (1.0 - var76) * 0.72, 0.0),
                                var9 * (0.11 + 0.18 * var76),
                                var76 < 0.45 ? 16763751 : 16738108,
                                var15 * WorkCycle.pulse(var76)
                            );
                        } else {
                            double var75 = this.id == 37 ? 0.075 : var9 * 0.52;
                            Phenomena.P var82 = at(var5, 0.66);
                            Phenomena.P var26 = at(var5, var38 + 0.68);
                            if (this.id == 9) {
                                double var84 = var75 * 0.72;
                                this.sheet(
                                    var82.add(var75 * Math.cos(var59), var75 * Math.sin(var59), 0.0),
                                    var82.add(var75 * Math.cos(var59 + 0.35), var75 * Math.sin(var59 + 0.35), 0.0),
                                    var26.add(var84 * Math.cos(var59 + 0.35), var84 * Math.sin(var59 + 0.35), 0.0),
                                    var26.add(var84 * Math.cos(var59), var84 * Math.sin(var59), 0.0),
                                    var53 % 2 == 0 ? 7006975 : 16775387,
                                    var15 * 0.4
                                );
                            } else {
                                this.sheet(
                                    var82.polar(var59, var75, 0.0),
                                    var82.polar(var59 + 0.35, var75, 0.0),
                                    var26.polar(var59 + 0.35, var75 * 0.72, 0.0),
                                    var26.polar(var59, var75 * 0.72, 0.0),
                                    var53 % 2 == 0 ? 7006975 : 16775387,
                                    var15 * 0.4
                                );
                            }
                        }
                    }

                    this.dot(at(var5, 0.7), var9 * 1.2, this.id == 45 ? 7006975 : 16763751, var15 * 0.72);
                    break;
                case 10:
                case 11:
                case 17:
                case 24:
                case 48:
                case 49:
                case 54:
                case 59:
                case 61:
                case 65:
                case 68:
                case 71:
                case 76:
                case 78:
                case 101:
                    this.optics(var5, var17, var9, var7, var11, var6);
                    break;
                case 12:
                case 16:
                case 29:
                case 64:
                case 72:
                case 81:
                case 84:
                case 86:
                case 89:
                case 99:
                    if (this.id != 86 && this.id != 89) {
                        if (this.id == 29 || this.id == 64) {
                            Phenomena.P var37 = this.id == 29 ? this.c : at(var5, 1.3);
                            double var48 = this.id == 29 ? 12.0 : var9;

                            for (int var58 = 0; var58 < 18; var58++) {
                                double var68 = (double)var58 * (Math.PI * 2) / 18.0 + this.t * 0.42;
                                this.dot(var37.polar(var68, var48, var48 * 0.47 * Math.sin(var68 + (double)var6)), var48 * 0.026, 16763751, var15);
                            }
                        } else {
                            for (int var36 = 0; var36 < 28; var36++) {
                                double var47 = WorkCycle.frac((double)var36 * 0.371 + this.t * (this.id == 16 ? 0.45 : 1.03));
                                double var57 = (double)var36 * 3.4;
                                Phenomena.P var73 = at(var5, 0.75 + (this.id == 12 ? 1.0 - var47 : var47) * var7);
                                double var79 = var9 * (this.id == 12 ? 1.0 - var47 : 0.14 + var47);
                                var73 = var73.add(
                                    var5.dx() == 0 ? Math.cos(var57) * var79 : 0.0,
                                    var5.dy() == 0 ? Math.sin(var57) * var79 : 0.0,
                                    var5.dz() == 0 ? Math.cos(var57 + 0.72) * var79 : 0.0
                                );
                                if (this.id == 16) {
                                    var73 = var73.mix(this.c, var47 * 0.52);
                                }

                                this.dot(
                                    var73,
                                    var9 * 0.21,
                                    this.id != 16 && this.id != 12 && this.id != 99 ? (var47 < 0.39 ? 16775387 : 16738108) : 7006975,
                                    Math.sin(Math.PI * var47) * var15
                                );
                            }
                        }
                    } else {
                        Phenomena.P var35 = at(var5, 0.84);

                        for (int var46 = 1; var46 <= 12; var46++) {
                            double var52 = (double)var46 / 12.0;
                            Phenomena.P var67 = at(var5, 0.84 + var52 * var7).polar((double)(var46 * 31) + 9.0 * this.t, 0.34 * Math.sin(var52 * Math.PI), 0.0);
                            this.line(var35, var67, 0.09, 7006975, var15 * (0.68 + 0.24 * Math.sin(this.t * 23.0)));
                            var35 = var67;
                        }
                    }
                    break;
                case 15:
                case 20:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 50:
                case 66:
                    if (this.id == 15 || this.id == 39 || this.id == 42 || this.id == 40) {
                        for (int var33 = 0; var33 < 3; var33++) {
                            double var44 = 0.68 + var7 * (0.16 + 0.29 * (double)var33) * var13;
                            Phenomena.P var56 = at(var5, var44);

                            for (int var65 = 0; var65 < 16; var65++) {
                                double var72 = (double)var65 * (Math.PI * 2) / 16.0;
                                double var25 = var72 + (Math.PI / 8);
                                double var27 = 0.82 * var9 * (this.id == 40 ? 0.46 + 0.2 * (double)var33 : 1.0);
                                Phenomena.P var29 = var56.polar(var72, var27, 0.06 * Math.sin(3.0 * var72 + this.t));
                                Phenomena.P var30 = var56.polar(var25, var27, 0.06 * Math.sin(3.0 * var25 + this.t));
                                this.sheet(
                                    var29,
                                    var30,
                                    var30.add(0.0, -0.15 * var7 * var13, 0.0),
                                    var29.add(0.0, -0.15 * var7 * var13, 0.0),
                                    dyes[var33],
                                    var15 * 0.26
                                );
                                this.sheet(var29, var30, var56, var56, dyes[var33], var15 * 0.27);
                            }
                        }
                    }

                    for (int var34 = 0; var34 < 30; var34++) {
                        int var45 = var34 % 3;
                        double var51 = noise(var34 + var6 * 37) * (1.0 - var13) + var13 * ((double)var45 + 0.5) / 3.0;
                        double var66 = (double)var34 * 2.4 + this.t * (this.id == 40 ? 4.0 : 0.48);
                        Phenomena.P var78 = at(var5, 0.64 + var51 * var7).polar(var66, var9 * (this.id == 40 ? 0.18 + (double)var45 * 0.28 : 0.48), 0.0);
                        this.dot(var78, var9 * 0.117, var45 == 0 ? 12484863 : (var45 == 1 ? 7006975 : 16763751), var15);
                    }

                    if (this.id == 41 || this.id == 38 || this.id == 66) {
                        this.orb(var17, 0.49 * var9 * this.release, 7798704, var15);
                    }
                    break;
                case 19:
                case 51:
                case 57:
                case 74:
                case 79:
                    if (this.id == 57) {
                        var17 = at(var5, Math.min(2.0, var5.reach()));
                        if (var5.x() == 3) {
                            var17 = var17.add(1.35, 0.0, 0.0);
                        }

                        if (var5.y() == 14) {
                            var17 = var17.add(var5.x() == 23 ? -1.6 : 0.0, -0.91, 0.0);
                        }

                        var9 = var5.reach() < 2.0 ? 0.39 : 0.84;
                    }

                    for (int var32 = 0; var32 < 8; var32++) {
                        double var43 = (Math.PI * 2) * (double)var32 / 8.0 + this.t * 0.32;
                        Phenomena.P var55 = var17.polar(var43, var9, 0.43 * Math.sin(2.0 * var43 + this.t));
                        Phenomena.P var64 = var17.polar(var43 + (Math.PI * 3.0 / 4.0), var9, 0.43 * Math.sin(2.0 * (var43 + (Math.PI * 3.0 / 4.0)) + this.t));
                        int var71 = noise(var32 + var6 * 9) < var13 ? 7006975 : 12484863;
                        this.line(var55, var64, 0.041, var71, var15 * 0.53);
                        this.dot(var55, 0.18, var71, var15);
                        double var24 = WorkCycle.frac(this.t * 0.8 + (double)var32 * 0.18);
                        this.dot(var55.mix(var64, var24), 0.093, 16775387, var15 * WorkCycle.pulse(var24));
                    }
                    break;
                case 28:
                case 44:
                case 83:
                    Phenomena.P var31 = at(var5, 0.63 + var7 * (this.id == 44 ? WorkCycle.ramp(var11, 0.36, 0.47) : var13));

                    for (int var42 = 0; var42 < 23; var42++) {
                        double var20 = WorkCycle.frac(this.t * 0.7 + (double)var42 * 0.07);
                        this.dot(
                            this.id == 28
                                ? new Phenomena.P(
                                    this.c.x() + 0.32 * Math.cos((double)var42 * 2.4),
                                    (double)var5.y() + 0.43 * var20,
                                    this.c.z() + (double)(var42 % 2 == 0 ? 1 : -1) * (1.26 + 0.38 * var20)
                                )
                                : (
                                    this.id == 44
                                        ? var31.add(0.0, -0.2 + 0.21 * Math.sin((double)var42 * 2.4), 0.19 * Math.cos((double)var42 * 2.4))
                                        : var31.polar((double)var42 * 2.4, var20 * var9, 0.72 * Math.sin(var20 * Math.PI))
                                ),
                            0.14,
                            this.id == 28 ? 16763751 : 16775387,
                            var15 * (1.0 - var20)
                        );
                    }
                    break;
                case 31:
                case 36:
                    if (this.id == 36) {
                        var17 = var17.add(0.0, 0.0, Math.min(0.0, 40.0 - var17.z()));
                    }

                    for (int var18 = 0; var18 < 9; var18++) {
                        double var19 = (double)var18 * (Math.PI * 2) / 9.0;
                        Phenomena.P var21 = var17.add(var9 * Math.cos(var19), 0.3 * Math.sin(this.t + var19), -var9);
                        Phenomena.P var22 = var17.add(var9 * Math.cos(var19 + this.t), -0.3 * Math.sin(this.t + var19), var9);
                        this.line(var21, var22, 0.05, var18 % 2 == 0 ? 7006975 : 16763751, var15);
                        double var23 = WorkCycle.frac(var11 * 2.0 + (double)var18 * 0.07);
                        this.dot(var21.mix(var22, var23), 0.12, 16775387, var15 * WorkCycle.pulse(var23));
                    }
            }
        }
    }

    void optics(WorkCycle.Site var1, Phenomena.P var2, double var3, double var5, double var7, int var9) {
        Phenomena.P var10 = at(var1, 0.65 + var5 * 0.75);
        if (this.id == 54) {
            var3 = Math.min(var3, 0.93);
            var10 = at(var1, 0.67);
        }

        if (this.id == 59) {
            var3 = 1.28;
        }

        for (int var11 = 0; var11 < 12; var11++) {
            double var12 = (Math.PI * 2) * (double)var11 / 12.0;
            double var14 = Math.cos(var12) * var3;
            double var16 = Math.sin(var12) * var3;
            Phenomena.P var18 = at(var1, 0.78)
                .add(var1.dx() == 0 ? var14 : 0.0, var1.dy() == 0 ? var16 : 0.0, var1.dz() != 0 ? 0.0 : (var1.dy() != 0 ? var16 : var14));
            if (this.id == 54) {
                var18 = var18.mix(this.c, 0.21);
                var10 = at(var1, 0.67).mix(this.c, 0.21);
            }

            if (this.id != 101 && this.id != 59 && this.id != 48) {
                if (this.id != 24 && this.id != 68 && this.id != 10 && this.id != 61) {
                    this.line(var18, var10, 0.036, var11 % 3 == 0 ? 16763751 : 7006975, 0.46 * this.active);
                    double var28 = WorkCycle.frac(this.t * 0.68 + (double)var11 * 0.051);
                    this.dot(var18.mix(var10, var28), 0.083, 16775387, this.active * WorkCycle.pulse(var28));
                } else {
                    Phenomena.P var27 = var2.polar(var12, var3 * 0.78, (var7 - 0.5) * var5 * 0.67);
                    Phenomena.P var29 = var2.add(0.0, (var7 - 0.5) * var5 * 0.67, 0.0);
                    Phenomena.P var30 = var29.polar(var12 + (Math.PI / 6), var3 * 0.78, 0.0);
                    this.sheet(var29, var27, var30, var29, 7006975, 0.19 * this.active);
                    this.dot(var27, 0.11, 7006975, this.active);
                    this.line(var27, var29, 0.027, 7006975, 0.32 * this.active);
                }
            } else {
                Phenomena.P var19 = this.id == 59 ? var10.add(var14 * 1.35, 0.0, var16 * 1.35) : var10.add(var14 * 1.35, var16 * 1.35, 0.0);

                for (int var20 = 1; var20 <= 3; var20++) {
                    double var21 = var12 + 0.18 * this.t;
                    double var23 = var3 * 0.47 * (double)var20;
                    double var25 = Math.pow(Math.cos(3.0 * var21 + 0.6 * (double)var20 + this.t), 4.0);
                    this.dot(
                        this.id == 59 ? var10.polar(var21, var23, 0.0) : var10.add(var23 * Math.cos(var21), var23 * Math.sin(var21), 0.0),
                        0.14,
                        var20 == 1 ? 16775387 : 7006975,
                        var25 * this.active
                    );
                }

                this.dot(var19, 0.18, 16775387, this.active * Math.pow(Math.cos((double)var11 * Math.PI / 3.0 + this.t), 2.0));
                this.line(var18, var10, 0.027, 12484863, 0.43 * this.active);
            }
        }

        this.dot(var10, 0.42, 16763751, this.load);
    }

    interface Ink {
        void mark(int var1, double var2, double var4, Phenomena.P var6, Phenomena.P var7, Phenomena.P var8, Phenomena.P var9);
    }

    static record P(double x, double y, double z) {
        Phenomena.P add(double var1, double var3, double var5) {
            return new Phenomena.P(this.x + var1, this.y + var3, this.z + var5);
        }

        Phenomena.P mix(Phenomena.P var1, double var2) {
            return this.add((var1.x - this.x) * var2, (var1.y - this.y) * var2, (var1.z - this.z) * var2);
        }

        Phenomena.P polar(double var1, double var3, double var5) {
            return this.add(var3 * Math.cos(var1), var5, var3 * Math.sin(var1));
        }
    }
}
