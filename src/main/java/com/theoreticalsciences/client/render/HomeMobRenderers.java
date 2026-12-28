// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.home.HomeMobs.ChoirSeraph;
import com.theoreticalsciences.home.HomeMobs.Dweller;
import com.theoreticalsciences.home.HomeMobs.HaloLamb;
import com.theoreticalsciences.home.HomeMobs.ThresholdWarden;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class HomeMobRenderers {
    private static final ResourceLocation WHITE = Skin14.base("homemob");
    private static final int FULL = 15728880;
    private static final Map<LivingEntity, Float> WAKE = new WeakHashMap<>();
    static boolean FAR = false;
    static final int WOOL = -2862;
    static final int WOOL_SH = -1320540;
    static final int WOOL_DEEP = -2572676;
    static final int FACE = -861776;
    static final int FACE_SH = -2508406;
    static final int HOOF = -4681654;
    static final int EYE = -14016488;
    static final int GOLD = -10128;
    static final int GOLD_HI = -3920;
    static final int EYE_WHITE = -12;
    static final int IRIS = -12809016;
    static final int IRIS_GOLD = -1531872;
    static final int PUPIL = -15724004;
    static final int LID = -7706064;
    static final int BRONZE = -2581936;
    static final int BRONZE_SH = -5214160;
    static final int BRONZE_DEEP = -7712224;
    static final int BRONZE_HI = -12150;
    static final int MAN = -995160;
    static final int MAN_SH = -2576248;
    static final int LION = -2054072;
    static final int LION_MANE = -4687832;
    static final int OX = -7710150;
    static final int OX_SH = -9813976;
    static final int HORN = -725800;
    static final int EAGLE = -461588;
    static final int EAGLE_SH = -8758726;
    static final int BEAK = -1003488;
    static final int FEATHER = -1;
    static final int FEATHER_MID = -726832;
    static final int FEATHER_IN = -2045800;
    static final int FIRE_CORE = -16;
    static final int FIRE_HI = -3920;
    static final int FIRE = -14256;
    static final int FIRE_MID = -26064;
    static final int FIRE_DEEP = -1548264;
    static final int GEM = -6498049;
    static final int RAY_TOP = -1182977;
    static final int RAY_MID = -2958092;
    static final int RAY_DEEP = -4930844;
    static final int RAY_BELLY = -1;
    static final int RAY_SPOT = -5720;
    static final int[] SASH = new int[]{-2580416, -9398056, -3639152, -8341360};
    static final int D_FACE = -3368;
    static final int D_FACE_SH = -993104;
    static final int D_ROBE = -264212;
    static final int D_ROBE_SH = -1910074;
    static final int D_ROBE_DEEP = -3621210;
    static final int D_EYE = -10861536;
    static final int TOPAZ = -999344;
    static final int TOPAZ_SH = -3633112;
    static final int TOPAZ_DEEP = -6657512;
    static final int TOPAZ_HI = -5728;
    static final int DULL = -5201808;
    static final int DULL_SH = -7701420;
    static final int DULL_DEEP = -9806272;
    private static final Map<LivingEntity, float[]> SPIN = new WeakHashMap<>();

    static void box(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
        ProcMesh.box(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    static void two(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
    ) {
        float var12 = var3 + (var6 - var3) * 0.35F;
        box(var0, var1, var2, var3, var4, var5, var12, var7, var9, var10, var11);
        box(var0, var1, var2, var12, var4, var5, var6, var7, var8, var10, var11);
    }

    static void rtwo(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
    ) {
        float var12 = var3 + (var6 - var3) * 0.35F;
        rbox(var0, var1, var2, var3, var4, var5, var12, var7, var9, var10, var11);
        rbox(var0, var1, var2, var12, var4, var5, var6, var7, var8, var10, var11);
    }

    static void halo(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6) {
        box(var0, var1, -var3, var2, -var3, var3, var2 + var4, -var3 + var4, var5, 15728880, var6);
        box(var0, var1, -var3, var2, var3 - var4, var3, var2 + var4, var3, var5, 15728880, var6);
        box(var0, var1, -var3, var2, -var3 + var4, -var3 + var4, var2 + var4, var3 - var4, var5, 15728880, var6);
        box(var0, var1, var3 - var4, var2, -var3 + var4, var3, var2 + var4, var3 - var4, var5, 15728880, var6);
    }

    static int shade(int var0, float var1) {
        int var2 = Math.min(255, (int)((float)(var0 >> 16 & 0xFF) * var1));
        int var3 = Math.min(255, (int)((float)(var0 >> 8 & 0xFF) * var1));
        int var4 = Math.min(255, (int)((float)(var0 & 0xFF) * var1));
        return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
    }

    static void rbox(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
        float var11 = Math.min(var2, var5);
        float var12 = Math.max(var2, var5);
        float var13 = Math.min(var4, var7);
        float var14 = Math.max(var4, var7);
        float var15 = Math.min(var12 - var11, var14 - var13) * 0.2F;
        box(var0, var1, var11 + var15, var3, var13, var12 - var15, var6, var14, var8, var9, var10);
        box(var0, var1, var11, var3, var13 + var15, var12, var6, var14 - var15, var8, var9, var10);
    }

    static void ball(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
        float var9 = var5 * 0.62F;
        box(var0, var1, var2 - var9, var3 - var5, var4 - var9, var2 + var9, var3 + var5, var4 + var9, shade(var6, 1.05F), var7, var8);
        box(var0, var1, var2 - var5, var3 - var9, var4 - var9, var2 + var5, var3 + var9, var4 + var9, var6, var7, var8);
        box(var0, var1, var2 - var9, var3 - var9, var4 - var5, var2 + var9, var3 + var9, var4 + var5, var6, var7, var8);
        float var10 = var5 * 0.85F;
        box(var0, var1, var2 - var10, var3 - var10, var4 - var10, var2 + var10, var3 + var10, var4 + var10, shade(var6, 0.92F), var7, var8);
    }

    static void feather(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6, int var7) {
        if (FAR) {
            box(var0, var1, -var3 * 0.45F, -var2 * 0.9F, -var4, var3 * 0.45F, 0.0F, var4, var5, var6, var7);
        } else {
            box(var0, var1, -var3 * 0.5F, -var2 * 0.5F, -var4, var3 * 0.5F, 0.0F, var4, var5, var6, var7);
            box(var0, var1, -var3 * 0.4F, -var2 * 0.82F, -var4 * 0.8F, var3 * 0.4F, -var2 * 0.5F, var4 * 0.8F, shade(var5, 1.04F), var6, var7);
            box(var0, var1, -var3 * 0.22F, -var2, -var4 * 0.6F, var3 * 0.22F, -var2 * 0.82F, var4 * 0.6F, shade(var5, 1.08F), var6, var7);
            box(var0, var1, -var3 * 0.07F, -var2 * 0.92F, -var4 * 1.3F, var3 * 0.07F, 0.0F, var4 * 1.3F, shade(var5, 0.86F), var6, var7);
        }
    }

    static float wingTh(float var0) {
        return 0.035F + var0 * 0.022F;
    }

    static void wing(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10, int var11
    ) {
        float var12 = wingTh(var3);
        var0.pushPose();
        var0.mulPose(Axis.ZP.rotation(var2 * var5));
        float var13 = var3 * 0.4F;
        rbox(var0, var1, 0.0F, -0.05F, -var12, var2 * var13, 0.06F, var12, shade(var7, 1.06F), var10, var11);
        box(var0, var1, 0.0F, -var4 * 0.3F, -var12 * 0.8F, var2 * var13, -0.04F, var12 * 0.8F, var7, var10, var11);
        box(var0, var1, var2 * 0.02F, -var4 * 0.5F, -var12 * 0.6F, var2 * var13 * 0.96F, -var4 * 0.28F, var12 * 0.6F, shade(var7, 0.95F), var10, var11);
        int var14 = FAR ? 2 : 4;

        for (int var15 = 0; var15 < var14; var15++) {
            var0.pushPose();
            var0.translate(var2 * var13 * ((float)var15 + 0.5F) / (float)var14, -var4 * 0.42F, (float)(var15 % 2 == 0 ? 1 : -1) * var12 * 0.15F);
            var0.mulPose(Axis.XP.rotation((float)(var15 % 2 == 0 ? 1 : -1) * 0.07F));
            var0.mulPose(Axis.ZP.rotation(var2 * 0.06F * (float)var15));
            feather(var0, var1, var4 * (0.5F + 0.04F * (float)var15), var13 / (float)var14 * 1.25F, var12 * 0.42F, var8, var10, var11);
            var0.popPose();
        }

        var0.translate(var2 * var13, 0.0F, 0.0F);
        var0.mulPose(Axis.ZP.rotation(var2 * var6));
        var0.mulPose(Axis.YP.rotation(var2 * 0.18F));
        float var19 = var3 * 0.35F;
        rbox(var0, var1, 0.0F, -0.04F, -var12 * 0.8F, var2 * var19, 0.05F, var12 * 0.8F, shade(var8, 1.08F), var10, var11);
        box(var0, var1, 0.0F, -var4 * 0.32F, -var12 * 0.65F, var2 * var19, -0.03F, var12 * 0.65F, var8, var10, var11);
        int var16 = FAR ? 2 : 4;

        for (int var17 = 0; var17 < var16; var17++) {
            var0.pushPose();
            var0.translate(var2 * var19 * ((float)var17 + 0.5F) / (float)var16, -var4 * 0.25F, (float)(var17 % 2 == 0 ? -1 : 1) * var12 * 0.15F);
            var0.mulPose(Axis.XP.rotation((float)(var17 % 2 == 0 ? -1 : 1) * 0.07F));
            var0.mulPose(Axis.ZP.rotation(var2 * (0.1F + 0.07F * (float)var17)));
            feather(var0, var1, var4 * (0.6F + 0.06F * (float)var17), var19 / (float)var16 * 1.3F, var12 * 0.36F, shade(var8, 1.03F), var10, var11);
            var0.popPose();
        }

        var0.translate(var2 * var19, 0.0F, 0.0F);
        var0.mulPose(Axis.ZP.rotation(var2 * var6 * 0.7F));
        var0.mulPose(Axis.YP.rotation(var2 * 0.12F));
        rbox(var0, var1, 0.0F, -0.035F, -var12 * 0.6F, var2 * var3 * 0.12F, 0.04F, var12 * 0.6F, shade(var9, 0.94F), var10, var11);
        int var20 = FAR ? 3 : 5;

        for (int var18 = 0; var18 < var20; var18++) {
            var0.pushPose();
            var0.translate(var2 * var3 * 0.025F * (float)var18, 0.0F, -var12 * 0.12F * (float)var18);
            var0.mulPose(Axis.ZP.rotation(var2 * (0.35F + 0.2F * (float)var18)));
            var0.mulPose(Axis.YP.rotation(var2 * 0.06F * (float)var18));
            feather(var0, var1, var4 * (0.75F + 0.08F * (float)var18), var3 * 0.085F, var12 * 0.32F, var18 % 2 == 0 ? var9 : shade(var9, 0.95F), var10, var11);
            var0.popPose();
        }

        var0.popPose();
    }

    static void lamb(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, float var7, float var8, int var9, int var10
    ) {
        Rig11.HomeMob_lamb(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    static void eye(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, boolean var7, int var8, int var9) {
        float var10 = var5 * 0.4F;
        if (!var7) {
            box(
                var0,
                var1,
                var2 - var5 * 1.1F,
                var3 - var5 * 0.7F,
                var4,
                var2 + var5 * 1.1F,
                var3 + var5 * 0.7F,
                var4 + var10 * 0.6F,
                shade(-7706064, 0.9F),
                var8,
                var9
            );
            box(
                var0,
                var1,
                var2 - var5 * 0.9F,
                var3 - var5 * 0.5F,
                var4 + var10 * 0.6F,
                var2 + var5 * 0.9F,
                var3 + var5 * 0.5F,
                var4 + var10,
                -7706064,
                var8,
                var9
            );
            box(var0, var1, var2 - var5, var3 - var5 * 0.08F, var4 + var10, var2 + var5, var3 + var5 * 0.08F, var4 + var10 * 1.15F, -12965356, var8, var9);
        } else if (FAR) {
            box(var0, var1, var2 - var5, var3 - var5 * 0.6F, var4, var2 + var5, var3 + var5 * 0.6F, var4 + var10, -12, 15728880, var9);
            box(
                var0,
                var1,
                var2 - var5 * 0.45F,
                var3 - var5 * 0.45F,
                var4 + var10,
                var2 + var5 * 0.45F,
                var3 + var5 * 0.45F,
                var4 + var10 * 1.4F,
                var6,
                15728880,
                var9
            );
        } else {
            box(
                var0,
                var1,
                var2 - var5 * 1.15F,
                var3 - var5 * 0.78F,
                var4,
                var2 + var5 * 1.15F,
                var3 + var5 * 0.78F,
                var4 + var10 * 0.45F,
                -7706064,
                var8,
                var9
            );
            box(var0, var1, var2 - var5, var3 - var5 * 0.6F, var4 + var10 * 0.2F, var2 + var5, var3 + var5 * 0.6F, var4 + var10, -12, 15728880, var9);
            box(
                var0,
                var1,
                var2 - var5 * 0.75F,
                var3 - var5 * 0.45F,
                var4 + var10,
                var2 + var5 * 0.75F,
                var3 + var5 * 0.45F,
                var4 + var10 * 1.2F,
                -12,
                15728880,
                var9
            );
            box(
                var0,
                var1,
                var2 - var5 * 0.48F,
                var3 - var5 * 0.5F,
                var4 + var10 * 0.95F,
                var2 + var5 * 0.48F,
                var3 + var5 * 0.5F,
                var4 + var10 * 1.45F,
                var6,
                15728880,
                var9
            );
            box(
                var0,
                var1,
                var2 - var5 * 0.2F,
                var3 - var5 * 0.3F,
                var4 + var10 * 1.45F,
                var2 + var5 * 0.2F,
                var3 + var5 * 0.3F,
                var4 + var10 * 1.62F,
                -15724004,
                var8,
                var9
            );
            box(
                var0,
                var1,
                var2 - var5 * 0.4F,
                var3 + var5 * 0.16F,
                var4 + var10 * 1.45F,
                var2 - var5 * 0.24F,
                var3 + var5 * 0.32F,
                var4 + var10 * 1.66F,
                -1,
                15728880,
                var9
            );
        }
    }

    static void eyedWing(
        PoseStack var0,
        VertexConsumer var1,
        float var2,
        float var3,
        float var4,
        float var5,
        float var6,
        int var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int var13
    ) {
        wing(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var12, var13);
        float var14 = wingTh(var3) * 0.8F;
        var0.pushPose();
        var0.mulPose(Axis.ZP.rotation(var2 * var5));

        for (int var15 = 0; var15 < var11; var15++) {
            float var16 = var2 * var3 * (0.07F + 0.29F * (float)var15 / (float)Math.max(1, var11 - 1));
            float var17 = -var4 * (0.17F + (float)(var15 % 2) * 0.12F);
            eye(var0, var1, var16, var17, var14, var3 * 0.036F, var10, true, var12, var13);
            var0.pushPose();
            var0.mulPose(Axis.YP.rotation((float) Math.PI));
            eye(var0, var1, -var16, var17, var14, var3 * 0.036F, var10, true, var12, var13);
            var0.popPose();
        }

        var0.popPose();
    }

    static void cherub(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, float var5, float var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var1, var1, var2, var7, var8, var3, 0.0F, 0.0F);
        var9.opacity = 1.0F;
        var9.cherub((double)var5, (double)var6);
        var0.popPose();
    }

    static void seraph(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, float var5, float var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var1, var1, var2, var7, var8, var3, 0.0F, 0.0F);
        var9.opacity = 1.0F;
        var9.seraph((double)((float)var4 - var5), (double)var6);
        var0.popPose();
    }

    static void ray(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11.HomeMob_ray(var0, var1, var2, var3, var4, var5, var6);
    }

    static void dweller(
        PoseStack var0,
        VertexConsumer var1,
        VertexConsumer var2,
        float var3,
        float var4,
        float var5,
        int var6,
        int var7,
        float var8,
        int var9,
        float var10,
        float var11,
        int var12,
        int var13
    ) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var14 = new Rig14(var0, var1, var1, var2, var12, var13, var3, var4, var5);
        var14.opacity = 1.0F;
        var14.dweller((double)((float)var6 - var8), (double)((float)var7 - var8), var9, (double)var10, (double)var11);
        var0.popPose();
    }

    static void wheel(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6, int var7, boolean var8, int var9, int var10) {
        byte var11 = 24;
        float var12 = var2 * Mth.sin((float) Math.PI / (float)var11) * 1.06F;

        for (int var13 = 0; var13 < var11; var13++) {
            var0.pushPose();
            var0.mulPose(Axis.ZP.rotation((float)var13 * (float) (Math.PI * 2) / (float)var11));
            int var14 = var13 % 2 == 0 ? var5 : var6;
            box(var0, var1, -var12, var2 - var4, -var3, var12, var2 - var4 * 0.15F, var3, var14, var9, var10);
            box(var0, var1, -var12, var2 - var4 * 0.15F, -var3 * 0.6F, var12, var2, var3 * 0.6F, shade(var14, 1.12F), var9, var10);
            box(var0, var1, -var12, var2 - var4 * 1.12F, -var3 * 0.7F, var12, var2 - var4, var3 * 0.7F, shade(var14, 0.8F), var9, var10);
            if (var13 % 3 == 0) {
                eye(var0, var1, 0.0F, var2 - var4 * 0.55F, var3, var4 * 0.36F, var7, var8, var9, var10);
                var0.pushPose();
                var0.mulPose(Axis.YP.rotation((float) Math.PI));
                eye(var0, var1, 0.0F, var2 - var4 * 0.55F, var3, var4 * 0.36F, var7, var8, var9, var10);
                var0.popPose();
            } else if (var13 % 3 == 1) {
                var0.pushPose();
                var0.translate(0.0F, var2, 0.0F);
                var0.mulPose(Axis.XP.rotation((float) (-Math.PI / 2)));
                eye(var0, var1, 0.0F, 0.0F, 0.0F, var3 * 0.5F, var7, var8, var9, var10);
                var0.popPose();
            }

            var0.popPose();
        }
    }

    static void warden(
        PoseStack var0,
        VertexConsumer var1,
        VertexConsumer var2,
        float var3,
        float var4,
        float var5,
        float var6,
        int var7,
        float var8,
        float var9,
        int var10,
        int var11
    ) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var12 = new Rig14(var0, var1, var1, var2, var10, var11, var3, var4, var5);
        var12.opacity = 1.0F;
        var12.warden((double)var6, (double)((float)var7 - var8));
        var0.popPose();
    }

    private HomeMobRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.4F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)var1.tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.mob(var7, "homemob")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(Skin14.mob(var7, "homemob")));
            float var12 = var1.walkAnimation.position(var3);
            float var13 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            float var14 = Mth.lerp(var3, var1.xRotO, var1.getXRot());
            float var15 = Mth.wrapDegrees(Mth.rotLerp(var3, var1.yHeadRotO, var1.yHeadRot) - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot));
            HomeMobRenderers.FAR = this.entityRenderDispatcher.distanceToSqr(var1) > 576.0;
            var4.pushPose();
            if (!var7.equals("threshold_warden")) {
                var4.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            }

            if (!DeathAnim.apply(var4, var1, var3, var7)) {
                HomeMobRenderers.FAR = false;
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                switch (var7) {
                    case "halo_lamb":
                        HomeMobRenderers.lamb(
                            var4, var10, var11, var8, var12, var13, var1 instanceof HaloLamb var25 ? var25.grazeAnim : 0, var3, var15, var6, var9
                        );
                        break;
                    case "cherub":
                        HomeMobRenderers.cherub(var4, var10, var11, var8, var1.getId(), var15, var14, var6, var9);
                        break;
                    case "choir_seraph":
                        HomeMobRenderers.seraph(var4, var10, var11, var8, var1 instanceof ChoirSeraph var24 ? var24.singAnim : 0, var3, var15, var6, var9);
                        break;
                    case "cloud_ray":
                        HomeMobRenderers.ray(var4, var10, var11, var8, var1.getId(), var6, var9);
                        break;
                    case "dweller":
                        HomeMobRenderers.dweller(
                            var4,
                            var10,
                            var11,
                            var8,
                            var12,
                            var13,
                            var1 instanceof Dweller var22 ? var22.bowAnim : 0,
                            var1 instanceof Dweller var23 ? var23.workAnim : 0,
                            var3,
                            var1.getId(),
                            var15,
                            var14,
                            var6,
                            var9
                        );
                        break;
                    case "threshold_warden":
                        boolean var10000;
                        label90: {
                            if (var1 instanceof ThresholdWarden var19 && var19.awake()) {
                                var10000 = true;
                                break label90;
                            }

                            var10000 = false;
                        }

                        boolean var18 = var10000;
                        float var26 = HomeMobRenderers.WAKE.getOrDefault(var1, var18 ? 1.0F : 0.0F);
                        var26 = Mth.clamp(var26 + (var18 ? 0.04F : -0.03F), 0.0F, 1.0F);
                        HomeMobRenderers.WAKE.put(var1, var26);
                        float[] var20 = HomeMobRenderers.SPIN.computeIfAbsent(var1, var1x -> new float[]{var8, 0.0F});
                        var20[1] += Math.max(0.0F, Math.min(2.0F, var8 - var20[0])) * var26;
                        var20[0] = var8;
                        HomeMobRenderers.warden(
                            var4,
                            var10,
                            var11,
                            var20[1],
                            var12,
                            var13,
                            var26,
                            var1 instanceof ThresholdWarden var21 ? var21.strikeAnim : 0,
                            var3,
                            var15,
                            var6,
                            var9
                        );
                }

                HomeMobRenderers.FAR = false;
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return HomeMobRenderers.WHITE;
        }
    }
}
