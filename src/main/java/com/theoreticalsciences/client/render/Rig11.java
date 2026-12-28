// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

final class Rig11 {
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

    static void ExpansionMob_moth(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11 var6 = new Rig11(var0, var1, var2, var1, var4, var5, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var6.moth();
        var0.popPose();
    }

    static void ExpansionMob_mite(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, float var5, float var6, int var7, int var8
    ) {
        Rig11 var9 = new Rig11(var0, var1, var3, var2, var7, var8, var4 + 0.0F, var5, var6);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var9.mite(-1.0F);
        var0.popPose();
    }

    static void ExpansionMob_skitterer(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.skitterer();
        var0.popPose();
    }

    static void ExpansionMob_hound(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.hound();
        var0.popPose();
    }

    static void ExpansionMob_jelly(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11 var6 = new Rig11(var0, var1, var2, var1, var4, var5, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var6.jelly();
        var0.popPose();
    }

    static void ExpansionMob_bellhop(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.person(0);
        var0.popPose();
    }

    static void HomeMob_lamb(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, float var7, float var8, int var9, int var10
    ) {
        Rig11 var11 = new Rig11(var0, var1, var1, var1, var9, var10, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var11.lamb(var6, var7, var8);
        var0.popPose();
    }

    static void HomeMob_ray(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var1, var1, var5, var6, var3 + (float)(var4 % 37), 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.ray();
        var0.popPose();
    }

    static void DeepTime_mammoth(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, float var6, int var7, int var8) {
        Rig11 var9 = new Rig11(var0, var1, var1, var1, var7, var8, var2 + 0.0F, var3, var4);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var9.mammoth(var5, var6);
        var0.popPose();
    }

    static void DeepTime_meganeura(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var1, var2, var5, var6, var3 + (float)(var4 % 37), 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.meganeura();
        var0.popPose();
    }

    static void InteriorMob_crawler(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, boolean var6, int var7, int var8
    ) {
        Rig11 var9 = new Rig11(var0, var1, var2, var1, var7, var8, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var9.crawler(var6);
        var0.popPose();
    }

    static void InteriorMob_husk(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7, float var8) {
        Rig11 var9 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(var8 / 16.0F, var8 / 16.0F, var8 / 16.0F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var9.person(1);
        var0.popPose();
    }

    static void FrontierMob_swan(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var1, var1, var6, var7, var2 + 0.0F, var3, var4);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.swan(var5);
        var0.popPose();
    }

    static void FrontierMob_stretcher(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.person(3);
        var0.popPose();
    }

    static void FrontierMob_phantom(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11 var8 = new Rig11(var0, var1, var2, var1, var6, var7, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var8.person(2);
        var0.popPose();
    }

    static void TitanMob_slug(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, float var5, float var6, int var7, int var8
    ) {
        Rig11 var9 = new Rig11(var0, var1, var3, var2, var7, var8, var4 + 0.0F, var5, var6);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var9.slug();
        var0.popPose();
    }

    static void TitanMob_sprite(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11 var6 = new Rig11(var0, var1, var2, var1, var4, var5, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var6.sprite();
        var0.popPose();
    }

    static void TitanMob_drifter(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var2, var2, var1, var5, var6, var3 + (float)(var4 % 37), 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        var7.drifter();
        var0.popPose();
    }

    static void InnerMob_grazer(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var2, var1, var5, var6, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.grazer(var4);
        var0.popPose();
    }

    static void InnerMob_eel(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var2, var1, var5, var6, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.eel(var4);
        var0.popPose();
    }

    static void InnerMob_angler(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var2, var1, var5, var6, var3 + 0.0F, 0.0F, 0.0F);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.angler(var4);
        var0.popPose();
    }

    static void InnerMob_crab(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6) {
        Rig11 var7 = new Rig11(var0, var1, var1, var1, var5, var6, var2 + 0.0F, var3, var4);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var7.crab();
        var0.popPose();
    }

    static void MindEng_mite(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, float var6, int var7, int var8) {
        Rig11 var9 = new Rig11(var0, var1, var2, var1, var7, var8, var3 + 0.0F, var4, var5);
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var9.mite(var6);
        var0.popPose();
    }

    Rig11(PoseStack var1, VertexConsumer var2, VertexConsumer var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9) {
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
            var2,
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

    void feet(double var1, double var3, double var5, double var7, int var9, int var10, double var11) {
        for (int var16 : sides) {
            for (int var20 : sides) {
                double var21 = this.s(this.w * var11) * (double)var16 * (double)var20 * this.a;
                this.joint(var1 * (double)var16, var5, var3 * (double)var20, 0.75 * var21, 0.0, 0.0);
                this.b(var9, 0.0, -var5 * 0.4, 0.0, var7, var5 * 0.82, var7);
                this.b(var10, 0.0, -var5 * 0.89, 0.1, var7 + 0.1, var5 * 0.23, var7 + 0.35);
                this.end();
            }
        }
    }

    void hound() {
        this.feet(2.15, 4.5, 8.0, 3.0, 6440004, 3417912, 0.72);
        this.b(6571325, 0.0, 10.0, -1.0, 7.0, 6.0, 13.0);
        this.b(8475459, 0.0, 10.5, 4.0, 8.0, 8.0, 5.0);
        this.b(13801571, 0.0, 9.0, 6.5, 5.0, 5.0, 1.0);
        this.joint(0.0, 12.0, 6.0, 0.07 * this.s(this.t * 0.13), 0.16 * this.s(this.t * 0.08), 0.12 * this.s(this.t * 0.06));
        this.b(8739401, 0.0, 1.0, 2.0, 7.0, 6.0, 6.0);
        this.b(14262889, 0.0, -0.5, 6.0, 4.0, 3.0, 3.0);
        this.b(2432818, 0.0, 0.4, 7.5, 3.0, 1.5, 1.0);

        for (int var4 : sides) {
            this.b(5387331, (double)var4 * 2.4, 5.0, 1.0, 2.0, 3.0, 2.0);
            this.g(16762193, (double)(var4 * 2), 1.4, 5.0, 1.0, 1.0, 0.4);
        }

        this.end();
        this.joint(0.0, 11.0, -7.0, 0.5, 0.5 * this.s(0.35 * this.t), 0.0);

        for (double var5 = 4.0; var5 > 0.18; var5 *= 0.53) {
            this.b(var5 < 1.0 ? 16762193 : 11893073, 0.0, 0.0, -var5 * 0.48, var5, var5, var5);
            this.move(0.0, 0.0, -var5 * 0.95);
            this.p.mulPose(Axis.XP.rotation(0.36F));
        }

        this.end();
    }

    void lamb(int var1, float var2, float var3) {
        double var4 = var1 > 0 ? this.s(Math.PI * (double)((float)var1 - var2) / 40.0) : 0.0;
        this.feet(3.0, 4.0, 7.0, 3.0, 14728340, 13866297, 0.73);
        this.b(16774103, 0.0, 10.0, 0.0, 11.0, 9.0, 15.0);
        this.b(15325374, 0.0, 6.5, 0.0, 10.0, 3.0, 13.0);
        this.joint(0.0, 12.0, -7.0, 0.35 * this.s(this.t * 0.32), 0.0, 0.0);
        this.b(16774103, 0.0, -1.0, -1.0, 3.0, 4.0, 3.0);
        this.end();
        this.joint(
            0.0, 12.0 - 5.0 * var4, 6.0, 0.85 * var4 + 0.04 * this.s(this.t * 0.14), -0.017 * (double)Math.clamp(var3, -40.0F, 40.0F) * (1.0 - var4), 0.0
        );
        this.b(16175278, 0.0, 0.0, 3.0, 7.0, 7.0, 6.0);
        this.b(16774103, 0.0, 3.0, 2.0, 8.0, 3.0, 6.0);
        this.eyes(2.0, 0.0, 6.0, 1.0, 2432818);
        this.b(12878461, 0.0, -1.5, 6.0, 2.0, 1.0, 0.6);

        for (int var9 : sides) {
            this.joint((double)(var9 * 3), 1.0, 2.0, 0.0, 0.0, (double)var9 * (-0.24 + 0.18 * this.s(this.t * 0.22)));
            this.b(16768949, (double)var9 * 1.5, 0.0, 0.0, 3.0, 2.0, 2.0);
            this.end();
            this.b(16762193, (double)var9 * 2.5, 5.0, 2.0, 1.6, 2.0, 2.0);
            double var10 = 7.0 + 0.35 * this.s(this.t * 0.09);
            this.g(16768899, (double)(4 * var9), var10, 2.0, 0.65, 0.55, 7.0);
            this.g(16768899, 0.0, var10, 2.0 + (double)var9 * 3.5, 8.6, 0.55, 0.65);
        }

        this.end();
    }

    void mammoth(int var1, float var2) {
        double var3 = var1 > 0 ? (double)Math.clamp(Math.min((float)var1 - var2, (float)(60 - var1) + var2) / 10.0F, 0.0F, 1.0F) : 0.0;
        this.feet(9.0, 14.0, 20.0, 9.0, 6372914, 4337720, 0.39);
        this.b(7884858, 0.0, 27.0, -1.0, 30.0, 26.0, 43.0);
        this.b(9001020, 0.0, 37.0, 9.0, 28.0, 14.0, 23.0);

        for (int var8 : sides) {
            for (int var9 = 0; var9 < 5; var9++) {
                this.b(5978673, (double)(var8 * 14), 16.0, (double)(-17 + var9 * 8), 3.0, (double)(9 + var9 % 3 * 2), 7.9);
            }
        }

        this.joint(0.0, 33.0 - 7.0 * var3, 17.0, 0.32 * var3 + 0.05 * this.s(this.t * 0.09), 0.085 * this.s(this.t * 0.055), 0.0);
        this.b(8607035, 0.0, 0.0, 8.0, 22.0, 22.0, 18.0);
        this.b(6503473, 0.0, 8.0, 10.0, 23.0, 9.0, 18.0);
        this.eyes(7.0, 0.0, 17.0, 2.0, 2432818);

        for (int var14 : sides) {
            this.joint((double)(var14 * 10), 4.0, 5.0, 0.0, (double)var14 * (0.38 + 0.19 * this.s(this.t * 0.14)), 0.0);
            this.b(5846317, (double)(5 * var14), -5.0, 0.0, 11.0, 14.0, 4.0);
            this.end();
            this.joint((double)(var14 * 7), -7.0, 14.0, 0.57, (double)var14 * 0.28, 0.0);

            for (int var15 = 0; var15 < 5; var15++) {
                this.b(16770479, 0.0, 0.0, 3.0, 4.0 - (double)var15 * 0.55, 4.0 - (double)var15 * 0.55, 6.6);
                this.move(0.0, 0.0, 6.0);
                this.p.mulPose(Axis.XP.rotation(-0.38F));
            }

            this.end();
        }

        this.joint(0.0, -3.0, 17.0, 0.0, 0.0, 0.15 * this.s(this.t * 0.11) * (1.0 - var3));

        for (int var11 = 0; var11 < 5; var11++) {
            this.p.mulPose(Axis.XP.rotation((float)(-0.09 + 0.1 * this.s(this.t * 0.1 - (double)var11 * 0.7) - var3 * 0.14)));
            this.b(var11 % 2 == 0 ? 7423802 : 8672836, 0.0, -2.6, 0.0, (double)(7 - var11), 5.8, (double)(7 - var11));
            this.move(0.0, -5.2, 0.0);
        }

        this.end();
        this.end();
    }

    void ray() {
        this.move(0.0, 5.0, 0.0);
        this.b(10996708, 0.0, 0.0, 0.0, 14.0, 5.0, 22.0);
        this.b(16774103, 0.0, -2.0, 0.0, 13.0, 2.0, 21.0);
        this.eyes(4.0, 1.0, 11.0, 1.5, 2432818);

        for (int var4 : sides) {
            this.b(16774103, (double)(5 * var4), -1.0, 13.0, 3.0, 2.0, 6.0);
            this.joint((double)(6 * var4), 0.0, 1.0, 0.0, 0.0, 0.0);

            for (int var5 = 0; var5 < 4; var5++) {
                this.p.mulPose(Axis.ZP.rotation((float)((double)var4 * 0.34 * this.s(this.t * 0.14 - (double)var5 * 0.74))));
                this.b(var5 == 3 ? 16774103 : 12902384, (double)var4 * 2.5, 0.0, (double)(-var5), 5.3, 3.8 - (double)var5 * 0.8, (double)(18 - var5 * 4));
                this.move((double)(5 * var4), 0.0, 0.0);
            }

            this.end();
        }

        this.joint(0.0, 0.0, -10.0, 0.0, 0.0, 0.0);

        for (int var6 = 0; var6 < 4; var6++) {
            this.p.mulPose(Axis.YP.rotation((float)(0.2 * this.s(this.t * 0.12 - (double)var6 * 0.6))));
            this.b(7904700, 0.0, 0.0, -3.0, 2.0 - (double)var6 * 0.4, 1.4, 6.4);
            this.move(0.0, 0.0, -6.0);
        }

        this.end();
    }

    void swan(int var1) {
        double var2 = Math.min(1.0, (double)var1 / 6.0);

        for (int var7 : sides) {
            this.joint((double)(var7 * 2), 6.0, 0.0, (double)var7 * this.s(this.w * 0.7) * this.a, 0.0, 0.0);
            this.b(2432818, 0.0, -3.0, 0.0, 1.5, 6.0, 1.5);
            this.b(2432818, 0.0, -5.6, 1.0, 2.0, 0.8, 4.0);
            this.end();
            this.joint(
                (double)(var7 * 4), 10.0, 3.0, 0.0, (double)var7 * (-0.18 - 0.62 * var2), (double)var7 * (0.14 + 0.08 * this.s(0.13 * this.t) + var2 * 0.65)
            );
            this.b(3683652, (double)var7, 0.0, -5.0, 3.0, 6.0, 13.0);
            this.b(15261665, (double)var7, -1.0, -12.0, 2.0, 3.0, 4.0);
            this.end();
        }

        this.b(2630963, 0.0, 8.0, 0.0, 10.0, 8.0, 16.0);
        this.b(2432818, 0.0, 10.0, -8.0, 6.0, 4.0, 6.0);
        this.joint(0.0, 10.0, 6.0, 0.15 * this.s(this.t * 0.12) + var2 * 0.5, 0.24 * this.s(this.t * 0.09), 0.0);
        this.b(2432818, 0.0, 4.0, 0.0, 4.0, 10.0, 4.0);
        this.b(2432818, 0.0, 11.0, 1.0, 3.0, 6.0, 3.0);
        this.b(3157302, 0.0, 14.0, 2.0, 5.0, 5.0, 6.0);
        this.eyes(1.5, 14.0, 5.0, 0.8, 15249793);
        this.b(13975351, 0.0, 13.0, 7.0, 3.0, 2.0, 4.0);
        this.b(16774103, 0.0, 13.0, 9.0, 3.0, 1.6, 1.0);
        this.end();
    }

    void person(int var1) {
        boolean var2 = var1 == 0;
        boolean var3 = var1 == 1;
        boolean var4 = var1 == 2;
        int var5 = var2 ? 12006200 : (var3 ? 6646344 : (var4 ? 11780322 : 6372148));
        int var6 = var2 ? 15644807 : (var3 ? 9605484 : (var4 ? 14413055 : 4269880));
        int var7 = var2 ? 16762193 : (var3 ? 12385364 : (var4 ? 10417663 : 16746557));
        double var8 = var1 == 3 ? 18.0 : 12.0;
        double var10 = var1 == 3 ? 15.0 : 11.0;
        double var12 = var1 == 3 ? 5.0 : 8.0;

        for (int var17 : sides) {
            this.joint((double)var17 * var12 / 4.0, var8, 0.0, (double)var17 * this.s(this.w * 0.67) * this.a * 0.85, 0.0, 0.0);
            this.b(var2 ? 3682378 : var5, 0.0, -var8 * 0.42, 0.0, var12 / 2.0 - 0.1, var8 * 0.86, 4.0);
            this.b(var4 ? var6 : 2432818, 0.0, 1.0 - var8, 0.4, var12 / 2.0, 2.0, 4.8);
            this.end();
        }

        this.joint(0.0, var8, 0.0, var3 ? 0.24 : (var4 ? -0.08 : 0.035 * this.s(0.14 * this.t)), 0.0, 0.0);
        this.b(var5, 0.0, var10 / 2.0, 0.0, var12, var10, 5.0);
        this.b(var2 ? 5318452 : var6, 0.0, 1.5, 0.0, var12 + 0.25, 1.0, 5.25);
        if (var2) {
            for (int var20 = 0; var20 < 3; var20++) {
                this.b(16762193, 0.0, 4.0 + (double)var20 * 2.5, 2.6, 1.0, 1.0, 0.5);
            }
        } else {
            for (int var21 = 0; var21 < 4; var21++) {
                this.g(var7, (double)(var21 % 2), (double)(3 + var21 * 2), 2.55, 1.25, 2.0, 0.3);
            }
        }

        for (int var25 : sides) {
            double var18 = var1 == 3 ? 19.0 : 11.0;
            this.joint(
                (double)var25 * (var12 / 2.0 + 1.55),
                var10 - 0.8,
                0.0,
                (var3 ? -1.24 : (var4 ? -0.6 : 0.0)) - (double)var25 * this.s(this.w * 0.67) * this.a * 0.65,
                (double)var25 * 0.06,
                (double)var25 * (0.09 + 0.055 * this.s(0.13 * this.t))
            );
            this.b(var5, 0.0, -var18 * 0.39, 0.0, 3.0, var18 * 0.8, 4.0);
            this.b(var6, 0.0, -var18 * 0.9, 0.0, 3.0, var18 * 0.23, 3.5);
            if (var2) {
                this.b(16762193, 0.0, -8.0, 0.0, 3.2, 1.0, 4.2);
                if (var25 == 1) {
                    this.joint(0.0, -10.0, 2.0, 0.22 * this.s(this.t * 0.24), 0.0, 0.0);
                    this.b(16762193, 0.0, -2.0, 0.0, 1.0, 5.0, 1.0);
                    this.b(16762193, 1.0, -4.0, 0.0, 1.0, 1.0, 1.0);
                    this.end();
                }
            }

            this.end();
        }

        this.joint(0.0, var10, 0.0, 0.05 * this.s(this.t * 0.12), 0.22 * this.s(this.t * 0.076), var4 ? 0.14 : 0.0);
        this.b(var6, 0.0, 3.5, 0.0, 7.0, 7.0, 7.0);
        this.eyes(2.0, 3.5, 3.5, 1.25, var2 ? 2432818 : var7);
        if (var2) {
            this.b(5582891, 0.0, 6.0, 0.0, 7.2, 2.0, 7.2);
            this.b(var5, 0.0, 8.0, 0.0, 7.0, 3.0, 7.0);
            this.b(16762193, 0.0, 7.0, 0.0, 7.2, 0.7, 7.2);
            this.b(2432818, 0.0, 6.5, 4.0, 7.0, 0.7, 2.0);
            this.b(13533535, 0.0, 2.0, 4.0, 2.0, 2.0, 2.0);
        } else {
            this.b(2432818, 0.0, 1.3, 3.55, 4.0, 0.9, 0.3);
            this.b(var5, 0.0, 6.5, -0.5, 7.6, 2.0, 7.6);
            if (var4) {
                this.b(var5, 0.0, 2.0, -4.0, 8.0, 10.0, 2.0);
            }
        }

        this.end();
        this.end();
    }

    void moth() {
        this.move(0.0, 4.0 + 0.5 * this.s(0.2 * this.t), 0.0);
        this.b(14853992, 0.0, 0.0, -1.0, 2.0, 2.0, 6.0);
        this.b(16774103, 0.0, 0.0, 2.0, 3.0, 3.0, 3.0);
        this.eyes(1.0, 0.0, 3.5, 0.8, 2432818);

        for (int var4 : sides) {
            this.joint((double)var4, 1.0, 3.0, 0.3, 0.0, (double)(-var4) * 0.45);
            this.b(9855812, 0.0, 1.0, 0.0, 0.4, 2.0, 0.4);
            this.end();
            this.joint((double)var4, 0.0, 0.0, 0.0, 0.0, (double)var4 * (0.38 + 0.87 * this.s(this.t * 0.95)));
            this.film(16770724, (double)(var4 * 3), 0.0, 1.0, 6.0, 0.45, 4.0);
            this.film(15049580, (double)var4 * 2.5, 0.0, -2.4, 4.5, 0.45, 2.7);
            this.b(11561810, (double)(var4 * 5), 0.0, 1.0, 2.0, 0.55, 2.0);
            this.g(16774103, (double)(var4 * 5), 0.0, 1.0, 1.0, 0.65, 1.0);
            this.end();
        }
    }

    void meganeura() {
        this.move(0.0, 3.5, 0.0);
        this.b(4547414, 0.0, 0.0, 3.0, 4.0, 3.5, 7.0);

        for (int var1 = 0; var1 < 5; var1++) {
            this.b(var1 % 2 == 0 ? 3561811 : 5610885, 0.0, 0.0, (double)(-2 - var1 * 3), 2.0 - (double)var1 * 0.2, 2.0 - (double)var1 * 0.2, 3.0);
        }

        for (int var4 : sides) {
            this.b(8637588, 1.6 * (double)var4, 0.0, 7.0, 2.4, 3.0, 3.0);

            for (int var5 = 0; var5 < 2; var5++) {
                this.joint(
                    (double)var4,
                    1.0,
                    (double)(1 + var5 * 4),
                    0.0,
                    (double)var4 * (0.33 - (double)var5 * 0.5),
                    (double)var4 * (0.14 + 0.57 * this.s(this.t * 1.38 - (double)var5 * 0.7))
                );
                this.film(12904142, (double)(7 * var4), 0.0, 0.0, 14.0, 0.25, 3.5);
                this.b(4219481, (double)(7 * var4), 0.0, 1.65, 14.0, 0.38, 0.4);
                this.b(11098422, (double)(12 * var4), 0.0, 1.0, 2.0, 0.35, 1.0);
                this.end();
            }

            for (int var7 = 0; var7 < 3; var7++) {
                this.joint((double)var4, -1.0, (double)var7 * 1.6 + 1.0, -0.6, 0.0, (double)var4 * 0.5);
                this.b(2432818, 0.0, -1.0, 0.0, 0.5, 2.0, 0.5);
                this.end();
            }
        }
    }

    void legs(int var1, double var2, double var4, double var6, int var8, double var9) {
        for (int var14 : sides) {
            for (int var15 = 0; var15 < var1; var15++) {
                double var16 = this.w * 1.45 + (double)var15 * Math.PI + (var14 < 0 ? Math.PI : 0.0);
                this.joint(
                    (double)var14 * var2,
                    var4,
                    ((double)var15 - (double)(var1 - 1) * 0.5) * var6,
                    var9 * this.s(var16) * 0.64,
                    0.0,
                    (double)var14 * (0.22 + 0.28 * var9 * Math.max(0.0, this.s(var16 + 1.57)))
                );
                this.b(var8, (double)var14 * 1.55, 0.0, 0.0, 3.5, 1.0, 1.0);
                this.b(var8, (double)(var14 * 3), -var4 * 0.55, 0.0, 0.95, var4 * 1.2, 1.0);
                this.end();
            }
        }
    }

    void mite(float var1) {
        boolean var2 = var1 < 0.0F;
        int var3 = var2 ? 4484489 : 9191979;
        this.legs(3, 2.0, 3.0, 2.0, var3, this.a);
        this.b(var3, 0.0, 4.0, -1.0, 5.0, 4.0, 5.0);
        if (var2) {
            this.film(11988223, 0.0, 4.0, -1.0, 6.0, 5.0, 6.0);
        }

        if (!var2) {
            for (int var4 = 0; var4 < 3; var4++) {
                this.joint(0.0, 5.8, (double)(-var4 * 2), 0.18 + (var1 > 0.0F ? 0.17 * this.s(this.t * 0.56 - (double)var4) : 0.0), 0.0, 0.0);
                this.b(var4 == 1 ? 12212009 : 14846790, 0.0, 0.0, 0.0, 6.0 - (double)var4 * 0.5, 1.6, 2.35);
                this.end();
            }
        }

        this.joint(0.0, 4.0, 2.0, 0.14 + (var1 > 0.0F ? 0.35 + 0.16 * this.s(this.t * 0.9) : 0.0), 0.0, 0.0);
        this.b(var2 ? 7577529 : 12609336, 0.0, 0.0, 1.0, 5.0, 3.0, 3.0);

        for (int var7 : sides) {
            this.g(var2 ? 10417663 : 16762193, (double)var7, 0.0, 2.5, 1.0, 1.0, 0.5);
            this.joint((double)var7, -1.0, 2.0, 0.0, (double)var7 * 0.27 * this.s(this.t * (var1 > 0.0F ? 0.95 : 0.32)), 0.0);
            this.b(2432818, 0.0, -0.6, 1.0, 0.8, 1.4, 2.0);
            this.end();
        }

        this.end();
    }

    void skitterer() {
        this.legs(4, 2.2, 3.0, 1.6, 7029813, this.a);
        this.b(14861723, 0.0, 4.0, -2.0, 6.0, 5.0, 6.0);
        this.b(6570298, 0.0, 4.0, 3.0, 5.0, 4.0, 4.0);

        for (int var4 : sides) {
            this.b(12421207, (double)(var4 * 2), 6.0, -2.0, 1.0, 1.0, 5.0);
            this.g(
                var4 == 1 ? 10417663 : 16750446,
                1.6 * (double)var4 * this.s(0.22 * this.t),
                4.0 + (double)var4 * this.s(0.22 * this.t + 1.57),
                5.0,
                0.95,
                0.95,
                0.7
            );
        }
    }

    void crawler(boolean var1) {
        double var2 = Math.min(1.0, this.a * 4.0);

        for (int var4 = 0; var4 < 6; var4++) {
            double var5 = this.w * 2.0 - (double)var4 * 0.88;
            this.joint(var2 * this.s(var5) * 1.6, var1 ? var2 * this.s(var5) * 1.4 : 0.0, (double)(10 - var4 * 4), 0.0, -0.24 * var2 * this.s(var5 + 1.57), 0.0);
            this.legs(1, 2.0, 4.0, 1.0, 5781817, var2 * (0.55 + 0.45 * this.s(var5)));
            this.b(4338747, 0.0, 4.0, 0.0, 8.0, 5.0, 4.2);
            this.b(6440777, 0.0, 6.0, 0.0, 6.0, 2.0, 3.0);
            this.g(16741931, 0.0, 5.0, 1.6, 8.2, 2.0, 0.6);
            if (var4 == 0) {
                for (int var10 : sides) {
                    this.g(16762193, (double)(2 * var10), 5.0, 2.2, 1.0, 1.0, 0.6);
                    this.joint((double)(var10 * 2), 6.0, 1.0, -0.38, (double)var10 * (0.45 + 0.2 * this.s(0.15 * this.t)), 0.0);
                    this.b(10310977, 0.0, 0.0, 2.0, 0.65, 0.65, 5.0);
                    this.end();
                }
            }

            this.end();
        }
    }

    void crab() {
        this.legs(4, 5.0, 4.0, 2.0, 11686978, Math.min(1.0, this.a * 3.0));
        this.b(13854795, 0.0, 5.0, 0.0, 13.0, 5.0, 10.0);
        this.b(15438432, 0.0, 7.0, 0.0, 10.0, 2.0, 8.0);
        this.b(16764310, 0.0, 3.0, 1.0, 10.0, 2.0, 9.0);

        for (int var4 : sides) {
            this.b(2432818, (double)(var4 * 3), 7.0, 5.0, 1.5, 3.0, 1.5);
            this.joint((double)(var4 * 5), 5.0, 4.0, -0.22 + 0.18 * this.s(this.t * 0.16 + (double)var4), (double)var4 * 0.38, 0.0);
            this.b(10503483, 0.0, 0.0, 2.0, 2.0, 2.0, 5.0);
            this.b(15365200, 0.0, 0.0, 5.0, 4.0, 3.0, 5.0);
            this.joint(0.0, 1.0, 4.0, -0.48 - 0.36 * this.s(this.t * 0.18 + (double)var4), 0.0, 0.0);
            this.b(16756083, 0.0, 0.0, 2.0, 3.0, 1.5, 4.0);
            this.end();
            this.end();
        }
    }

    void grazer(float var1) {
        this.joint(0.0, 4.0, 0.0, Math.toRadians((double)var1), 0.0, 0.0);
        this.b(16572622, 0.0, 1.0, 5.0, 5.0, 4.0, 5.0);
        this.eyes(1.7, 2.0, 7.5, 1.0, 2432818);

        for (int var5 : sides) {
            this.joint((double)var5, 2.0, 7.0, -0.24 + 0.13 * this.s(this.t * 0.17), (double)var5 * 0.4, 0.0);
            this.b(15707275, 0.0, 0.0, 4.0, 0.45, 0.45, 8.0);
            this.end();
        }

        for (int var7 = 0; var7 < 5; var7++) {
            this.joint(0.0, 1.6 - (double)(var7 * var7) * 0.14, 1.5 - (double)(var7 * 2), 0.1 * this.s(0.3 * this.t - (double)var7), 0.0, 0.0);
            this.b(var7 % 2 == 0 ? 15182483 : 16762026, 0.0, 0.0, 0.0, 5.0 - (double)var7 * 0.5, 4.0 - (double)var7 * 0.45, 2.2);

            for (int var6 : sides) {
                this.joint((double)var6, -1.0, 0.0, 0.66 * this.s(this.t * 0.45 - (double)var7), 0.0, (double)var6 * 0.36);
                this.b(16774103, 0.0, -1.0, 0.0, 0.6, 3.0, 1.0);
                this.end();
            }

            this.end();
        }

        this.joint(0.0, -0.5, -7.0, 0.55 * this.s(0.24 * this.t), 0.0, 0.0);
        this.b(12022130, 0.0, 0.0, -2.0, 5.0, 0.75, 4.0);
        this.end();
        this.end();
    }

    void eel(float var1) {
        this.joint(0.0, 4.0, 8.0, Math.toRadians((double)var1), 0.0, 0.0);
        this.b(4486552, 0.0, 0.0, 0.0, 6.0, 5.0, 6.0);
        this.eyes(2.0, 1.0, 3.0, 1.0, 2432818);
        this.b(10417663, 0.0, -2.0, 2.0, 5.0, 1.3, 4.0);
        this.b(3700365, 0.0, 3.0, 1.0, 0.5, 3.0, 0.5);
        this.g(10417663, 0.0, 5.0, 1.0, 1.6, 1.6, 1.6);
        this.move(0.0, 0.0, -3.0);

        for (int var2 = 0; var2 < 9; var2++) {
            double var3 = 5.7 - (double)var2 * 0.48;
            this.p.mulPose(Axis.YP.rotation((float)(0.22 * this.s(this.t * 0.25 - (double)var2 * 0.67))));
            this.b(4355733, 0.0, 0.0, -1.7, var3, var3 * 0.83, 3.65);
            this.b(8437454, 0.0, var3 * 0.4, -1.7, 0.8, 2.0, 3.4);
            if (var2 % 2 == 0) {
                for (int var8 : sides) {
                    this.g(10417663, (double)var8 * var3 * 0.5, 0.0, -1.5, 0.6, 0.8, 1.0);
                }
            }

            this.move(0.0, 0.0, -3.4);
        }

        this.b(9226966, 0.0, 0.0, -2.0, 0.7, 5.0, 5.0);
        this.end();
    }

    void angler(float var1) {
        this.b(4342361, 0.0, 7.0, -1.0, 14.0, 10.0, 12.0);
        this.b(6444654, 0.0, 11.0, 0.0, 10.0, 4.0, 10.0);
        this.b(2432818, 0.0, 6.0, 5.0, 12.0, 6.0, 2.0);
        this.eyes(5.0, 10.0, 5.0, 2.0, 16762193);
        this.joint(0.0, 4.0, 3.0, 0.28 + 0.2 * this.s(0.1 * this.t) * (double)(1.0F - var1) + (double)var1 * 0.41, 0.0, 0.0);
        this.b(8872301, 0.0, 0.0, 3.0, 13.0, 2.0, 7.0);

        for (byte var2 = -4; var2 <= 4; var2 += 2) {
            this.b(16774103, (double)var2, 1.7, 6.0, 1.0, 2.0, 1.0);
        }

        this.end();

        for (byte var3 = -5; var3 <= 5; var3 += 2) {
            this.b(16774103, (double)var3, 8.0, 6.3, 0.8, 2.0, 0.8);
        }

        this.joint(0.0, 12.0, 0.0, 0.12 * this.s(this.t * 0.17) * (double)(1.0F - var1), 0.0, 0.0);
        this.b(6444654, 0.0, 3.0, 0.0, 1.0, 7.0, 1.0);
        this.b(6444654, 0.0, 6.0, 4.0, 1.0, 1.0, 8.0);
        this.g(16383940, 0.0, 5.0, 8.0, 3.0, 3.0, 3.0);
        this.end();
        this.joint(0.0, 7.0, -7.0, 0.0, 0.65 * this.s(0.21 * this.t) * (double)(1.0F - var1), 0.0);
        this.b(7033719, 0.0, 0.0, -3.0, 3.0, 5.0, 7.0);
        this.b(9992337, 0.0, 0.0, -8.0, 1.0, 8.0, 5.0);
        this.end();
    }

    void slug() {
        for (int var1 = 0; var1 < 7; var1++) {
            double var2 = 6.0 - (double)var1 * 0.54;
            double var4 = var2 * 0.7 + 0.6 * this.s(this.w + this.t * 0.09 + (double)var1 * 0.93);
            this.b(5730946, 0.0, 0.6, (double)(9 - var1 * 3), var2, 1.0, 3.0);
            this.b(9615821, 0.0, 1.0 + var4 / 2.0, (double)(9 - var1 * 3), var2, var4, 3.1);
            if (var1 % 2 == 1) {
                this.g(10417663, 0.0, 1.0 + var4, (double)(9 - var1 * 3), 1.0, 0.6, 1.5);
            }

            if (var1 == 0) {
                for (int var9 : sides) {
                    this.joint((double)var9, 1.0 + var4, 10.0, 0.45 + 0.15 * this.s(0.14 * this.t + (double)var9), 0.0, (double)(-var9) * 0.34);
                    this.b(9547213, 0.0, 2.0, 0.0, 0.7, 4.0, 0.7);
                    this.g(10417663, 0.0, 4.0, 0.0, 1.4, 1.4, 1.4);
                    this.end();
                }
            }
        }
    }

    void jelly() {
        double var1 = this.s(0.18 * this.t);
        double var3 = 10.0 + 1.6 * var1;
        this.film(11506413, 0.0, 13.0, 0.0, var3, 4.0, var3);
        this.film(13814783, 0.0, 16.0, 0.0, var3 - 3.0, 2.0, var3 - 3.0);
        this.g(16756719, 0.0, 12.0, 0.0, 4.0, 4.0, 4.0);

        for (int var8 : sides) {
            for (int var12 : sides) {
                this.joint(
                    (double)var8 * var3 * 0.32, 11.0, (double)var12 * var3 * 0.32, 0.22 * this.s(0.19 * this.t + (double)var8), 0.0, (double)var12 * 0.3 * var1
                );

                for (int var13 = 0; var13 < 3; var13++) {
                    this.p.mulPose(Axis.ZP.rotation((float)(0.23 * this.s(0.2 * this.t - (double)var13 + (double)var8))));
                    this.film(13083636, 0.0, -1.7, 0.0, 1.0, 3.55, 1.0);
                    this.move(0.0, -3.4, 0.0);
                }

                this.end();
            }
        }
    }

    void sprite() {
        this.move(0.0, 7.0, 0.0);
        this.g(11861997, 0.0, 0.0, 0.0, 5.0, 5.0, 5.0);

        for (int var4 : sides) {
            this.joint(0.0, 0.0, 0.0, 0.62 * (double)var4, this.t * 0.09 * (double)var4, 0.0);

            for (int var5 = 0; var5 < 6; var5++) {
                this.b(var5 % 2 == 0 ? 6398615 : 14089711, 5.0, 0.0, 0.0, 2.0, 2.0, 2.0);
                this.p.mulPose(Axis.YP.rotation(1.0472F));
            }

            this.end();
        }
    }

    void drifter() {
        this.joint(0.0, 6.0, 0.0, 0.32 * this.s(0.1 * this.t), this.t * 0.033, 0.0);
        this.b(5845809, 0.0, 0.0, 0.0, 5.0, 5.0, 5.0);

        for (int var4 : sides) {
            this.film(14255441, (double)(3 * var4), this.s(0.12 * this.t + (double)var4), 0.0, 5.0, 6.0, 7.0);
            this.film(15905130, 0.0, (double)(2 * var4), (double)(var4 * 3), 6.0, 5.0, 4.0);
            this.b(6305070, (double)(4 * var4), (double)(2 * var4), 2.0, 2.0, 2.0, 2.0);
        }

        this.end();
    }
}
