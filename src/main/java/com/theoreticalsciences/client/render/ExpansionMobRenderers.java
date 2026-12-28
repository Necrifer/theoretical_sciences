// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class ExpansionMobRenderers {
    private static final ResourceLocation WHITE = Skin14.base("expansionmob");
    private static final int FULL = 15728880;

    static void cube(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
        ProcMesh.box(var0, var1, var2 - var5, var3 - var5, var4 - var5, var2 + var5, var3 + var5, var4 + var5, var6, var7, var8);
    }

    static void virtualPair(PoseStack var0, VertexConsumer var1, float var2) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var3 = new Rig14(var0, var1, var1, var1, 15728880, OverlayTexture.NO_OVERLAY, var2, 0.0F, 0.0F);
        var3.opacity = 1.0F;
        var3.virtualPair();
        var0.popPose();
    }

    static void hypercube(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        var0.translate(0.0F, 0.5F + Mth.sin(var3 * 0.08F) * 0.1F, 0.0F);
        float[][] var6 = Tesseract4D.project(var3 * 0.02F, 2.6F);
        float var7 = 0.38F;

        for (int[] var11 : Tesseract4D.EDGES) {
            float[] var12 = var6[var11[0]];
            float[] var13 = var6[var11[1]];
            BulkCreatureRenderers.Strider.limb(
                var0, var1, var12[0] * var7, var12[1] * var7, var12[2] * var7, var13[0] * var7, var13[1] * var7, var13[2] * var7, 0.018F, -13615008, var4, var5
            );
        }

        for (float[] var17 : var6) {
            cube(
                var0,
                var2,
                var17[0] * var7,
                var17[1] * var7,
                var17[2] * var7,
                0.035F,
                var17[3] > 0.0F ? -32544 : -10428161,
                15728880,
                OverlayTexture.NO_OVERLAY
            );
        }
    }

    static void moth(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11.ExpansionMob_moth(var0, var1, var2, var3, var4, var5);
    }

    static void mite(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, float var5, float var6, int var7, int var8) {
        Rig11.ExpansionMob_mite(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static void annihilator(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, int var5, int var6) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var7 = new Rig14(var0, var1, var3, var2, var5, var6, var4, 0.0F, 0.0F);
        var7.opacity = 1.0F;
        var7.annihilator();
        var0.popPose();
    }

    static void skitterer(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11.ExpansionMob_skitterer(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    static void wisp(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var4 = new Rig14(var0, var1, var2, var1, 15728880, OverlayTexture.NO_OVERLAY, var3, 0.0F, 0.0F);
        var4.opacity = 1.0F;
        var4.anti();
        var0.popPose();
    }

    static void jelly(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11.ExpansionMob_jelly(var0, var1, var2, var3, var4, var5);
    }

    static void horror(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var6 = new Rig14(var0, var1, var2, var1, var4, var5, var3, 0.0F, 0.0F);
        var6.opacity = 1.0F;
        var6.horror();
        var0.popPose();
    }

    static void hound(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11.ExpansionMob_hound(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    static void bellhop(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11.ExpansionMob_bellhop(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    private ExpansionMobRenderers() {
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
            byte var12 = -1;
            switch (var7.hashCode()) {
                case 237027448:
                    if (var7.equals("hypercube_drifter")) {
                        var12 = 0;
                    }
                default:
                    ResourceLocation var10 = switch (var12) {
                        case 0 -> ExpansionMobRenderers.WHITE;
                        default -> Skin14.mob(var7, "expansionmob");
                    };
                    VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entitySolid(var10));
                    VertexConsumer var18 = SafeBuffer.of(var5, RenderType.entityTranslucent(var10));
                    VertexConsumer var13 = SafeBuffer.of(var5, RenderType.eyes(var10));
                    float var14 = var1.walkAnimation.position(var3);
                    float var15 = Math.min(1.0F, var1.walkAnimation.speed(var3));
                    var4.pushPose();
                    var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
                    if (!DeathAnim.apply(var4, var1, var3, var7)) {
                        var4.popPose();
                        super.render((T)var1, var2, var3, var4, var5, var6);
                    } else {
                        switch (var7) {
                            case "virtual_pair":
                                ExpansionMobRenderers.virtualPair(var4, var13, var8);
                                break;
                            case "hypercube_drifter":
                                ExpansionMobRenderers.hypercube(var4, var11, var13, var8, var6, var9);
                                break;
                            case "photon_moth":
                                ExpansionMobRenderers.moth(var4, var18, var13, var8, var6, var9);
                                break;
                            case "planck_mite":
                                ExpansionMobRenderers.mite(var4, var11, var18, var13, var8, var14, var15, var6, var9);
                                break;
                            case "vacuum_drifter":
                                ExpansionMobRenderers.jelly(var4, var18, var13, var8, var6, var9);
                                break;
                            case "tidal_horror":
                                ExpansionMobRenderers.horror(var4, var11, var13, var8, var6, var9);
                                break;
                            case "ordinal_hound":
                                ExpansionMobRenderers.hound(var4, var11, var13, var8, var14, var15, var6, var9);
                                break;
                            case "hilbert_bellhop":
                                ExpansionMobRenderers.bellhop(var4, var11, var13, var8, var14, var15, var6, var9);
                                break;
                            case "annihilator":
                                ExpansionMobRenderers.annihilator(var4, var11, var18, var13, var8, var6, var9);
                                break;
                            case "positronium_skitterer":
                                ExpansionMobRenderers.skitterer(var4, var11, var13, var8, var14, var15, var6, var9);
                                break;
                            case "antihydrogen_wisp":
                                ExpansionMobRenderers.wisp(var4, var18, var13, var8);
                        }

                        var4.popPose();
                        super.render((T)var1, var2, var3, var4, var5, var6);
                    }
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return ExpansionMobRenderers.WHITE;
        }
    }
}
