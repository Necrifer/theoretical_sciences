// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

final class Rig14 {
    float opacity = 1.0F;
    final PoseStack p;
    final VertexConsumer skin;
    final VertexConsumer shine;
    final VertexConsumer veil;
    final int l;
    final int o;
    final double t;
    final double w;
    final double a;
    static final int[] sides = new int[]{-1, 1};
    static final int ink = 2432818;
    static final int ivory = 16774103;
    static final int gold = 16762193;
    static final int ice = 10417663;

    Rig14(PoseStack var1, VertexConsumer var2, VertexConsumer var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9) {
        this.p = var1;
        this.skin = var2;
        this.shine = var3;
        this.veil = var4;
        this.l = var5;
        this.o = var6;
        this.t = (double)var7;
        this.w = (double)var8;
        this.a = (double)var9;
    }

    double s(double var1) {
        return Math.sin(var1);
    }

    void move(double var1, double var3, double var5) {
        this.p.translate((float)var1, (float)var3, (float)var5);
    }

    void joint(double var1, double var3, double var5, double var7, double var9, double var11) {
        this.p.pushPose();
        this.move(var1, var3, var5);
        if (var9 != 0.0) {
            this.p.mulPose(Axis.YP.rotation((float)var9));
        }

        if (var7 != 0.0) {
            this.p.mulPose(Axis.XP.rotation((float)var7));
        }

        if (var11 != 0.0) {
            this.p.mulPose(Axis.ZP.rotation((float)var11));
        }
    }

    void end() {
        this.p.popPose();
    }

    void box(VertexConsumer var1, int var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15) {
        ProcMesh.box(
            this.p,
            var1,
            (float)(var3 - var9 / 2.0),
            (float)(var5 - var11 / 2.0),
            (float)(var7 - var13 / 2.0),
            (float)(var3 + var9 / 2.0),
            (float)(var5 + var11 / 2.0),
            (float)(var7 + var13 / 2.0),
            (int)((float)(var2 >>> 24) * this.opacity) << 24 | var2 & 16777215,
            var15,
            this.o
        );
    }

    void b(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
        this.box(this.skin, var1 | 0xFF000000, var2, var4, var6, var8, var10, var12, this.l);
    }

    void g(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
        this.box(this.shine, var1 | 0xFF000000, var2, var4, var6, var8, var10, var12, 15728880);
    }

    void film(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
        this.box(this.veil, var1 | -1342177280, var2, var4, var6, var8, var10, var12, this.l);
    }

    void eyes(double var1, double var3, double var5, double var7, int var9) {
        for (int var13 : sides) {
            this.b(var9, var1 * (double)var13, var3, var5, var7, this.t % 93.0 < 2.0 ? 0.22 * var7 : var7 * 1.25, 0.35 * var7);
        }
    }

    void scale(double var1) {
        this.p.scale((float)var1, (float)var1, (float)var1);
    }

    void roll(double var1) {
        this.p.mulPose(Axis.ZP.rotation((float)var1));
    }

    void yaw(double var1) {
        this.p.mulPose(Axis.YP.rotation((float)var1));
    }

    void pitch(double var1) {
        this.p.mulPose(Axis.XP.rotation((float)var1));
    }

    double c(double var1) {
        return Math.cos(var1);
    }

    double act(double var1, double var3) {
        return this.s(Math.PI * Math.clamp(var1 / var3, 0.0, 1.0));
    }

    void ring(double var1, double var3, int var5, int var6) {
        for (int var7 = 0; var7 < var6; var7++) {
            double var8 = (double)var7 * 6.283185 / (double)var6;
            this.joint(var1 * this.c(var8), var1 * this.s(var8), 0.0, 0.0, 0.0, var8);
            this.b(var5, 0.0, 0.0, 0.0, var3, 2.0 * var1 * Math.tan(Math.PI / (double)var6) + 0.15, var3);
            this.end();
        }
    }

    void thread(int var1, int var2, double var3, double var5) {
        for (int var7 = 0; var7 < var2; var7++) {
            this.roll(0.19 * this.s(var5 - (double)var7 * 0.78));
            this.b(var1, 0.0, -2.0, 0.0, var3, 4.25, var3);
            this.move(0.0, -4.0, 0.0);
            var3 *= 0.88;
        }
    }

    void feathers(int var1, double var2, double var4, double var6, int var8, int var9) {
        this.joint((double)(3 * var1), var2, -1.0, 0.0, (double)var1 * 0.18, (double)var1 * var4);
        this.b(var8, (double)var1 * var6 * 0.35, 0.0, 0.0, var6 * 0.76, 3.0, 3.0);

        for (int var10 = 0; var10 < 4; var10++) {
            this.joint((double)var1 * var6 * (0.17 + (double)var10 * 0.17), 0.0, 0.0, 0.0, 0.0, (double)var1 * (0.4 + 0.16 * (double)var10));
            this.b(var8, 0.0, -var6 * 0.26, 0.0, var6 * 0.21, var6 * 0.59, 2.0);
            this.b(var9, 0.0, -var6 * 0.59, 0.0, var6 * 0.2, var6 * 0.12, 1.9);
            this.end();
        }

        this.end();
    }

    void cherub(double var1, double var3) {
        this.move(0.0, 2.0, 0.0);

        for (int var8 : sides) {
            this.joint((double)(var8 * 2), 9.0, 0.0, 0.23 * this.s(this.t * 0.13 + (double)var8), 0.0, 0.0);
            this.b(12154949, 0.0, -3.0, 0.0, 3.0, 7.0, 3.0);
            this.b(6766129, 0.0, -7.0, 0.0, 3.0, 2.0, 4.0);
            this.end();
            this.feathers(var8, 16.0, 0.65 + 0.47 * this.s(this.t * 0.29), 14.0, 16774103, 16762193);
            this.feathers(var8, 13.0, -0.48 + 0.31 * this.s(this.t * 0.29 - 0.7), 10.0, 15251325, 16774103);
        }

        this.b(14260051, 0.0, 12.0, 0.0, 9.0, 9.0, 6.0);
        this.b(16772041, 0.0, 10.0, 0.0, 10.0, 4.0, 7.0);
        this.joint(0.0, 17.0, 0.0, var3 * 0.017, -var1 * 0.012, 0.0);
        this.b(15910807, 0.0, 3.0, 0.0, 8.0, 8.0, 8.0);
        this.eyes(2.0, 3.0, 4.0, 1.0, 2432818);

        for (int var12 : sides) {
            this.b(12351554, (double)(4 * var12), 4.0, 0.0, 2.0, 6.0, 5.0);
            this.b(15717529, (double)(var12 * 4), 7.0, 0.0, 2.0, 3.0, 2.0);
            this.b(2432818, (double)(5 * var12), 4.0, 1.0, 0.4, 1.0, 1.0);
        }

        this.b(14653244, 0.0, 3.0, -5.0, 4.0, 3.0, 3.0);
        this.b(16762193, 0.0, 7.0, 0.0, 9.0, 1.0, 9.0);
        this.end();
    }

    void seraph(double var1, double var3) {
        double var5 = this.act(var1, 90.0);
        this.move(0.0, 16.0, 0.0);
        this.yaw(-var3 * 0.009);
        this.b(14578743, 0.0, -3.0, 0.0, 7.0, 15.0, 5.0);
        this.g(16764773, 0.0, 4.0, 0.0, 9.0, 10.0, 7.0);

        for (int var10 : sides) {
            for (int var11 = -1; var11 <= 1; var11++) {
                this.feathers(
                    var10,
                    (double)(var11 * 6),
                    0.28 + (double)var11 * 0.88 + 0.18 * this.s(0.14 * this.t + (double)var11) + var5 * (double)var11 * 0.25,
                    (double)(19 - 4 * Math.abs(var11)),
                    var11 == 0 ? 16774103 : 16041090,
                    12811593
                );
            }

            this.b(11360301, (double)(2 * var10), 4.0, 3.5, 2.0, 1.0, 1.0);
        }

        this.g(16774103, 0.0, 1.0, 4.0, 3.0, 1.0 + 4.0 * var5, 1.0);
        this.joint(0.0, 12.0, 0.0, 1.57, 0.0, this.t * 0.035);
        this.ring(7.0 + var5, 1.0, 16762193, 12);
        this.end();
    }

    void dweller(double var1, double var3, int var5, double var6, double var8) {
        int var10 = switch (Math.floorMod(var5, 4)) {
            case 0 -> 5871778;
            case 1 -> 11957606;
            case 2 -> 9667769;
            default -> 13209924;
        };

        for (int var14 : sides) {
            this.joint((double)(var14 * 2), 10.0, 0.0, (double)var14 * this.a * this.s(0.66 * this.w) * 0.7, 0.0, 0.0);
            this.b(8803651, 0.0, -5.0, 0.0, 3.8, 10.0, 4.0);
            this.end();
        }

        this.b(14928286, 0.0, 8.0, 0.0, 10.0, 10.0, 7.0);
        this.b(var10, 0.0, 4.0, 0.0, 10.1, 1.0, 7.1);
        this.joint(0.0, 12.0, 0.0, this.act(var1, 30.0) * 0.85, 0.0, 0.0);
        this.b(16774103, 0.0, 5.0, 0.0, 9.0, 11.0, 6.0);
        this.b(var10, 0.0, 1.0, 0.0, 10.0, 2.0, 7.0);
        this.b(var10, 2.0, 6.0, 3.0, 2.0, 9.0, 1.0);

        for (int var18 : sides) {
            this.joint(
                (double)(6 * var18),
                10.0,
                0.0,
                -0.48 + (double)var18 * this.a * 0.33 * this.s(this.w * 0.66) - (var18 == 1 ? this.act(var3, 12.0) : 0.0),
                0.0,
                (double)var18 * 0.1
            );
            this.b(15324598, 0.0, -4.0, 0.0, 3.4, 9.0, 5.0);
            this.b(12024662, 0.0, -9.0, 0.0, 3.0, 2.0, 3.0);
            this.end();
        }

        this.joint(0.0, 11.0, 0.0, var8 * 0.017, -var6 * 0.015, 0.0);
        this.b(13800040, 0.0, 4.0, 0.0, 8.0, 8.0, 8.0);
        this.eyes(2.0, 4.0, 4.0, 1.4, 3496781);
        this.b(11495245, 0.0, 2.0, 4.0, 2.0, 4.0, 2.0);
        this.b(5322818, 0.0, 6.85, 0.0, 8.5, 2.8, 8.5);
        this.b(16774103, 0.0, 8.35, 0.0, 9.0, 1.0, 9.0);
        this.end();
        this.end();
    }

    void warden(double var1, double var3) {
        double var5 = this.act(var3, 12.0);
        this.move(0.0, 18.0 + 3.0 * var1, 0.0);

        for (int var7 = 0; var7 < 3; var7++) {
            this.joint(0.0, 0.0, 0.0, (double)var7 * 1.047, (double)var7 * 0.3 + this.t * 0.024 * var1, this.t * 0.037 * var1 + (double)var7);
            this.ring((double)(15 + var7), 2.2, var1 > 0.32 ? 14523459 : 9667961, 16);

            for (int var8 = 0; var8 < 6; var8++) {
                this.roll(1.0472);
                this.b(16774103, (double)(15 + var7), 0.0, 1.2, 3.0, 3.0, 1.0);
                this.b(2432818, (double)(15 + var7), 0.0, 1.8, 1.0, 1.0 + 1.6 * var1, 0.45);
            }

            this.end();
        }

        this.joint(0.0, 0.0, var5 * 7.0, 0.0, 0.0, 0.0);
        this.scale(1.0 + 0.3 * var5);
        this.b(5453648, 0.0, 0.0, 0.0, 14.0, 12.0, 12.0);
        this.b(16774103, 0.0, 0.0, 6.0, 12.0, 2.0 + 6.0 * var1, 1.0);
        this.g(var1 > 0.3 ? 16762193 : 2432818, 0.0, 0.0, 7.0, 5.0, 2.0 + 5.0 * var1, 1.0);
        this.b(2432818, 0.0, 0.0, 8.0, 2.0, 2.0 + 4.0 * var1, 1.0);
        this.end();
    }

    void redCell() {
        this.move(0.0, 4.0, 0.0);
        this.pitch(0.32 * this.s(this.t * 0.08));
        this.roll(0.22 * this.s(this.t * 0.12));
        this.b(9842759, 0.0, 0.0, 0.0, 11.0, 2.0, 11.0);

        for (int var4 : sides) {
            this.b(15555157, (double)(var4 * 5), 0.0, 0.0, 3.0, 4.0 + 0.5 * this.s(this.t * 0.14 + (double)var4), 8.0);
            this.b(13254726, 0.0, 0.0, (double)(var4 * 5), 8.0, 4.0, 3.0);
        }
    }

    void macrophage(boolean var1) {
        if (var1) {
            this.scale(1.2);
        }

        this.move(0.0, 9.0, 0.0);
        this.b(var1 ? 8411527 : 5664930, 0.0, 0.0, 0.0, 10.0, 10.0, 10.0);
        this.film(9361623, 0.0, 0.0, 0.0, 15.0, 14.0, 15.0);

        for (int var2 = 0; var2 < 7; var2++) {
            this.joint(0.0, -3.0, 0.0, 0.27 * this.s(0.16 * this.t + (double)var2), (double)var2 * 0.8976, 0.0);
            double var3 = 5.0 + 2.0 * this.s(0.18 * this.t + (double)var2 + this.w * this.a);
            this.film(9029820, 0.0, 0.0, 7.0 + var3 * 0.5, 4.0, 5.0, var3 + 1.0);
            this.film(11394514, 0.0, -2.0, 7.0 + var3, 5.0, 5.0, 4.0);
            this.end();
        }
    }

    void tCell() {
        this.move(0.0, 6.0, 0.0);
        this.roll(0.14 * this.s(this.w) * this.a);
        this.b(6265267, 0.0, 0.0, 0.0, 10.0, 10.0, 10.0);
        this.b(9819081, 0.0, 1.0, 0.0, 11.0, 7.0, 11.0);
        this.g(11993057, 0.0, 1.0, 6.0, 6.0, 2.0, 1.0);

        for (int var4 : sides) {
            this.joint((double)(var4 * 3), 5.0, 0.0, 0.0, 0.0, (double)(-var4) * (0.42 + 0.18 * this.s(0.17 * this.t)));
            this.b(5341846, 0.0, 2.0, 0.0, 1.4, 4.0, 1.5);
            this.b(14675877, 0.0, 4.0, 0.0, 3.0, 1.0, 2.0);
            this.end();
        }
    }

    void polymerase(boolean var1) {
        this.move(0.0, 8.0, 0.0);
        double var2 = this.t * (var1 ? 0.52 : 0.12);
        this.b(5457512, 0.0, 0.0, -3.0, 12.0, 10.0, 6.0);

        for (int var7 : sides) {
            this.joint((double)(var7 * 5), 1.0, -1.0, 0.0, (double)var7 * (0.28 * this.s(var2) - 0.15), 0.0);
            this.b(var7 == 1 ? 14719603 : 8762798, 0.0, 0.0, 4.0, 4.0, 11.0, 9.0);
            this.b(16774103, (double)(-var7), 4.0, 8.0, 4.0, 2.0, 3.0);
            this.end();
        }

        for (int var8 = 0; var8 < 5; var8++) {
            this.g(var8 % 2 == 0 ? 10417663 : 16762193, 0.0, -1.0, (double)(1 + var8 * 2), 3.0, 1.4 + 0.6 * this.s(var2 - (double)var8), 1.0);
        }
    }

    void mirror() {
        this.move(0.0, 6.0, 0.0);
        this.roll(this.t * 0.063);
        this.b(10001347, 0.0, 0.0, 0.0, 6.0, 6.0, 11.0);

        for (int var4 : sides) {
            this.b(14282993, (double)(var4 * 3), 0.0, 0.0, 1.0, 5.0, 9.0);
            this.joint((double)(var4 * 2), 0.0, -5.0, -1.57, 0.0, (double)var4 * 0.16);
            this.thread(6448275, 4, 0.95, 0.25 * this.t + (double)var4);
            this.end();
            this.g(10417663, (double)var4 * 1.5, 0.0, 5.5, 1.0, 4.0, 1.0);
        }
    }

    void brine(double var1, double var3) {
        double var5 = var1 < 0.2 ? this.s(var1 * 7.854) : 1.0 - (var1 - 0.2) / 0.8;
        double var7 = 13.0 - 4.0 * var5;
        this.move(0.0, 11.0, 0.0);
        this.pitch(var3);
        this.film(15245002, 0.0, 3.0, 0.0, var7, 5.0 + 2.0 * var5, var7);
        this.film(16763356, 0.0, 6.0 + var5, 0.0, var7 - 4.0, 2.0, var7 - 4.0);
        this.g(16759688, 0.0, 1.0, 0.0, 5.0, 3.0, 5.0);

        for (int var9 = 0; var9 < 6; var9++) {
            this.joint(0.0, 1.0, 0.0, 0.0, (double)var9 * 1.0472, 0.0);
            this.move(var7 * 0.36, 0.0, 0.0);
            this.roll(0.24 - 0.48 * var5);
            this.thread(14261183, 3, 1.55, 0.16 * this.t + (double)var9);
            this.end();
        }
    }

    void siphon() {
        this.move(0.0, 9.0, 10.0);
        this.film(16756615, 0.0, 0.0, 0.0, 5.0, 5.0, 7.0);
        this.g(16762193, 0.0, 1.0, 3.0, 2.0, 2.0, 2.0);

        for (int var1 = 0; var1 < 8; var1++) {
            this.yaw(0.15 * this.s(0.17 * this.t - 0.65 * (double)var1));
            this.move(0.0, 0.0, -4.0);
            this.film(7649982, 0.0, 0.0, 0.0, 3.0, 3.0, 4.25);
            this.joint(0.0, -1.0, 0.0, 0.25 * this.s(this.t * 0.14 - (double)var1), 0.0, 0.0);
            this.thread(8902619, 2 + var1 % 3, 1.2, 0.13 * this.t - (double)var1);
            this.g(9175007, 0.0, 0.0, 0.0, 1.5, 1.5, 1.5);
            this.end();
        }
    }

    void hydraHead(double var1) {
        this.b(9519956, 0.0, 1.0, 0.0, 15.0, 13.0, 16.0);
        this.b(11555931, 0.0, 2.0, 9.0, 13.0, 7.0, 6.0);

        for (int var6 : sides) {
            this.g(16767865, (double)(5 * var6), 4.0, 8.0, 3.0, 2.0, 2.0);
            this.b(15183747, (double)(6 * var6), 9.0, -3.0, 3.0, 6.0, 4.0);
            this.b(16774103, (double)(4 * var6), -2.0, 11.0, 2.0, 4.0, 2.0);
        }

        this.joint(0.0, -4.0, 3.0, 0.16 + 0.65 * this.s(Math.PI * var1) + 0.09 * this.s(0.15 * this.t), 0.0, 0.0);
        this.b(6827846, 0.0, -1.0, 4.0, 12.0, 4.0, 12.0);
        this.b(16482690, 0.0, 1.0, 5.0, 8.0, 1.0, 8.0);
        this.end();
    }

    void virtualPair() {
        this.move(0.0, 6.0, 0.0);
        this.yaw(this.t * 0.16);

        for (int var4 : sides) {
            this.joint(
                (double)var4 * (4.0 + 1.4 * this.s(this.t * 0.11)),
                (double)var4 * 1.5 * this.s(this.t * 0.19),
                0.0,
                0.0,
                (double)var4 * 1.57,
                0.22 * this.s(this.t * 0.18)
            );
            this.b(var4 > 0 ? 16762193 : 10417663, 0.0, 0.0, 0.0, 4.0, 4.0, 4.0);
            this.b(2432818, 0.0, 0.0, -2.0, 2.0, 0.7, 0.4);
            if (var4 > 0) {
                this.b(2432818, 0.0, 0.0, -2.0, 0.7, 2.0, 0.5);
            }

            this.end();
        }
    }

    void hypercube() {
        this.move(0.0, 8.0, 0.0);
        this.roll(0.22 * this.s(0.13 * this.t));
        this.yaw(this.t * 0.043);

        for (int var4 : sides) {
            for (int var8 : sides) {
                this.b(6587304, (double)(var4 * 5), (double)(var8 * 5), 0.0, 1.6, 1.6, 11.0);
                this.b(9686743, 0.0, (double)(var4 * 5), (double)(var8 * 5), 11.0, 1.5, 1.5);
                this.b(7507634, (double)(var4 * 5), 0.0, (double)(var8 * 5), 1.5, 11.0, 1.5);
            }
        }

        this.pitch(0.07 * this.t);
        this.yaw(-this.t * 0.14);
        this.g(10417663, 0.0, 0.0, 0.0, 5.0, 5.0, 5.0);
        this.b(2432818, 0.0, 0.0, 2.6, 3.0, 1.0, 1.0);
    }

    void annihilator() {
        this.move(0.0, 12.0, 0.0);
        this.g(16746206, 0.0, 0.0, 0.0, 7.0, 7.0, 7.0);
        this.film(12801672, 0.0, 0.0, 0.0, 10.0, 10.0, 10.0);

        for (int var4 : sides) {
            this.joint(
                (double)(var4 * 6),
                1.0,
                0.0,
                0.1 * this.s(this.t * 0.14),
                (double)var4 * 0.34 * this.s(0.12 * this.t),
                (double)var4 * (0.36 + 0.3 * this.s(this.t * 0.12))
            );
            this.b(4467795, 0.0, 0.0, 0.0, 5.0, 15.0, 11.0);
            this.b(10831208, 0.0, 6.0, 0.0, 6.0, 5.0, 12.0);
            this.b(6305637, (double)(-var4), -8.0, 3.0, 4.0, 6.0, 4.0);
            this.g(var4 == 1 ? 10417663 : 16762193, 0.0, 2.0, 6.0, 3.0, 1.0, 1.0);
            this.end();
        }
    }

    void anti() {
        this.move(0.0, 6.0, 0.0);
        this.film(10912716, 0.0, 0.0, 0.0, 6.0, 6.0, 6.0);
        this.g(16762622, 0.0, 0.0, 0.0, 4.0, 4.0, 4.0);

        for (int var4 : sides) {
            this.joint(0.0, 0.0, 0.0, 0.7 * (double)var4, this.t * 0.18 * (double)var4, 0.0);
            this.g(9695231, 5.0, 0.0, 0.0, 2.0, 2.0, 2.0);

            for (int var5 = 1; var5 < 4; var5++) {
                this.yaw(-0.32 * (double)var4);
                this.film(13283327, 5.0, 0.0, 0.0, 1.0, 1.0, 2.0);
            }

            this.end();
        }
    }

    void horror() {
        this.move(0.0, 22.0, 0.0);
        this.b(3418434, 0.0, 0.0, 0.0, 10.0, 16.0, 8.0);
        this.b(7426931, 0.0, 5.0, 0.0, 13.0, 9.0, 10.0);
        this.g(16760994, 0.0, 5.0, 5.0, 8.0, 2.0, 1.0);

        for (int var4 : sides) {
            this.joint((double)(var4 * 5), 2.0, 0.0, 0.0, 0.0, (double)var4 * (0.35 + 0.25 * this.s(0.13 * this.t)));
            this.b(6635873, (double)(2 * var4), -6.0, 0.0, 4.0, 15.0, 5.0);
            this.thread(9589369, 5, 3.0, 0.19 * this.t + (double)var4);
            this.end();
            this.joint((double)(var4 * 2), -7.0, 0.0, 0.0, 0.0, (double)var4 * 0.14);
            this.thread(4795990, 4, 4.0, 0.12 * this.t + (double)var4);
            this.end();
            this.b(10251654, (double)(var4 * 5), 11.0, 0.0, 2.0, 6.0, 3.0);
        }
    }

    void nebuloid(int var1) {
        this.move(0.0, 8.0, 0.0);
        this.film(10848969, 0.0, 0.0, 0.0, 10.0, 9.0, 10.0);
        this.g(16764346, 0.0, 0.0, 0.0, 5.0, 5.0, 5.0);

        for (int var2 = 0; var2 < 5; var2++) {
            this.joint(0.0, 0.0, 0.0, 0.0, (double)var1 + this.t * 0.033 + (double)var2 * 1.257, 0.0);
            this.film(var2 % 2 == 0 ? 11174332 : 8101329, 5.0, 2.0 * this.s(this.t * 0.12 + (double)var2), 0.0, 5.0, 5.0, 6.0);
            this.g(16774103, 7.0, 3.0 * this.s(0.14 * this.t + (double)var2), 0.0, 1.0, 1.0, 1.0);
            this.end();
        }
    }

    void karman(double var1) {
        this.move(0.0, 7.0, 0.0);
        this.b(9418959, 0.0, 0.0, 4.0, 11.0, 8.0, 7.0);
        this.g(10417663, 0.0, 1.0, 8.0, 6.0, 1.0, 1.0);

        for (int var6 : sides) {
            this.joint((double)(var6 * 4), 0.0, 1.0, 0.0, 0.0, 0.0);

            for (int var7 = 0; var7 < 6; var7++) {
                double var8 = var1 - (double)var7 * 0.7 + (double)var6 * 0.8;
                this.film(
                    var7 % 2 == 0 ? 13102834 : 6657458,
                    (double)(var6 * 2) * this.s(var8),
                    1.4 * this.c(var8),
                    (double)(-var7 * 3),
                    4.5 - (double)var7 * 0.5,
                    4.0 - (double)var7 * 0.36,
                    3.3
                );
            }

            this.end();
        }
    }

    void storm(int var1) {
        this.move(0.0, 8.0, 0.0);
        int var2 = var1 > 0 ? 16774103 : 6513535;
        this.b(var2, 0.0, 3.0, 0.0, 15.0, 9.0, 12.0);
        this.b(4343904, 0.0, -1.0, 1.0, 11.0, 6.0, 11.0);

        for (int var6 : sides) {
            this.joint((double)(var6 * 7), 1.0, 0.0, 0.0, 0.0, 0.12 * this.s(this.t * 0.1 + (double)var6));
            this.b(var2, (double)(var6 * 2), 0.0, 0.0, 7.0, 8.0, 9.0);
            this.g(var1 > 0 ? 16774103 : 10417663, (double)(3 * var6), -4.0, 0.0, 2.0, var1 > 0 ? 12.0 : 3.0, 2.0);
            this.end();
            this.g(10417663, (double)(var6 * 3), 1.0, 6.6, 3.0, 1.0, 1.0);
        }

        for (int var7 = 0; var7 < 3; var7++) {
            this.joint(0.0, (double)(-4 - 2 * var7), 0.0, 0.0, this.t * 0.16 + (double)var7, 0.0);
            this.film(10729433, 0.0, 0.0, 0.0, (double)(12 - var7 * 3), 2.0, (double)(8 - var7 * 2));
            this.end();
        }
    }

    void pulsar(double var1) {
        this.move(0.0, 7.0, 0.0);
        double var3 = Math.pow(1.0 - var1, 4.0);
        this.yaw(this.t * 0.11);
        this.roll(0.4);
        double var5 = 6.0 + 3.0 * var3;
        this.g(16772532, 0.0, 0.0, 0.0, var5, var5, var5);

        for (int var10 : sides) {
            this.b(11105607, 0.0, (double)(4 * var10), 0.0, 7.0, 2.0, 7.0);
            this.g(10417663, 0.0, (double)(6 * var10), 0.0, 2.0, 4.0 + 6.0 * var3, 2.0);
        }

        this.joint(0.0, 0.0, 0.0, 1.57, 0.0, 0.0);
        this.ring(7.0 + var3 * 3.0, 1.0, 8825546, 10);
        this.end();
    }

    void imp(double var1) {
        this.move(0.0, 6.0, 0.0);
        this.scale(0.48 + 0.52 * var1);
        this.b(3352633, 0.0, 0.0, 0.0, 9.0, 8.0, 8.0);

        for (int var6 : sides) {
            this.b(7815243, (double)(var6 * 3), 5.0, 0.0, 2.0, 4.0, 2.0);
            this.g(var1 > 0.6 ? 16746310 : 16774103, (double)(var6 * 2), 1.0, 4.0, 2.0, 1.0, 1.0);
            this.joint((double)(var6 * 4), 1.0, 0.0, 0.0, 0.0, (double)var6 * (0.4 + 0.68 * this.s(this.t * 0.42)));
            this.b(8666951, (double)(var6 * 3), 0.0, 0.0, 6.0, 1.0, 2.0);
            this.b(11362375, (double)(var6 * 3), -2.0, 0.0, 4.0, 3.0, 1.0);
            this.end();
            this.b(6829634, (double)(var6 * 2), -5.0, 0.0, 2.0, 3.0, 3.0);
        }
    }

    void brain() {
        this.move(0.0, 8.0, 0.0);
        this.roll(0.12 * this.s(this.t * 0.1));
        this.b(11096419, 0.0, -1.0, 0.0, 10.0, 6.0, 11.0);

        for (int var4 : sides) {
            for (int var5 = 0; var5 < 3; var5++) {
                this.b(
                    var5 == 1 ? 15242646 : 13595775,
                    (double)(var4 * 3),
                    1.0 + 0.38 * this.s(this.t * 0.22 - (double)var5),
                    (double)(4 * var5 - 4),
                    5.0,
                    (double)(8 - var5 % 2),
                    3.95
                );
            }

            this.joint((double)(var4 * 2), -3.0, -3.0, 0.0, 0.0, 0.0);
            this.thread(14981518, 2, 1.7, 0.14 * this.t + (double)var4);
            this.end();
        }

        this.g(16765060, 0.0, 0.0, 6.0, 1.0, 4.0, 1.0);
    }

    void serpent(double var1) {
        this.move(0.0, 10.0, 0.0);
        double var3 = Math.clamp((12.0 - var1) / 10.4, 0.0, 1.0);
        this.b(2307669, 0.0, 0.0, 0.0, 11.0, 10.0, 11.0);
        this.b(4215667, 0.0, -2.0, 6.0, 9.0, 4.0, 5.0);
        this.joint(0.0, -3.0, 6.0, 0.17 + 0.19 * this.s(0.18 * this.t), 0.0, 0.0);
        this.b(2505047, 0.0, -1.0, 2.0, 8.0, 2.0, 6.0);
        this.end();

        for (int var8 : sides) {
            this.joint((double)(5 * var8), 1.0, 0.0, 0.15 * this.s(0.15 * this.t), 0.0, (double)var8 * 0.18);
            this.b(10966857, (double)(var8 * 2), 0.0, -1.0, 4.0, 9.0, 2.0);
            this.b(15571274, (double)(var8 * 4), 0.0, -1.0, 1.0, 7.0, 2.2);
            this.end();
        }

        this.g(var3 > 0.55 ? 16774103 : 16762193, 0.0, 4.0, 5.6, 2.0, 2.0, 1.0);

        for (int var14 : sides) {
            this.b(15447406, (double)(var14 * 3), -4.0, 8.0, 1.0, 3.0, 1.0);
            this.g(var3 > 0.6 ? 16774103 : 16762193, (double)(var14 * 3), 1.0, 5.6, 2.0, 2.0, 1.0);
        }

        this.move(0.0, 0.0, -5.0);

        for (int var10 = 0; var10 < 10; var10++) {
            double var12 = 8.0 - (double)var10 * 0.59;
            this.yaw(0.26 * this.s(this.t * (0.14 + 0.15 * var3) - (double)var10 * 0.69));
            this.b(var10 % 2 == 0 ? 2570582 : 3491447, 0.0, 0.0, -1.6, var12, var12, 3.65);
            this.g(var3 > 0.6 ? 16774103 : 16762193, 0.0, var12 * 0.5, -1.6, 1.0, 1.0, 2.0);
            this.move(0.0, 0.0, -3.2);
        }
    }

    void walker(int var1) {
        this.move(0.0, 7.0, 0.0);
        double var2 = Math.abs(this.s(0.14 * this.t + (double)var1));

        for (int var7 : sides) {
            this.joint((double)(var7 * 2), 0.0, 0.0, (double)var7 * 0.53 * this.s(this.t * 0.14 + (double)var1), 0.0, 0.0);
            this.film(12035813, 0.0, -3.0, 0.0, 2.0, 6.0, 2.0);
            this.g(16774103, 0.0, -6.0, 1.0, 3.0, 2.0, 4.0);
            this.end();
        }

        this.film(9741532, 0.0, 2.0, 0.0, 8.0, 6.0 + var2, 6.0);
        this.g(16774103, 0.0, 3.0, 3.0, 5.0, 1.0, 1.0);

        for (int var8 = 0; var8 < 5; var8++) {
            this.g(15063802, 2.0 * this.s((double)var1 + (double)var8 * 2.4), 1.0 + this.s((double)(var8 * 3)), (double)(-4 - var8 * 2), 0.7, 0.7, 0.7);
        }
    }

    void plume() {
        for (int var1 = 0; var1 < 6; var1++) {
            double var2 = this.s(this.t * 0.17 - (double)var1 * 0.64) * (double)var1 * 0.52;
            double var4 = 4.0 + (double)var1 * 1.6;
            this.b(var1 < 3 ? 14708274 : 8208701, var2, (double)(2 + var1 * 3), 0.0, var4, 3.4, var4);
            this.g(var1 < 3 ? 16762193 : 16743224, var2, (double)(2 + var1 * 3), var4 * 0.5, 2.0, 3.0, 1.0);
        }

        for (int var9 : sides) {
            double var5 = (this.t * 0.34 + (double)(7 * var9) + 14.0) % 14.0;
            this.film(16750673, (double)(var9 * 5), 8.0 + var5, 1.0, 2.0, 3.0, 2.0);
        }
    }

    void dynamo() {
        this.move(0.0, 13.0, 0.0);
        this.b(4730691, 0.0, 0.0, 0.0, 8.0, 13.0, 7.0);
        this.g(16749647, 0.0, 2.0, 4.0, 5.0, 1.0, 1.0);

        for (int var4 : sides) {
            this.joint(0.0, 0.0, 0.0, (double)var4 * 0.76, this.t * 0.067, 0.0);
            this.ring(10.0, 1.7, var4 > 0 ? 12346960 : 6132650, 12);
            this.end();
            this.joint((double)(var4 * 2), -5.0, 0.0, 0.0, 0.0, 0.0);
            this.thread(6372176, 2, 3.0, 0.22 * this.t + (double)var4);
            this.end();
        }
    }

    void skater(boolean var1) {
        double var2 = var1 ? this.t * 0.27 : this.w * 1.35;
        this.b(6636081, 0.0, 5.0, 0.0, 5.0, 4.0, 12.0);
        this.b(13205572, 0.0, 6.0, 5.0, 5.0, 4.0, 5.0);
        this.eyes(1.5, 6.0, 7.5, 1.0, 2432818);

        for (int var7 : sides) {
            for (int var8 = -1; var8 <= 1; var8++) {
                this.joint(
                    (double)(var7 * 2),
                    5.0,
                    (double)(4 * var8),
                    0.0,
                    (double)var7
                        * (
                            0.42 * (double)var8
                                + (var1 ? (var8 == 0 ? 0.76 : 0.17) * this.s(var2) : (double)var7 * 0.5 * this.a * this.s(var2 + (double)var8 * 3.14))
                        ),
                    (double)var7 * (-0.35 + (var1 ? 0.15 * Math.max(0.0, this.c(var2)) : 0.17 * this.a * this.s(var2 + (double)var8 * 3.14)))
                );
                this.b(11170888, (double)(var7 * 5), 0.0, 0.0, 10.0, 1.0, 1.0);
                this.b(5389879, (double)(var7 * 10), -0.8, 0.0, 1.0, 2.0, var1 ? 6.0 : 3.0);
                this.end();
            }
        }
    }

    void ouro(boolean var1, double var2, double var4) {
        this.move(0.0, 14.0, 0.0);
        this.scale(Math.max(0.01, var2));
        this.yaw(this.t * 0.037);

        for (int var6 = 0; (double)var6 < 18.0 * var2; var6++) {
            double var7 = (double)var6 * ((var1 ? 5.3 : 6.28) / 18.0) + var4 * (double)var6 * 0.05;
            this.joint(0.0, 0.0, 0.0, 0.0, var7, 0.0);
            this.move(21.0 + var4 * 30.0, 2.0 * this.s(0.13 * this.t - (double)var6 * 0.38) - var4 * 14.0, 0.0);
            this.roll(var4 * (double)var6);
            this.scale(Math.max(0.02, 1.0 - var4 * var4));
            double var9 = 10.0 - (double)var6 * 0.27;
            this.b(var6 % 2 == 0 ? 3495001 : 4352361, 0.0, 0.0, 0.0, var9, var9, 8.0);
            this.b(13870427, 0.0, var9 * 0.5, 0.0, 3.0, 2.0, 5.0);
            if (var6 == 0) {
                this.b(5539202, 0.0, 1.0, 5.0, 13.0, 11.0, 10.0);
                this.b(14923627, 0.0, 7.0, 5.0, 8.0, 2.0, 4.0);

                for (int var14 : sides) {
                    this.g(var1 ? 16740690 : 16762193, (double)(5 * var14), 2.0, 10.0, 2.0, 2.0, 1.0);
                    this.b(16774103, (double)(var14 * 4), -4.0, 9.0, 2.0, 5.0, 2.0);
                }

                this.joint(0.0, -4.0, 4.0, var1 ? 0.7 : 0.08, 0.0, 0.0);
                this.b(3428439, 0.0, -1.0, 3.0, 10.0, 3.0, 9.0);
                this.end();
            }

            this.end();
        }
    }

    void shade(boolean var1, double var2) {
        this.yaw(Math.PI * (1.0 - var2));
        if (!var1) {
            this.opacity = 0.42F;
        }

        int var4 = var1 ? 15657690 : 3421259;

        for (int var8 : sides) {
            this.joint((double)(var8 * 2), 13.0, 0.0, (double)var8 * this.s(this.w * 0.6) * this.a, 0.0, 0.0);
            this.b(4210778, 0.0, -6.0, 0.0, 3.0, 13.0, 3.0);
            this.end();
            this.joint(
                (double)(var8 * 6), 23.0, 0.0, (double)(-var8) * this.s(this.w * 0.6) * this.a, 0.0, (double)var8 * (0.15 + 0.15 * this.s(this.t * 0.14))
            );
            this.b(var4, 0.0, -6.0, 0.0, 2.0, 13.0, 3.0);
            this.end();
        }

        this.b(var4, 0.0, 18.0, 0.0, 9.0, 12.0, 3.0);
        this.b(4605017, 0.0, 18.0, -2.0, 9.0, 12.0, 1.0);
        this.b(var4, 0.0, 27.0, 0.0, 7.0, 7.0, 5.0);
        this.g(var1 ? 2432818 : 16774103, 0.0, 27.0, 2.5, 5.0, 1.0, 1.0);
        this.g(16774103, 0.0, 27.0, -2.5, 5.0, 1.0, 1.0);
    }

    void tess(double var1) {
        this.scale(var1);
        this.move(0.0, 8.0, 0.0);
        this.roll(this.a * 0.32 * this.s(this.w * 0.65));

        for (int var3 = -1; var3 <= 1; var3++) {
            this.joint(0.0, (double)(var3 * 4), 0.0, 0.08 * this.s(this.t * 0.12 + (double)var3), 0.35 * this.s(this.t * 0.11 + (double)var3), 0.0);

            for (int var4 = -1; var4 <= 1; var4++) {
                this.b((var4 + var3) % 2 == 0 ? 3313297 : 8898454, (double)(var4 * 4), 0.0, 0.0, 3.9, 3.9, 9.0);
            }

            if (var3 == 0) {
                this.g(16774103, 0.0, 0.0, 5.0, 7.0, 1.2, 1.0);
            }

            this.end();
        }
    }

    void fourier() {
        this.move(0.0, 7.0, 0.0);
        this.yaw(this.t * 0.038);

        for (int var1 = -6; var1 <= 6; var1++) {
            double var2 = 2.0 * this.s(0.21 * this.t + (double)var1 * 0.6) + this.s(0.31 * this.t + (double)var1 * 1.2);
            this.film(6518709, (double)var1 * 1.4, var2, 0.0, 1.4, 3.0 + 2.0 * this.c((double)var1 * 0.57), 2.0);
            this.g(10417663, (double)var1 * 1.4, var2, 1.0, 1.2, 1.0, 1.0);
        }
    }

    void colony(double var1, int var3) {
        this.move(0.0, 7.0, 0.0);
        this.b(6967918, 0.0, 0.0, 0.0, 10.0, 9.0, 10.0);

        for (int var4 = 0; var4 < 7; var4++) {
            double var5 = Math.exp(-Math.abs(var1 - (double)var4 * 1.6) * 0.27);
            this.joint(0.0, 0.0, 0.0, 0.0, (double)var3 + (double)var4 * 0.8976, 0.2 * this.s(this.t * 0.11 + (double)var4));
            this.b(9462390, 5.0, 0.0, 0.0, 6.0, 2.0, 2.0);
            this.film(15049148, 8.0, 1.0, 0.0, 5.0, 5.0, 5.0);
            this.g(var5 > 0.3 ? 16774103 : 11633060, 8.0, 1.0, 0.0, 2.0 + 3.0 * var5, 2.0 + 3.0 * var5, 2.0 + 3.0 * var5);
            this.end();
        }
    }

    void graviton() {
        this.move(0.0, 6.0, 0.0);
        this.g(10417663, 0.0, 0.0, 0.0, 5.0, 5.0, 5.0);

        for (int var4 : sides) {
            this.joint(0.0, 0.0, 0.0, 0.83 * (double)var4, 0.06 * this.t * (double)var4, 0.0);
            this.ring(6.0, 1.3, var4 == 1 ? 8357068 : 5331347, 10);
            this.roll(this.t * 0.17);
            this.g(16774103, 6.0, 0.0, 0.0, 2.0, 2.0, 2.0);
            this.end();
        }
    }

    void strider() {
        for (int var4 : sides) {
            for (int var8 : sides) {
                this.joint(
                    (double)(var4 * 5), 32.0, (double)(var8 * 4), (double)(var4 * var8) * 0.36 * this.s(0.64 * this.w) * this.a, 0.0, (double)var4 * 0.12
                );
                this.b(7883602, (double)(var4 * 3), 2.0, 0.0, 9.0, 5.0, 5.0);
                this.b(14265479, (double)(var4 * 7), 3.0, 0.0, 5.0, 6.0, 6.0);
                this.b(4602183, (double)(var4 * 7), -13.0, 0.0, 3.0, 32.0, 3.0);
                this.b(11759966, (double)(var4 * 7), -30.0, 0.0, 5.0, 4.0, 6.0);
                this.end();
            }
        }

        this.b(7684695, 0.0, 34.0, 0.0, 14.0, 10.0, 14.0);
        this.b(13075826, 0.0, 39.0, 0.0, 12.0, 5.0, 12.0);
        this.joint(0.0, 37.0, 6.0, 0.12 * this.s(this.t * 0.14), 0.32 * this.s(this.t * 0.09), 0.0);
        this.b(4665159, 0.0, 1.0, 3.0, 9.0, 7.0, 6.0);
        this.g(16759423, 0.0, 1.0, 6.0, 7.0, 2.0, 1.0);
        this.end();
    }

    void moduli() {
        for (int var1 = 0; var1 < 4; var1++) {
            this.joint(0.0, 5.0, (double)(6 - var1 * 4), 0.0, 0.15 * this.s(this.w * 0.6 - (double)var1) * this.a, 0.0);
            this.b(4737388, 0.0, 0.0, 0.0, 10.0, 6.0, 4.5);
            this.b(var1 % 2 == 0 ? 6589352 : 8431543, 0.0, 3.0, 0.0, 12.0, 3.0, 4.0);

            for (int var5 : sides) {
                this.joint((double)(4 * var5), 0.0, 0.0, (double)var5 * 0.6 * this.a * this.s(this.w + (double)var1 * 3.14), 0.0, (double)var5 * 0.38);
                this.b(3420232, (double)(2 * var5), -2.0, 0.0, 2.0, 7.0, 2.0);
                this.end();
                if (var1 == 0) {
                    this.g(10417663, (double)(3 * var5), 0.0, 2.5, 2.0, 1.0, 1.0);
                }
            }

            this.end();
        }
    }

    void swarm(int var1) {
        this.yaw(this.t * 0.07);
        int var2 = 5 + var1 * 4;

        for (int var3 = 0; var3 < var2; var3++) {
            double var4 = this.t * (0.09 + 0.013 * (double)(var3 % 3)) + (double)var3 * 2.4;
            double var6 = (double)(3 + var1 * 2) * (1.0 + 0.3 * this.s(var4 * 2.0));
            this.joint(var6 * this.c(var4), var6 * 0.58 * this.s(var4 * 1.7 + (double)var3), var6 * this.s(var4), 0.0, -var4, 0.38 * this.s(var4 * 3.0));
            this.b(5662583, 0.0, 0.0, 0.0, 2.0, 1.4, 2.0);
            this.g(8519643, 1.0, 0.0, 0.0, 0.6, 0.6, 1.0);

            for (int var11 : sides) {
                this.b(10663100, 0.0, 0.4 * this.s(this.t * 0.86 + (double)var3), (double)var11 * 1.4, 1.0, 0.4, 1.0);
            }

            this.end();
        }
    }

    void wyrm(int var1) {
        this.b(var1 % 2 == 0 ? 3490926 : 5268871, 0.0, 0.0, 0.0, 13.0, 12.0, 14.0);

        for (int var5 : sides) {
            this.b(14922090, (double)(5 * var5), 6.0, -3.0, 3.0, 4.0, 4.0);
            if (var1 == 0) {
                this.joint((double)(var5 * 5), 5.0, -4.0, -0.64, 0.0, (double)(-var5) * 0.45);
                this.b(11766608, 0.0, 4.0, 0.0, 2.0, 9.0, 2.0);
                this.b(16307587, (double)var5 * 1.2, 7.0, 0.0, 3.0, 1.5, 1.5);
                this.end();
                this.g(16762193, (double)(var5 * 4), 2.0, 7.0, 3.0, 2.0, 1.0);
            }
        }

        if (var1 == 0) {
            this.b(6716312, 0.0, -1.0, 9.0, 10.0, 5.0, 6.0);
            this.joint(0.0, -3.0, 5.0, 0.2 + 0.18 * this.s(0.2 * this.t), 0.0, 0.0);
            this.b(4536397, 0.0, -2.0, 4.0, 10.0, 3.0, 8.0);
            this.end();
        }
    }

    void sentinel(double var1) {
        this.move(0.0, 12.0, 0.0);
        this.yaw(0.04 * this.t);
        this.b(4012367, 0.0, 0.0, 0.0, 12.0, 13.0, 12.0);
        this.g(var1 > 0.0 ? 16746855 : 10417663, 0.0, 1.0, 6.0, 9.0, 2.0 + 5.0 * var1, 1.0);

        for (int var3 = 0; var3 < 4; var3++) {
            this.yaw(Math.PI / 2);
            this.joint(9.0 + 3.0 * var1, 0.0, 0.0, 0.0, 0.0, 0.16 * this.s(0.16 * this.t + (double)var3) + 0.4 * var1);
            this.b(12164461, 0.0, 0.0, 0.0, 4.0, 18.0, 9.0);
            this.g(var1 > 0.0 ? 16750437 : 10417663, 2.0, 1.0, 0.0, 1.0, 1.5 + 3.0 * var1, 6.0);
            this.b(15981471, 0.0, 8.0, 0.0, 5.0, 4.0, 10.0);
            this.b(8414289, 0.0, -9.0, 0.0, 3.0, 4.0, 6.0);
            this.end();
        }
    }

    void alpha(boolean var1, int var2) {
        double var3 = var2 == 0 ? 0.035 : 0.09;
        this.joint(0.0, 0.0, 0.0, 0.26 * this.s(0.09 * this.t), var3 * this.t, 0.0);
        this.b(5325664, 0.0, 0.0, 0.0, 24.0, 24.0, 24.0);

        for (int var5 = 0; var5 < 4; var5++) {
            this.yaw(Math.PI / 2);
            this.b(15185251, 0.0, 0.0, 12.0, 18.0, 12.0, 2.0);
            this.b(2432818, 0.0, 0.0, 13.0, 14.0, 8.0, 2.0);
            this.g(var1 ? 10417663 : 16762193, 0.0, 0.0, 14.0, 5.0, 6.0 + 2.0 * this.s(this.t * 0.3), 2.0);
            this.joint(13.0, 0.0, 0.0, 0.0, 0.0, -0.36 + 0.22 * this.s(0.12 * this.t + (double)var5));
            this.b(16774103, 0.0, 13.0, 0.0, 6.0, 16.0, 7.0);
            this.b(16762193, 0.0, 23.0, 0.0, 4.0, 5.0, 4.0);
            this.end();
        }

        this.end();
        this.joint(0.0, -14.0, 0.0, 1.57, 0.0, -var3 * this.t);
        this.ring(19.0, 2.0, 16242581, 12);
        this.end();
    }

    void warp(boolean var1) {
        this.move(0.0, 14.0, 0.0);
        this.yaw(0.05 * this.t);

        for (int var5 : sides) {
            if (!var1) {
                this.joint(0.0, 0.0, 0.0, 0.48 * (double)var5, 0.0, 0.0);
                this.ring(12.0, 1.6, 6574711, 14);
                this.roll(0.12 * this.t * (double)var5);
                this.g(16757094, 12.0, 0.0, 0.0, 3.0, 3.0, 3.0);
                this.end();
            } else {
                this.joint(0.0, 0.0, 0.0, 0.6 * (double)var5, 0.0, (double)var5 * 0.06 * this.t);

                for (int var6 = 0; var6 < 4; var6++) {
                    this.roll(1.5708);
                    this.b(10056893, 11.0, 0.0, 0.0, 2.0, 23.0, 2.0);
                    this.g(16045823, 11.0, 11.0, 0.0, 3.0, 3.0, 3.0);
                }

                this.end();
            }
        }
    }

    void echoHead() {
        this.b(7753785, 0.0, 0.0, 0.0, 10.0, 10.0, 8.0);
        this.b(13145168, 0.0, 0.0, 4.0, 10.0, 10.0, 2.0);
        this.b(16774103, 0.0, 0.0, 5.0, 8.0, 8.0, 1.0);

        for (int var1 = 0; var1 < 4; var1++) {
            this.roll(1.570796);
            this.b(2432818, 0.0, 3.0, 5.6, 1.0, 1.0, 0.45);
        }

        this.joint(0.0, 0.0, 6.0, 0.0, 0.0, this.t * 0.12);
        this.b(2432818, 0.0, 1.5, 0.0, 0.74, 4.0, 0.5);
        this.end();
        this.joint(0.0, 0.0, 6.4, 0.0, 0.0, this.t * 0.014);
        this.b(10041909, 1.0, 0.0, 0.0, 3.0, 0.8, 0.5);
        this.end();

        for (int var4 : sides) {
            this.b(7364685, (double)(var4 * 5), 0.0, 0.0, 2.0, 5.0, 5.0);
        }
    }

    void euclid(int var1, double var2) {
        this.b(14274740, 0.0, 0.0, 0.0, 9.0, 8.0, 8.0);
        this.b(7623482, 0.0, 0.0, 4.0, 10.0, 4.0, 1.0);
        this.b(15251296, 0.0, 3.0, 0.0, 11.0, 2.0, 10.0);

        for (int var7 : sides) {
            this.g(var1, (double)(2 * var7), 0.0, 4.7, 2.0, 1.3 + var2, 1.0);
            this.joint((double)(5 * var7), 1.0, 0.0, 0.0, 0.0, (double)var7 * (0.2 + 0.09 * this.s(this.t * 0.13)));
            this.b(12422741, 0.0, 1.0, 0.0, 2.0, 6.0, 3.0);
            this.end();
        }
    }

    void husk() {
        for (int var4 : sides) {
            this.joint((double)(var4 * 5), 21.0, 0.0, 0.08 * this.s(0.19 * this.t + (double)var4), 0.0, (double)var4 * 0.25);
            this.b(5001555, 0.0, 0.0, 0.0, 4.0, 4.0, 6.0);
            this.b(8491400, 0.0, 2.0, 0.0, 5.0, 1.0, 7.0);
            this.end();
        }

        this.joint(0.0, 18.0, -2.0, 0.12 * this.s(this.t * 0.14), 0.0, 0.16 * this.s(0.17 * this.t));
        this.b(4868173, 0.0, 0.0, 0.0, 9.0, 10.0, 4.0);

        for (int var5 = 0; var5 < 3; var5++) {
            this.g(10089909, (double)(-2 + var5), (double)(3 - var5 * 2), -2.0, 2.0, 2.0, 1.0);
        }

        this.end();
    }
}
