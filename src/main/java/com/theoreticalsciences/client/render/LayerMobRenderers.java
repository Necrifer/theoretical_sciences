// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import com.theoreticalsciences.math.LayerMobs.FourierWisp;
import com.theoreticalsciences.math.LayerMobs.ParadoxShade;
import com.theoreticalsciences.math.LayerMobs.Tessellate;
import java.util.Objects;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class LayerMobRenderers {
    private static final int FULL = 15728880;
    private static final int NO = OverlayTexture.NO_OVERLAY;
    static final int[] PALE = new int[]{-592658, -3619652};
    static final int[] DARK = new int[]{-14013904, -15987696};
    static final int[] TILE = new int[]{-10841920, -14665640};
    static final int[] TILE_EDGE = new int[]{-6233857, -11497280};
    static final int[] GLOW = new int[]{-5177376, -10428256};

    static void shade(
        PoseStack var0,
        VertexConsumer var1,
        VertexConsumer var2,
        VertexConsumer var3,
        float var4,
        float var5,
        float var6,
        boolean var7,
        float var8,
        int var9,
        int var10
    ) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var11 = new Rig14(var0, var7 ? var1 : var2, var3, var2, var9, var10, var4, var5, var6);
        var11.opacity = 1.0F;
        var11.shade(var7, (double)var8);
        var0.popPose();
    }

    static void tessellate(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, float var6, int var7, int var8) {
        var0.translate(0.0F, 0.55F * var6, 0.0F);
        var0.scale(var6, var6, var6);
        var0.mulPose(Axis.XP.rotation(var4 * 0.6F));
        var0.mulPose(Axis.YP.rotation(var3 * 0.02F));
        heptagon(var0, var1, var2, 0.34F, 0.08F, var7, var8);

        for (int var9 = 0; var9 < 7; var9++) {
            float var10 = (float)var9 * (float) (Math.PI * 2) / 7.0F;
            var0.pushPose();
            var0.mulPose(Axis.YP.rotation(var10));
            var0.translate(0.5F, 0.0F, 0.0F);
            var0.mulPose(Axis.ZP.rotation(0.9F + 0.08F * Mth.sin(var3 * 0.1F + (float)var9)));
            heptagon(var0, var1, var2, 0.22F, 0.06F, var7, var8);
            var0.popPose();
        }
    }

    static void heptagon(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Pose var7 = var0.last();

        for (int var8 = 0; var8 < 7; var8++) {
            float var9 = (float)var8 * (float) (Math.PI * 2) / 7.0F;
            float var10 = (float)(var8 + 1) * (float) (Math.PI * 2) / 7.0F;
            float var11 = Mth.cos(var9) * var3;
            float var12 = Mth.sin(var9) * var3;
            float var13 = Mth.cos(var10) * var3;
            float var14 = Mth.sin(var10) * var3;
            q(var7, var1, 0.0F, var4, 0.0F, var13, var4, var14, var11, var4, var12, 0.0F, var4, 0.0F, 0.0F, 1.0F, 0.0F, TILE[0], 1.0F, var5, var6);
            q(var7, var1, 0.0F, -var4, 0.0F, var11, -var4, var12, var13, -var4, var14, 0.0F, -var4, 0.0F, 0.0F, -1.0F, 0.0F, TILE[1], 0.6F, var5, var6);
            float var15 = Mth.cos((var9 + var10) / 2.0F);
            float var16 = Mth.sin((var9 + var10) / 2.0F);
            q(
                var7,
                var2,
                var11,
                var4,
                var12,
                var13,
                var4,
                var14,
                var13,
                -var4,
                var14,
                var11,
                -var4,
                var12,
                var15,
                0.0F,
                var16,
                TILE_EDGE[0],
                1.0F,
                15728880,
                NO
            );
        }
    }

    private static void q(
        Pose var0,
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
        float var18,
        int var19,
        int var20
    ) {
        float var21 = (float)(var17 >> 16 & 0xFF) / 255.0F * var18;
        float var22 = (float)(var17 >> 8 & 0xFF) / 255.0F * var18;
        float var23 = (float)(var17 & 0xFF) / 255.0F * var18;
        float var24 = (float)(var17 >>> 24 & 0xFF) / 255.0F;
        var1.addVertex(var0, var2, var3, var4)
            .setColor(var21, var22, var23, var24)
            .setUv(0.0F, 0.0F)
            .setOverlay(var20)
            .setLight(var19)
            .setNormal(var0, var14, var15, var16);
        var1.addVertex(var0, var5, var6, var7)
            .setColor(var21, var22, var23, var24)
            .setUv(0.0F, 0.0F)
            .setOverlay(var20)
            .setLight(var19)
            .setNormal(var0, var14, var15, var16);
        var1.addVertex(var0, var8, var9, var10)
            .setColor(var21, var22, var23, var24)
            .setUv(0.0F, 0.0F)
            .setOverlay(var20)
            .setLight(var19)
            .setNormal(var0, var14, var15, var16);
        var1.addVertex(var0, var11, var12, var13)
            .setColor(var21, var22, var23, var24)
            .setUv(0.0F, 0.0F)
            .setOverlay(var20)
            .setLight(var19)
            .setNormal(var0, var14, var15, var16);
    }

    static void wisp(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var5 = new Rig14(var0, var1, var2, var1, var4, OverlayTexture.NO_OVERLAY, var3, 0.0F, 0.0F);
        var5.opacity = 1.0F;
        var5.fourier();
        var0.popPose();
    }

    private LayerMobRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.4F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)((LivingEntity)var1).tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, ((LivingEntity)var1).hurtTime > 0);
            byte var12 = -1;
            switch (var7.hashCode()) {
                case 1347995550:
                    if (var7.equals("tessellate")) {
                        var12 = 0;
                    }
                default:
                    ResourceLocation var10 = switch (var12) {
                        case 0 -> QHEntityRenderers.WHITE;
                        default -> Skin14.mob(var7, "layermob");
                    };
                    VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entitySolid(var10));
                    VertexConsumer var21 = SafeBuffer.of(var5, RenderType.entityTranslucent(var10));
                    VertexConsumer var13 = SafeBuffer.of(var5, RenderType.eyes(var10));
                    float var14 = ((LivingEntity)var1).walkAnimation.position(var3);
                    float var15 = Math.min(1.0F, ((LivingEntity)var1).walkAnimation.speed(var3));
                    var4.pushPose();
                    var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, ((LivingEntity)var1).yBodyRotO, ((LivingEntity)var1).yBodyRot)));
                    if (!DeathAnim.apply(var4, (LivingEntity)var1, var3, var7)) {
                        var4.popPose();
                        super.render((T)var1, var2, var3, var4, var5, var6);
                    } else {
                        Objects.requireNonNull(var1);
                        switch (var1) {
                            case ParadoxShade var18:
                                LayerMobRenderers.shade(var4, var11, var21, var13, var8, var14, var15, var18.isTrue(), var18.flipping(var3), var6, var9);
                                break;
                            case Tessellate var19:
                                LayerMobRenderers.tessellate(var4, var11, var13, var8, var14, var15, var19.scale(), var6, var9);
                                break;
                            case FourierWisp var20:
                                LayerMobRenderers.wisp(var4, var21, var13, var8, var6);
                                break;
                            default:
                                break;
                        }

                        var4.popPose();
                        super.render((T)var1, var2, var3, var4, var5, var6);
                    }
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return QHEntityRenderers.WHITE;
        }
    }
}
