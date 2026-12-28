// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.deeptime.RevivedMobs.Mammoth;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class DeepTimeRenderers {
    private static final ResourceLocation WHITE = TheoreticalSciences.id("textures/entity/deeptime.png");
    static final int FUR = -9812696;
    static final int FUR_DARK = -11915752;
    static final int FUR_DEEP = -13426673;
    static final int FUR_LIGHT = -8038342;
    static final int FUR_TIP = -6262712;
    static final int FUR_RED = -8762846;
    static final int HIDE = -12965344;
    static final int HIDE_DARK = -14411760;
    static final int NAIL = -4675448;
    static final int IVORY = -1384510;
    static final int IVORY_MID = -2306130;
    static final int IVORY_TIP = -4017010;
    static final int EYE_DARK = -15463416;
    static final int M_EYE_SHINE = -10862544;
    private static final int[] SHAG = new int[]{-11915752, -9812696, -8762846, -13426673, -8038342, -9812696, -11915752, -8762846};
    static final int THORAX = -13739462;
    static final int THORAX_DARK = -14927322;
    static final int THORAX_SHINE = -11629990;
    static final int STRIPE = -3624896;
    static final int SEG_A = -14729377;
    static final int SEG_B = -12944760;
    static final int SEG_JOINT = -15853018;
    static final int SEG_SPOT = -7679784;
    static final int EYE = -13993376;
    static final int EYE_DEEP = -15185350;
    static final int EYE_SHINE = -6229808;
    static final int FACE = -4677552;
    static final int LEG = -15722480;
    static final int LEG_SPINE = -13090768;
    static final int WING = 1356392688;
    static final int WING_BASE = 1892196448;
    static final int VEIN = -1606397856;
    static final int VEIN_LIGHT = 1886420104;
    static final int STIGMA = -802152416;

    static void box(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
        ProcMesh.box(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
    }

    static void fur(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
    ) {
        float var12 = var3 + (var6 - var3) * 0.35F;
        box(var0, var1, var2, var3, var4, var5, var12, var7, var9, var10, var11);
        box(var0, var1, var2, var12, var4, var5, var6, var7, var8, var10, var11);
    }

    static void curtain(
        PoseStack var0,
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
        int var11,
        int var12
    ) {
        int var13 = Math.max(3, Math.round((var5 - var4) / 0.16F));
        float var14 = (var5 - var4) / (float)var13;

        for (int var15 = 0; var15 < var13; var15++) {
            float var16 = (float)((Math.sin((double)var15 * 2.7) * 0.5 + 0.5) * (double)(var8 - var7)) + var7;
            float var17 = Mth.sin(var9 * 0.12F + (float)var15) * 0.02F * (0.3F + var10);
            float var18 = var4 + (float)var15 * var14;
            int var19 = SHAG[var15 % SHAG.length];
            box(var0, var1, var2, var16, var18, var2 + var3 * 0.09F, var6, var18 + var14 * 1.05F, var19, var11, var12);
            box(
                var0,
                var1,
                var2 + var3 * 0.02F + var17,
                var16 - 0.09F,
                var18 + var14 * 0.2F,
                var2 + var3 * 0.08F + var17,
                var16 + 0.01F,
                var18 + var14 * 0.8F,
                var15 % 3 == 0 ? -6262712 : -13426673,
                var11,
                var12
            );
        }
    }

    static void mammoth(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, float var6, int var7, int var8) {
        Rig11.DeepTime_mammoth(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static void meganeura(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11.DeepTime_meganeura(var0, var1, var2, var3, var4, var5, var6);
    }

    private DeepTimeRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.5F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)var1.tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(DeepTimeRenderers.WHITE));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(DeepTimeRenderers.WHITE));
            float var12 = var1.walkAnimation.position(var3);
            float var13 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            if (!DeathAnim.apply(var4, var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                switch (var7) {
                    case "mammoth":
                        DeepTimeRenderers.mammoth(var4, var10, var8, var12, var13, var1 instanceof Mammoth var16 ? var16.grazeAnim : 0, var3, var6, var9);
                        break;
                    case "meganeura":
                        DeepTimeRenderers.meganeura(var4, var10, var11, var8, var1.getId(), var6, var9);
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return DeepTimeRenderers.WHITE;
        }
    }
}
