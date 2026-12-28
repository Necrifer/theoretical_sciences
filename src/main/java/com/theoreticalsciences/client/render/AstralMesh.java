// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import java.util.ArrayList;
import java.util.List;

final class AstralMesh {
    static final List<List<AstralMesh.Face>> baked = new ArrayList<>();

    static AstralMesh.P[] rim(double var0, double var2, double var4, double var6, double var8) {
        double var10 = Math.min(var6, var8) * 0.24;
        return new AstralMesh.P[]{
            new AstralMesh.P(var0 - var6 + var10, var2, var4 - var8),
            new AstralMesh.P(var0 + var6 - var10, var2, var4 - var8),
            new AstralMesh.P(var0 + var6, var2, var4 - var8 + var10),
            new AstralMesh.P(var0 + var6, var2, var4 + var8 - var10),
            new AstralMesh.P(var0 + var6 - var10, var2, var4 + var8),
            new AstralMesh.P(var0 - var6 + var10, var2, var4 + var8),
            new AstralMesh.P(var0 - var6, var2, var4 + var8 - var10),
            new AstralMesh.P(var0 - var6, var2, var4 - var8 + var10)
        };
    }

    static void cap(AstralMesh.Sink var0, AstralMesh.P[] var1, int var2) {
        var0.face(var2, var1[0], var1[1], var1[4], var1[5]);
        var0.face(var2, var1[1], var1[2], var1[3], var1[4]);
        var0.face(var2, var1[7], var1[0], var1[5], var1[6]);
    }

    static void plate(
        AstralMesh.Sink var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, int var17, int var18
    ) {
        AstralMesh.P[] var19 = rim(var1, var5, var3, var9, var11);
        AstralMesh.P[] var20 = rim(var1, var7, var3, var13, var15);

        for (int var21 = 0; var21 < 8; var21++) {
            int var22 = (var21 + 1) % 8;
            var0.face(var21 == 0 ? var17 : var18, var19[var21], var19[var22], var20[var22], var20[var21]);
        }

        cap(var0, var19, var18);
        cap(var0, var20, var18);
    }

    static void blade(
        AstralMesh.Sink var0,
        double var1,
        double var3,
        double var5,
        double var7,
        double var9,
        double var11,
        double var13,
        double var15,
        double var17,
        int var19,
        int var20
    ) {
        double var21 = Math.hypot(var7 - var1, var9 - var3);
        double var23 = (var9 - var3) / var21;
        double var25 = (var1 - var7) / var21;
        AstralMesh.P var27 = new AstralMesh.P(var1 - var13 * var23, var3 - var13 * var25, var5);
        AstralMesh.P var28 = new AstralMesh.P(var1 + var13 * var23, var3 + var13 * var25, var5);
        AstralMesh.P var29 = new AstralMesh.P(var7 + var15 * var23, var9 + var15 * var25, var11);
        AstralMesh.P var30 = new AstralMesh.P(var7 - var15 * var23, var9 - var15 * var25, var11);
        AstralMesh.P var31 = back(var27, var17);
        AstralMesh.P var32 = back(var28, var17);
        AstralMesh.P var33 = back(var29, var17);
        AstralMesh.P var34 = back(var30, var17);
        var0.face(var19, var27, var28, var29, var30);
        var0.face(var19, var32, var31, var34, var33);
        var0.face(var20, var27, var31, var32, var28);
        var0.face(var20, var30, var29, var33, var34);
        var0.face(var20, var27, var30, var34, var31);
        var0.face(var20, var28, var32, var33, var29);
    }

    static AstralMesh.P back(AstralMesh.P var0, double var1) {
        return new AstralMesh.P(var0.x, var0.y, var0.z + var1);
    }

    static void build(int var0, AstralMesh.Sink var1) {
        int var2 = var0 % 2 == 0 ? -1 : 1;
        switch (var0) {
            case 0:
                plate(var1, 0.0, 0.0, -8.55, -6.05, 4.94, 4.94, 4.64, 4.64, 0, 1);
                plate(var1, 0.0, 0.0, -8.8, -8.32, 4.9, 4.9, 5.0, 5.0, 4, 4);
                plate(var1, 0.0, 0.0, -6.36, -5.88, 4.8, 4.8, 4.67, 4.67, 4, 4);

                for (int var17 : new int[]{-1, 1}) {
                    blade(var1, (double)var17 * 4.54, -7.5, -4.36, (double)var17 * 4.32, -1.0, -4.42, 0.65, 0.24, 3.4, 13, 4);
                    blade(var1, (double)var17 * 1.25, -6.15, -5.07, (double)var17 * 4.6, -8.4, -5.07, 0.32, 0.36, 0.38, 4, 7);

                    for (int var7 = 0; var7 < 3; var7++) {
                        double var8 = (double)var17 * (4.1 - (double)var7 * 1.17);
                        double var10 = -4.75 + (double)var7 * 3.45;
                        blade(
                            var1,
                            var8,
                            -7.65,
                            var10,
                            (double)var17 * (6.55 - (double)var7 * 0.75),
                            -11.5 + (double)var7 * 0.35,
                            var10 + 1.35,
                            1.0,
                            0.09,
                            0.76,
                            4,
                            7
                        );
                        blade(
                            var1,
                            var8,
                            -7.8,
                            var10 - 0.09,
                            (double)var17 * (6.1 - (double)var7 * 0.75),
                            -10.87 + (double)var7 * 0.35,
                            var10 + 1.23,
                            0.58,
                            0.07,
                            0.14,
                            17 + var7,
                            5
                        );
                    }
                }

                blade(var1, 0.0, -6.6, -5.08, 0.0, -12.6, -4.83, 1.68, 0.1, 0.88, 4, 7);
                blade(var1, 0.0, -6.5, -5.17, 0.0, -11.54, -5.0, 1.26, 0.08, 0.2, 12, 5);
                plate(var1, 0.0, -5.18, -8.42, -5.54, 1.99, 0.42, 1.46, 0.42, 8, 4);
                break;
            case 1:
                plate(var1, 0.0, 0.0, -0.36, 5.84, 4.45, 2.71, 4.84, 3.12, 9, 10);
                plate(var1, 0.0, 0.0, 5.78, 10.28, 4.81, 3.0, 4.37, 2.52, 12, 0);
                plate(var1, 0.0, 0.0, -0.54, 0.09, 4.33, 2.67, 4.67, 2.98, 4, 4);

                for (int var6 : new int[]{-1, 1}) {
                    blade(var1, (double)var6 * 4.44, 0.09, -3.04, (double)var6 * 0.04, 4.22, -3.45, 0.55, 0.44, 0.52, 4, 7);
                    blade(var1, (double)var6 * 4.5, 1.49, -3.21, (double)var6 * 0.1, 5.72, -3.56, 0.44, 0.15, 0.46, 5, 4);
                    blade(var1, (double)var6 * 3.86, 5.87, -3.06, (double)var6 * 2.24, 9.9, -2.64, 0.71, 0.38, 0.4, 1, 4);
                    blade(var1, (double)(var6 * 1), 6.0, 2.63, (double)var6 * 3.26, 1.0, 3.18, 0.76, 0.96, 1.3, 13, 4);
                }

                plate(var1, 0.0, -3.67, 3.23, 6.53, 1.79, 0.38, 1.37, 0.34, 20, 4);
                break;
            case 2:
            case 3:
            case 9:
            case 10:
                if (var0 < 4) {
                    var2 = -var2;
                }

                double var12 = 0.88 * (double)var2;
                if (var0 < 4) {
                    plate(var1, var12, 0.0, -2.92, -1.56, 1.88, 1.92, 3.14, 3.14, 4, 4);
                    plate(var1, var12, 0.0, -1.58, 1.05, 3.14, 3.14, 2.83, 2.88, 11, 2);
                    plate(var1, var12, 0.0, 1.0, 1.52, 2.91, 2.96, 2.78, 2.81, 4, 4);
                    blade(var1, (double)var2 * 2.69, 0.6, -1.51, (double)var2 * 5.3, -2.87, -0.29, 1.0, 0.1, 2.6, 17, 4);
                }

                plate(var1, var12, 0.0, 1.5, 8.98, 2.46, 2.39, 2.46, 2.36, 1, 0);
                plate(var1, var12, 0.0, 4.36, 5.04, 2.7, 2.61, 2.7, 2.61, 4, 4);
                plate(var1, var12, 0.0, 5.0, 8.78, 2.68, 2.6, 2.56, 2.48, 13, 10);
                plate(var1, var12, 0.0, 8.66, 9.32, 2.63, 2.57, 2.55, 2.5, 6, 4);
                break;
            case 4:
                plate(var1, 0.0, 0.0, 10.0, 12.26, 4.5, 2.77, 4.59, 2.82, 14, 14);
                break;
            case 5:
            case 6:
                plate(var1, (double)var2 * 0.28, 0.0, 0.08, 7.59, 2.17, 2.52, 2.14, 2.37, 11, 0);
                blade(var1, (double)var2 * 1.89, 0.51, -2.42, (double)var2 * 2.84, 5.79, -2.1, 0.53, 0.35, 4.34, 13, 4);
                plate(var1, (double)var2 * 0.19, -2.52, 3.93, 7.24, 1.89, 0.51, 1.38, 0.45, 22, 4);
                break;
            case 7:
            case 8:
                plate(var1, (double)var2 * 0.27, 0.0, 7.12, 10.32, 2.17, 2.56, 2.16, 2.66, 12, 1);
                plate(var1, (double)var2 * 0.27, 0.0, 7.23, 7.79, 2.21, 2.63, 2.2, 2.64, 4, 4);
                plate(var1, (double)var2 * 0.32, -0.49, 9.86, 11.58, 2.18, 2.88, 2.2, 3.33, 1, 0);
                plate(var1, (double)var2 * 0.32, -0.49, 11.52, 12.19, 2.23, 3.36, 2.2, 3.31, 4, 4);

                for (int var3 = 0; var3 < 3; var3++) {
                    blade(
                        var1,
                        (double)var2 * 2.19,
                        10.38,
                        -1.0 + (double)var3 * 0.71,
                        (double)var2 * (4.6 - (double)var3 * 0.37),
                        5.87 + (double)var3 * 1.11,
                        1.0 + (double)var3 * 0.85,
                        0.76,
                        0.08,
                        0.5,
                        16 + var3,
                        4
                    );
                }
        }
    }

    static void orbit(AstralMesh.Sink var0, double var1, int var3, int var4, double var5, double var7, double var9, double var11, double var13) {
        for (int var15 = 0; var15 < 2 * var4; var15++) {
            double var16 = var1 + Math.PI * (double)var15 / (double)var4;
            double var18 = var7 * Math.sin(var16);
            double var20 = -var9 * Math.cos(var16);
            double var22 = var5 + var11 * Math.sin(var16 + 0.6) + 0.31 * Math.sin(2.0 * var16 + var1);
            double var24 = var13 * (var15 % 2 == 0 ? 0.5 : 0.19 + 0.09 * Math.sin(var1 * 5.0 + (double)var15));
            double var26 = var24 * Math.cos(var16);
            double var28 = var24 * Math.sin(var16);
            var0.face(
                var15 % 2 == 0 ? 24 + (var3 + var15 / 2) % 16 : 40,
                new AstralMesh.P(var18 - var26, var22 - var24, var20 - var28),
                new AstralMesh.P(var18 + var26, var22 - var24, var20 + var28),
                new AstralMesh.P(var18 + var26, var22 + var24, var20 + var28),
                new AstralMesh.P(var18 - var26, var22 + var24, var20 - var28)
            );
        }
    }

    static AstralMesh.P ring(double var0, double var2, double var4) {
        return new AstralMesh.P(Math.sin(var0) * var2, var4 + 0.13 * var2 * Math.cos(var0), -Math.cos(var0) * var2);
    }

    static void draw(int var0, double var1, double var3, AstralMesh.Sink var5) {
        for (AstralMesh.Face var7 : baked.get(var0)) {
            var5.face(var7.tile, var7.a, var7.b, var7.c, var7.d);
        }

        if (var0 == 0) {
            double var14 = -12.6 + 0.29 * Math.sin(var1 * 2.0);

            for (int var8 = 0; var8 < 32; var8++) {
                double var9 = var1 * 0.25 + Math.PI * (double)var8 / 16.0;
                double var11 = var9 + (Math.PI / 16);
                int var13 = var8 % 8 == 0 ? 6 : 4;
                var5.face(var13, ring(var9, 7.0, var14), ring(var11, 7.0, var14), ring(var11, 7.0, var14 + 0.34), ring(var9, 7.0, var14 + 0.34));
                var5.face(var13, ring(var9, 6.56, var14), ring(var11, 6.56, var14), ring(var11, 7.0, var14), ring(var9, 7.0, var14));
            }

            orbit(var5, var1 * 0.5, 0, 7, var14 - 1.88, 7.42, 7.42, 1.0, 3.31);
        } else if (var0 == 1) {
            orbit(var5, -var1 * 0.75, 7, 8, 5.64, 11.8, 6.65, 3.29, 3.47);
            if (var3 >= 0.0) {
                wings(var5, var1, var3);
            }
        } else if (var0 == 4) {
            orbit(var5, var1 * 0.75, 14, 6, 13.38, 6.65, 5.4, 1.31, 2.86);
        } else if (var0 == 7 || var0 == 8) {
            orbit(var5, (double)(var0 == 7 ? 1 : -1) * var1 * 1.25, var0 + 2, 3, 8.94, 3.45, 4.48, 1.28, 2.07);
        }
    }

    static void wings(AstralMesh.Sink var0, double var1, double var3) {
        for (int var8 : new int[]{-1, 1}) {
            double var9 = Math.sin(3.5 * var1);
            double var11 = (double)var8 * (4.65 + var3 * 6.8);
            double var13 = 0.59 - var3 * (5.5 + var9 * 1.6);
            double var15 = 4.1 + var3 * (3.0 + 2.0 * Math.cos(var1 * 3.5));
            blade(var0, (double)var8 * 1.48, 5.0, 3.3, var11, var13, var15, 0.94, 1.23, 1.15, 13, 4);

            for (int var17 = 0; var17 < 9; var17++) {
                double var18 = (double)var17 / 8.0;
                double var20 = Math.sin(var1 * 3.5 - 0.95 - var18);
                double var22 = (1.0 - var3) * (4.6 - var18 * 6.25) + var3 * (16.0 - 18.0 * var18);
                double var24 = (1.0 - var3) * (7.8 + 8.0 * var18) + var3 * (-5.9 + 21.0 * var18 - 2.76 * var20);
                double var26 = 2.1 + var18 + var3 * (3.0 + 3.0 * Math.cos(var1 * 3.5 - 1.0 - var18));
                double var28 = var11 - (double)var8 * var18 * (1.8 + var3 * 5.0);
                double var30 = var13 + var18 * (2.0 + 5.0 * var3);
                double var32 = var15 + var18 * 0.67;
                blade(var0, var28, var30, var32, var28 + (double)var8 * var22, var30 + var24, var32 + var26, 1.02 + var3 * 1.03, 0.07, 0.42, 16 + var17 % 4, 4);
                blade(
                    var0,
                    var28,
                    var30,
                    var32 - 0.44,
                    var28 + (double)var8 * var22 * 0.57,
                    var30 + var24 * 0.57,
                    var32 - 0.44 + var26 * 0.57,
                    0.93 + var3,
                    0.08,
                    0.41,
                    19 - var17 % 4,
                    5
                );
            }

            plate(var0, var11, var15, var13 - 1.29, var13 + 1.32, 1.51, 1.02, 1.32, 0.98, 21, 22);
        }
    }

    static {
        for (int var0 = 0; var0 < 11; var0++) {
            ArrayList var1 = new ArrayList();
            build(var0, (var1x, var2, var3, var4, var5) -> var1.add(new AstralMesh.Face(var1x, var2, var3, var4, var5)));
            baked.add(List.copyOf(var1));
        }
    }

    static record Face(int tile, AstralMesh.P a, AstralMesh.P b, AstralMesh.P c, AstralMesh.P d) {
    }

    static record P(double x, double y, double z) {
    }

    interface Sink {
        void face(int var1, AstralMesh.P var2, AstralMesh.P var3, AstralMesh.P var4, AstralMesh.P var5);
    }
}
