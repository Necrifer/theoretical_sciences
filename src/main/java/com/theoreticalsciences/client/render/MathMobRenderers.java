// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.math.EuclidsAutomaton;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class MathMobRenderers {
    private static final int FULL = 15728880;
    private static final int NO = OverlayTexture.NO_OVERLAY;
    static final int[] MARBLE = new int[]{-725020, -3554895};
    static final int[] MARBLE_WARM = new int[]{-1186606, -4608360};
    static final int[] MARBLE_VEIN = new int[]{-6515576, -7699850};
    static final int[] BRASS = new int[]{-997272, -7709156};
    static final int[] BRASS_DARK = new int[]{-4683206, -10600942};
    static final int[] IRON = new int[]{-8748918, -13354946};
    static final int[] GOLD_GLOW = new int[]{-8048, -14256};
    static final int[] SLOT = new int[]{-15460840, -16119028};

    static void sbox(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9, int var10
    ) {
        if (var2 > var5) {
            float var11 = var2;
            var2 = var5;
            var5 = var11;
        }

        if (var3 > var6) {
            float var14 = var3;
            var3 = var6;
            var6 = var14;
        }

        if (var4 > var7) {
            float var15 = var4;
            var4 = var7;
            var7 = var15;
        }

        PoseStack.Pose var16 = var0.last();
        int var12 = var8[0];
        int var13 = var8[1];
        quad(
            var16,
            var1,
            var2,
            var6,
            var7,
            var5,
            var6,
            var7,
            var5,
            var6,
            var4,
            var2,
            var6,
            var4,
            0.0F,
            1.0F,
            0.0F,
            var12,
            var12,
            var12,
            var12,
            1.0F,
            var9,
            var10
        );
        quad(
            var16,
            var1,
            var2,
            var3,
            var4,
            var5,
            var3,
            var4,
            var5,
            var3,
            var7,
            var2,
            var3,
            var7,
            0.0F,
            -1.0F,
            0.0F,
            var13,
            var13,
            var13,
            var13,
            0.55F,
            var9,
            var10
        );
        quad(
            var16,
            var1,
            var2,
            var6,
            var4,
            var5,
            var6,
            var4,
            var5,
            var3,
            var4,
            var2,
            var3,
            var4,
            0.0F,
            0.0F,
            -1.0F,
            var12,
            var12,
            var13,
            var13,
            0.9F,
            var9,
            var10
        );
        quad(
            var16,
            var1,
            var5,
            var6,
            var7,
            var2,
            var6,
            var7,
            var2,
            var3,
            var7,
            var5,
            var3,
            var7,
            0.0F,
            0.0F,
            1.0F,
            var12,
            var12,
            var13,
            var13,
            0.72F,
            var9,
            var10
        );
        quad(
            var16,
            var1,
            var2,
            var6,
            var7,
            var2,
            var6,
            var4,
            var2,
            var3,
            var4,
            var2,
            var3,
            var7,
            -1.0F,
            0.0F,
            0.0F,
            var12,
            var12,
            var13,
            var13,
            0.8F,
            var9,
            var10
        );
        quad(
            var16,
            var1,
            var5,
            var6,
            var4,
            var5,
            var6,
            var7,
            var5,
            var3,
            var7,
            var5,
            var3,
            var4,
            1.0F,
            0.0F,
            0.0F,
            var12,
            var12,
            var13,
            var13,
            0.8F,
            var9,
            var10
        );
    }

    static void cbox(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9, int var10
    ) {
        sbox(var0, var1, var2 - var5, var3 - var6, var4 - var7, var2 + var5, var3 + var6, var4 + var7, var8, var9, var10);
    }

    private static void quad(
        PoseStack.Pose var0,
        VertexConsumer var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        float var8,
        float var9,
        float var10,
        float var11,
        float var12,
        float var13,
        float var14,
        float var15,
        float var16,
        int var17,
        int var18,
        int var19,
        int var20,
        float var21,
        int var22,
        int var23
    ) {
        v(var0, var1, var2, var3, var4, var14, var15, var16, var17, var21, var22, var23);
        v(var0, var1, var5, var6, var7, var14, var15, var16, var18, var21, var22, var23);
        v(var0, var1, var8, var9, var10, var14, var15, var16, var19, var21, var22, var23);
        v(var0, var1, var11, var12, var13, var14, var15, var16, var20, var21, var22, var23);
    }

    private static void v(
        PoseStack.Pose var0,
        VertexConsumer var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        float var7,
        int var8,
        float var9,
        int var10,
        int var11
    ) {
        var1.addVertex(var0, var2, var3, var4)
            .setColor(
                (float)(var8 >> 16 & 0xFF) / 255.0F * var9,
                (float)(var8 >> 8 & 0xFF) / 255.0F * var9,
                (float)(var8 & 0xFF) / 255.0F * var9,
                (float)(var8 >>> 24 & 0xFF) / 255.0F
            )
            .setUv(0.0F, 0.0F)
            .setOverlay(var11)
            .setLight(var10)
            .setNormal(var0, var5, var6, var7);
    }

    static void rivet(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6) {
        cbox(var0, var1, var2, var3, var4, 0.018F, 0.018F, 0.012F, BRASS, var5, var6);
    }

    static void construction(PoseStack var0, VertexConsumer var1, float var2, float var3, int var4, float var5) {
        if (!(var3 < 0.0F)) {
            float var6 = 1.0F;
            if (var4 == 0) {
                if (var5 < 0.0F || var5 > 700.0F) {
                    return;
                }

                if (var5 > 600.0F) {
                    var6 = 1.0F - (var5 - 600.0F) / 100.0F;
                }
            }

            int var7 = (int)(208.0F * Mth.clamp(var6, 0.0F, 1.0F));
            if (var7 >= 4) {
                int var8 = var7 << 24 | 16767088;
                float var9 = 2.5F;
                float var10 = 0.03F;
                float var11 = 0.05F;
                byte var12 = 72;
                float var13 = Mth.clamp(var3, 0.0F, 1.0F);

                for (int var14 = 0; (float)var14 < (float)var12 * var13; var14++) {
                    float var15 = var2 - (float)var14 * (float) (Math.PI * 2) / (float)var12;
                    float var16 = var2 - Math.min((float)(var14 + 1) / (float)var12, var13) * (float) (Math.PI * 2);
                    flat(var0, var1, Mth.cos(var15) * var9, Mth.sin(var15) * var9, Mth.cos(var16) * var9, Mth.sin(var16) * var9, var10, var11, var8);
                }

                for (int var22 = 1; var22 <= 6 && var3 > (float)var22; var22++) {
                    float var23 = Math.min(1.0F, var3 - (float)var22);
                    float var24 = var2 - (float)(var22 - 1) * (float) Math.PI / 3.0F;
                    float var17 = var2 - (float)var22 * (float) Math.PI / 3.0F;
                    float var18 = Mth.cos(var24) * var9;
                    float var19 = Mth.sin(var24) * var9;
                    float var20 = Mth.cos(var17) * var9;
                    float var21 = Mth.sin(var17) * var9;
                    flat(var0, var1, var18, var19, var18 + (var20 - var18) * var23, var19 + (var21 - var19) * var23, var10 + 0.005F, var11 * 0.85F, var8);
                }
            }
        }
    }

    static void flat(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
        float var9 = var4 - var2;
        float var10 = var5 - var3;
        float var11 = Mth.sqrt(var9 * var9 + var10 * var10);
        if (!(var11 < 1.0E-4F)) {
            var0.pushPose();
            var0.translate(var2, var6, var3);
            var0.mulPose(Axis.YP.rotation((float)Math.atan2((double)(-var10), (double)var9)));
            ProcMesh.box(var0, var1, 0.0F, -0.004F, -var7, var11 + var7 * 0.5F, 0.004F, var7, var8, 15728880, NO);
            var0.popPose();
        }
    }

    static void pinModel(PoseStack var0, VertexConsumer var1, int var2, int var3) {
        cbox(var0, var1, 0.0F, 0.3F, 0.0F, 0.025F, 0.3F, 0.025F, BRASS, var2, var3);
        cbox(var0, var1, 0.0F, 0.62F, 0.0F, 0.05F, 0.04F, 0.05F, BRASS_DARK, var2, var3);
        cbox(var0, var1, 0.0F, 0.02F, 0.0F, 0.08F, 0.02F, 0.08F, IRON, var2, var3);
    }

    static void limb(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int[] var6, int var7, int var8) {
        var0.mulPose(Axis.XP.rotation(var2));
        sbox(var0, var1, -var4, -var3, -var5, var4, 0.0F, var5, var6, var7, var8);
    }

    static Vector3f at(PoseStack var0, Matrix4f var1) {
        Vector4f var2 = new Matrix4f(var1).mul(var0.last().pose()).transform(new Vector4f(0.0F, 0.0F, 0.0F, 1.0F));
        return new Vector3f(var2.x, var2.y, var2.z);
    }

    static int mix(int var0, int var1, float var2) {
        var2 = Mth.clamp(var2, 0.0F, 1.0F);
        int var3 = (int)Mth.lerp(var2, (float)(var0 >> 16 & 0xFF), (float)(var1 >> 16 & 0xFF));
        int var4 = (int)Mth.lerp(var2, (float)(var0 >> 8 & 0xFF), (float)(var1 >> 8 & 0xFF));
        int var5 = (int)Mth.lerp(var2, (float)(var0 & 0xFF), (float)(var1 & 0xFF));
        return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
    }

    static float smooth(float var0) {
        var0 = Mth.clamp(var0, 0.0F, 1.0F);
        return var0 * var0 * (3.0F - 2.0F * var0);
    }

    static void automaton(
        PoseStack var0,
        VertexConsumer var1,
        VertexConsumer var2,
        float var3,
        float var4,
        float var5,
        float var6,
        int var7,
        Matrix4f var8,
        Vec3 var9,
        MathMobRenderers.Pose var10,
        int var11,
        int var12
    ) {
        float var13 = var10.death();
        boolean var14 = var13 >= 0.0F;
        float var15 = var14 ? 0.0F : Mth.clamp(var5 * 2.5F, 0.0F, 1.0F);
        float var16 = var4 * 0.8F;
        float var17 = var14 ? Mth.clamp(1.0F - var13 / 12.0F, 0.0F, 1.0F) * (float)(var13 < 12.0F ? 1 : 0) : 0.0F;
        float var18 = var14 ? smooth((var13 - 6.0F) / 12.0F) : 0.0F;
        float var19 = var14 ? Mth.clamp((var13 - 18.0F) / 13.0F, 0.0F, 1.0F) : 0.0F;
        float var20 = var19 * var19 * 1.42F;
        float var21 = var14 && var13 > 31.0F && var13 < 35.0F ? 0.05F * Mth.sin((var13 - 31.0F) / 4.0F * (float) Math.PI) : 0.0F;
        float var22 = var14 ? smooth((var13 - 32.0F) / 8.0F) : 0.0F;
        float var23 = var14
            ? (var13 < 12.0F ? (Mth.sin(var13 * 3.1F + (float)var10.seed()) > -0.2F ? 1.0F : 0.25F) : Mth.clamp(1.0F - (var13 - 12.0F) / 14.0F, 0.0F, 1.0F))
            : 1.0F;
        float var24 = var10.rouse() * var23;
        int var25 = mix(mix(-15724528, GOLD_GLOW[0], var23), -53216, var24);
        int var26 = mix(mix(-15724528, GOLD_GLOW[1], var23), -49120, var24);
        float var27 = -0.06F * var15 * (1.0F - Mth.abs(Mth.cos(var16))) + (var14 ? 0.0F : 0.006F * Mth.sin(var3 * 0.07F));
        var0.translate(var17 * 0.025F * Mth.sin(var13 * 9.3F), var27 + var21, var17 * 0.02F * Mth.cos(var13 * 7.7F));
        var0.mulPose(Axis.ZP.rotation(0.035F * var15 * Mth.sin(var16) + var17 * 0.03F * Mth.sin(var13 * 11.0F)));
        Matrix4f var28 = new Matrix4f(var0.last().pose()).invert();
        Vector3f var29 = null;
        if (var9 != null && var8 != null) {
            Vector4f var30 = new Matrix4f(var28).mul(var8).transform(new Vector4f((float)var9.x, (float)var9.y, (float)var9.z, 1.0F));
            var29 = new Vector3f(var30.x, var30.y, var30.z);
        }

        float var53 = Mth.lerp(var18, 0.98F, 0.475F);
        float var31 = 0.5F * var18;
        float var32 = var53 - 0.45F * Mth.cos(var31);
        float var33 = -0.45F * Mth.sin(var31);

        for (byte var34 = -1; var34 <= 1; var34 += 2) {
            float var35 = var16 + (var34 > 0 ? 0.0F : (float) Math.PI);
            float var36 = var14 ? var31 : 0.5F * var15 * Mth.sin(var35);
            float var37 = var14 ? (float) (-Math.PI / 2) * var18 : var36 - 0.85F * var15 * Math.max(0.0F, Mth.cos(var35));
            float var38 = var53 - 0.45F * Mth.cos(var36);
            float var39 = -0.45F * Mth.sin(var36);
            var0.pushPose();
            fallAbout(var0, var32, var33, var20);
            var0.translate((float)var34 * 0.19F, var53, 0.0F);
            limb(var0, var1, var36, 0.45F, 0.125F, 0.135F, MARBLE, var11, var12);
            cbox(var0, var1, 0.0F, -0.22F, -0.137F, 0.08F, 0.006F, 0.004F, MARBLE_VEIN, var11, var12);
            var0.popPose();
            var0.pushPose();
            var0.translate((float)var34 * 0.19F, var38, var39);
            var0.mulPose(Axis.XP.rotation(var37));
            cbox(var0, var1, 0.0F, 0.0F, -0.02F, 0.135F, 0.075F, 0.145F, BRASS, var11, var12);
            rivet(var0, var1, (float)var34 * 0.06F, 0.0F, -0.168F, var11, var12);
            sbox(var0, var1, -0.11F, -0.43F, -0.12F, 0.11F, 0.0F, 0.12F, MARBLE_WARM, var11, var12);
            cbox(var0, var1, 0.0F, -0.38F, 0.0F, 0.115F, 0.04F, 0.125F, IRON, var11, var12);
            var0.translate(0.0F, -0.43F, 0.0F);
            var0.mulPose(Axis.XP.rotation(-var37));
            if (var14) {
                var0.mulPose(Axis.XP.rotation((float) (-Math.PI / 2) * var18));
            }

            sbox(var0, var1, -0.135F, -0.1F, -0.21F, 0.135F, 0.03F, 0.15F, IRON, var11, var12);
            sbox(var0, var1, -0.12F, -0.1F, -0.26F, 0.12F, -0.02F, -0.2F, BRASS_DARK, var11, var12);
            var0.popPose();
        }

        var0.pushPose();
        fallAbout(var0, var32, var33, var20);
        cbox(var0, var1, 0.0F, var53 + 0.05F, 0.0F, 0.32F, 0.075F, 0.18F, BRASS_DARK, var11, var12);

        for (int var54 = -2; var54 <= 2; var54++) {
            rivet(var0, var1, (float)var54 * 0.12F, var53 + 0.05F, -0.187F, var11, var12);
        }

        float var55 = var53 + 0.46F;
        cbox(var0, var1, 0.0F, var55 - 0.25F, 0.0F, 0.29F, 0.11F, 0.19F, MARBLE_WARM, var11, var12);
        cbox(var0, var1, 0.0F, var55 + 0.1F, 0.0F, 0.38F, 0.27F, 0.23F, MARBLE, var11, var12);

        for (byte var56 = -1; var56 <= 1; var56 += 2) {
            cbox(var0, var1, (float)var56 * 0.39F, var55 + 0.1F, 0.0F, 0.025F, 0.28F, 0.24F, BRASS, var11, var12);
            cbox(var0, var1, 0.0F, var55 + 0.1F + (float)var56 * 0.27F, -0.234F, 0.4F, 0.022F, 0.008F, BRASS, var11, var12);

            for (int var59 = -1; var59 <= 1; var59++) {
                rivet(var0, var1, (float)var56 * 0.39F, var55 + 0.1F + (float)var59 * 0.18F, -0.248F, var11, var12);
            }
        }

        for (byte var57 = -1; var57 <= 1; var57 += 2) {
            var0.pushPose();
            var0.translate((float)var57 * 0.26F, var55 + 0.09F, -0.24F);
            var0.mulPose(Axis.ZP.rotation((float)var57 * (0.09F + 0.28F * var24 + 0.035F * Mth.sin(var3 * 0.14F))));
            cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.055F, 0.16F, 0.024F, BRASS_DARK, var11, var12);
            cbox(var0, var1, 0.0F, 0.04F, -0.025F, 0.036F, 0.09F, 0.012F, BRASS, var11, var12);
            var0.popPose();
        }

        float var58 = -0.233F;
        float var60 = var55 + 0.16F;
        cbox(var0, var1, 0.0F, var60, var58 + 0.004F, 0.15F, 0.15F, 0.004F, SLOT, var11, var12);
        if (var24 > 0.05F) {
            cbox(
                var0,
                var2,
                0.0F,
                var60,
                var58 + 0.001F,
                0.14F,
                0.14F,
                0.002F,
                new int[]{mix(-15203324, -7331824, var24), mix(-15990270, -10481656, var24)},
                15728880,
                NO
            );
        }

        var0.pushPose();
        var0.translate(0.0F, var60, var58 - 0.004F);
        float var61 = var14
            ? Math.min(var13, 14.0F) * (0.05F + 0.4F * var10.rouse()) * (1.0F - var13 / 28.0F)
            : var3 * (0.05F + 0.4F * var10.rouse()) + var4 * 0.3F;
        var0.mulPose(Axis.ZP.rotation(var61));

        for (int var62 = 0; var62 < 10; var62++) {
            float var64 = (float)var62 * (float) (Math.PI * 2) / 10.0F;
            cbox(var0, var1, Mth.cos(var64) * 0.1F, Mth.sin(var64) * 0.1F, 0.0F, 0.025F, 0.025F, 0.012F, BRASS, var11, var12);
        }

        cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.078F, 0.078F, 0.01F, BRASS_DARK, var11, var12);
        cbox(var0, var2, 0.0F, 0.0F, -0.012F, 0.025F, 0.025F, 0.004F, new int[]{var26, var26}, 15728880, NO);
        var0.popPose();
        float var63 = 0.13F;
        float var65 = var55 - 0.23F;
        float var40 = var63 * Mth.sqrt(3.0F);
        int var41 = mix(-9808864, GOLD_GLOW[0], var23);

        for (int var42 = 0; var42 <= 10; var42++) {
            float var43 = (float)var42 / 10.0F;
            int[] var44 = new int[]{var41, var41};
            cbox(var0, var2, -var63 + 2.0F * var63 * var43, var65, var58 - 0.004F, 0.011F, 0.011F, 0.003F, var44, 15728880, NO);
            cbox(var0, var2, -var63 + var63 * var43, var65 + var40 * var43, var58 - 0.004F, 0.011F, 0.011F, 0.003F, var44, 15728880, NO);
            cbox(var0, var2, var63 - var63 * var43, var65 + var40 * var43, var58 - 0.004F, 0.011F, 0.011F, 0.003F, var44, 15728880, NO);
        }

        float var66 = var55 + 0.37F;
        if (var22 < 0.5F) {
            cbox(var0, var1, 0.0F, var66 + 0.04F, 0.0F, 0.09F, 0.05F, 0.09F, IRON, var11, var12);
        }

        var0.pushPose();
        var0.translate(0.0F, var66 + 0.24F, 0.0F);
        if (var22 > 0.0F) {
            var0.translate(0.18F * var22, 0.05F * Mth.sin(var22 * (float) Math.PI) - 0.1F * var22, -0.42F * var22);
            var0.mulPose(Axis.ZP.rotation(-1.6F * var22));
            var0.mulPose(Axis.XP.rotation(-0.6F * var22));
        }

        float var67 = 1.0F - var10.rouse();
        var0.mulPose(
            Axis.YP
                .rotation(-Mth.clamp(var10.headYaw(), -1.1F, 1.1F) * (float)(var14 ? 0 : 1) + 0.12F * Mth.sin(var3 * 0.03F) * var67 * (float)(var14 ? 0 : 1))
        );
        var0.mulPose(Axis.XP.rotation(-Mth.clamp(var10.headPitch(), -0.6F, 0.6F) * (float)(var14 ? 0 : 1)));
        var0.pushPose();
        var0.scale(0.04875F, 0.04875F, 0.04875F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var68 = new Rig14(var0, var1, var2, var1, var11, var12, var3, 0.0F, 0.0F);
        var68.opacity = 1.0F;
        var68.euclid(var25, (double)var24);
        var0.popPose();
        var0.popPose();
        float var45 = var55 + 0.32F;

        for (byte var46 = -1; var46 <= 1; var46 += 2) {
            cbox(var0, var1, (float)var46 * 0.47F, var45 + 0.02F, 0.0F, 0.125F, 0.095F, 0.155F, BRASS, var11, var12);
            rivet(var0, var1, (float)var46 * 0.47F, var45 + 0.04F, -0.168F, var11, var12);

            for (int var47 = -1; var47 <= 1; var47++) {
                cbox(var0, var1, (float)var46 * 0.47F, var45 + 0.117F, (float)var47 * 0.06F, 0.08F, 0.004F, 0.012F, SLOT, var11, var12);
                if (var24 > 0.05F) {
                    cbox(
                        var0,
                        var2,
                        (float)var46 * 0.47F,
                        var45 + 0.119F,
                        (float)var47 * 0.06F,
                        0.07F,
                        0.002F,
                        0.008F,
                        new int[]{mix(-14679036, -45024, var24), mix(-14679036, -45024, var24)},
                        15728880,
                        NO
                    );
                }
            }
        }

        boolean var69 = !var14 && (var7 == 2 || var7 == 3);
        float var70 = 0.45F * var15 * Mth.sin(var16);
        float var48 = var14 ? var18 * 0.2F + var19 * 1.1F : 0.0F;
        var0.pushPose();
        var0.translate(0.47F, var45 - 0.04F, 0.0F);
        limb(var0, var1, var14 ? var48 : (var69 ? 0.55F : -var70 * 0.8F + var6 * 2.2F + var10.rouse() * 0.25F), 0.33F, 0.085F, 0.09F, MARBLE_WARM, var11, var12);
        var0.translate(0.0F, -0.33F, 0.0F);
        cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.09F, 0.05F, 0.095F, BRASS, var11, var12);
        limb(var0, var1, var14 ? 0.1F : (var69 ? 0.35F : 0.3F + var6 * 0.8F + var10.rouse() * 0.5F), 0.3F, 0.08F, 0.085F, MARBLE, var11, var12);
        var0.translate(0.0F, -0.32F, 0.0F);
        cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.09F, 0.06F, 0.09F, IRON, var11, var12);
        sbox(var0, var1, -0.04F, -0.8F, -0.11F, 0.04F, 0.18F, -0.05F, MARBLE_WARM, var11, var12);
        int var49 = mix(-9808864, GOLD_GLOW[0], var23);

        for (int var50 = 0; var50 < 9; var50++) {
            sbox(
                var0, var2, -0.025F, -0.76F + (float)var50 * 0.1F, -0.114F, 0.025F, -0.75F + (float)var50 * 0.1F, -0.11F, new int[]{var49, var49}, 15728880, NO
            );
        }

        var0.popPose();
        boolean var71 = !var14 && var7 == 2 && var29 != null;
        boolean var51 = !var14 && var7 == 1;
        var0.pushPose();
        var0.translate(-0.47F, var45 - 0.04F, 0.0F);
        if (var71) {
            var0.mulPose(Axis.ZP.rotation(-0.75F));
        }

        limb(
            var0,
            var1,
            var14 ? var48 * 0.9F : (var51 ? 0.9F : (var71 ? 0.15F : var70 * 0.8F + var10.rouse() * 0.35F)),
            0.33F,
            0.085F,
            0.09F,
            MARBLE_WARM,
            var11,
            var12
        );
        var0.translate(0.0F, -0.33F, 0.0F);
        cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.09F, 0.05F, 0.095F, BRASS, var11, var12);
        limb(var0, var1, var14 ? 0.15F : (var51 ? 0.4F : (var71 ? 0.1F : 0.25F + var10.rouse() * 0.4F)), 0.3F, 0.08F, 0.085F, MARBLE, var11, var12);
        var0.translate(0.0F, -0.32F, 0.0F);
        cbox(var0, var1, 0.0F, 0.0F, 0.0F, 0.09F, 0.06F, 0.09F, IRON, var11, var12);
        Vector3f var52 = at(var0, var28);
        if (var7 == 0) {
            cbox(var0, var1, 0.0F, -0.2F, -0.06F, 0.022F, 0.28F, 0.022F, BRASS, var11, var12);
            cbox(var0, var1, 0.0F, 0.1F, -0.06F, 0.045F, 0.035F, 0.045F, BRASS_DARK, var11, var12);
        }

        var0.popPose();
        var0.popPose();
        if (var71) {
            TitanMobRenderers.seg(var0, var2, var52.x, var52.y, var52.z, var29.x, var29.y, var29.z, 0.012F, GOLD_GLOW[0], 15728880, NO);
        }
    }

    static void fallAbout(PoseStack var0, float var1, float var2, float var3) {
        if (var3 != 0.0F) {
            var0.translate(0.0F, var1, var2);
            var0.mulPose(Axis.XP.rotation(-var3));
            var0.translate(0.0F, -var1, -var2);
        }
    }

    private MathMobRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.6F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)var1.tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            float var10 = var1.walkAnimation.position(var3);
            float var11 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            Vec3 var12 = null;
            if (var1 instanceof EuclidsAutomaton var13) {
                double var14 = Mth.lerp((double)var3, var1.xo, var1.getX());
                double var16 = Mth.lerp((double)var3, var1.yo, var1.getY());
                double var18 = Mth.lerp((double)var3, var1.zo, var1.getZ());
                Vec3 var20 = var13.centre();
                var4.pushPose();
                var4.translate(var20.x - var14, var20.y - var16, var20.z - var18);
                MathMobRenderers.construction(
                    var4,
                    SafeBuffer.of(var5, RenderType.entityTranslucentEmissive(Skin14.get("euclids_automaton"))),
                    var13.start(),
                    var13.progress(),
                    var13.phase(),
                    var13.doneAge(var3)
                );
                if (var13.phase() != 0) {
                    MathMobRenderers.pinModel(var4, SafeBuffer.of(var5, RenderType.entitySolid(Skin14.get("euclids_automaton"))), var6, var9);
                    var12 = new Vec3(var20.x - var14, var20.y - var16 + 0.62, var20.z - var18);
                }

                var4.popPose();
            }

            VertexConsumer var21 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.get("euclids_automaton")));
            VertexConsumer var22 = SafeBuffer.of(var5, RenderType.eyes(Skin14.get("euclids_automaton")));
            Matrix4f var15 = new Matrix4f(var4.last().pose());
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            if (!(var1 instanceof EuclidsAutomaton) && !DeathAnim.apply(var4, var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                if (var1 instanceof EuclidsAutomaton var23) {
                    float var17 = Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot);
                    float var24 = Mth.rotLerp(var3, var1.yHeadRotO, var1.yHeadRot);
                    MathMobRenderers.Pose var19 = new MathMobRenderers.Pose(
                        var23.rouse(var3),
                        Mth.wrapDegrees(var24 - var17) * (float) (Math.PI / 180.0),
                        Mth.lerp(var3, var1.xRotO, var1.getXRot()) * (float) (Math.PI / 180.0),
                        var1.deathTime > 0 ? (float)var1.deathTime + var3 : -1.0F,
                        var1.getId()
                    );
                    MathMobRenderers.automaton(var4, var21, var22, var8, var10, var11, var1.getAttackAnim(var3), var23.phase(), var15, var12, var19, var6, var9);
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return Skin14.get("euclids_automaton");
        }
    }

    static record Pose(float rouse, float headYaw, float headPitch, float death, int seed) {
        static final MathMobRenderers.Pose CALM = new MathMobRenderers.Pose(0.0F, 0.0F, 0.0F, -1.0F, 0);
    }
}
