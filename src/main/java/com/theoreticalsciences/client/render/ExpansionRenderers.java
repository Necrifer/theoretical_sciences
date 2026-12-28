// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import com.theoreticalsciences.client.ClientHooks;
import com.theoreticalsciences.entity.AxiomSentinel;
import com.theoreticalsciences.entity.FractalWyrm;
import com.theoreticalsciences.transcend.HyperobjectEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class ExpansionRenderers {
    private static final ResourceLocation WHITE = QHEntityRenderers.WHITE;
    private static final double PHI = (1.0 + Math.sqrt(5.0)) / 2.0;

    private ExpansionRenderers() {
    }

    public static class Hyperobject extends EntityRenderer<HyperobjectEntity> {
        public Hyperobject(Context var1) {
            super(var1);
            this.shadowRadius = 0.0F;
        }

        public boolean shouldRender(HyperobjectEntity var1, Frustum var2, double var3, double var5, double var7) {
            ClientHooks.HYPEROBJECTS.add(var1);
            return true;
        }

        public ResourceLocation getTextureLocation(HyperobjectEntity var1) {
            return ExpansionRenderers.WHITE;
        }
    }

    public static class Sentinel extends EntityRenderer<AxiomSentinel> {
        private static final float[][] ICO = new float[12][3];
        private static final int[][] FACES;

        public Sentinel(Context var1) {
            super(var1);
            this.shadowRadius = 0.4F;
        }

        public void render(AxiomSentinel var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            if (var1.charge() > 0) {
                ClientHooks.SENTINELS.add(var1);
            }

            float var7 = (float)var1.tickCount + var3;
            float var8 = var1.deathTime > 0 ? 1.0F - Math.min(1.0F, ((float)var1.deathTime + var3) / 20.0F) : 1.0F;
            int var9 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            var4.pushPose();
            var4.translate(0.0F, 0.7F + Mth.sin(var7 * 0.08F) * 0.1F, 0.0F);
            var4.mulPose(Axis.YP.rotationDegrees(var7 * 1.5F));
            var4.mulPose(Axis.XP.rotationDegrees(var7 * 0.9F));
            float var10 = 0.7F;
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityCutoutNoCull(ExpansionRenderers.WHITE));
            Pose var12 = var4.last();

            for (int var13 = 0; var13 < FACES.length; var13++) {
                int[] var14 = FACES[var13];
                float[] var15 = new float[3];

                for (int var16 = 0; var16 < 3; var16++) {
                    var15[var16] = (ICO[var14[0]][var16] + ICO[var14[1]][var16] + ICO[var14[2]][var16]) / 3.0F;
                }

                float var30 = (1.0F - var8) * 0.8F;
                float var17 = 0.75F + 0.25F * var15[1];
                int var18 = var13 % 5 == 0 ? -5191425 : -1512200;
                float var19 = (float)(var18 >> 16 & 0xFF) / 255.0F * var17;
                float var20 = (float)(var18 >> 8 & 0xFF) / 255.0F * var17;
                float var21 = (float)(var18 & 0xFF) / 255.0F * var17;

                for (int var22 = 0; var22 < 4; var22++) {
                    int var23 = var14[Math.min(var22, 2)];
                    float var24 = (ICO[var23][0] + var15[0] * var30) * var10;
                    float var25 = (ICO[var23][1] + var15[1] * var30) * var10;
                    float var26 = (ICO[var23][2] + var15[2] * var30) * var10;
                    var11.addVertex(var12, var24, var25, var26)
                        .setColor(var19, var20, var21, 1.0F)
                        .setUv(0.0F, 0.0F)
                        .setOverlay(var9)
                        .setLight(var6)
                        .setNormal(var12, var15[0], var15[1], var15[2]);
                }
            }

            VertexConsumer var27 = SafeBuffer.of(var5, RenderType.eyes(ExpansionRenderers.WHITE));
            float var28 = 0.18F + 0.05F * Mth.sin(var7 * 0.3F) + 0.15F * (float)var1.charge() / 40.0F;
            var4.mulPose(Axis.ZP.rotationDegrees(-var7 * 3.0F));
            ProcMesh.box(var4, var27, -var28, -var28, -var28, var28, var28, var28, -5984, 15728880, OverlayTexture.NO_OVERLAY);

            for (float[] var33 : ICO) {
                float var34 = 0.035F;
                ProcMesh.box(
                    var4,
                    var27,
                    var33[0] * var10 * 1.02F - var34,
                    var33[1] * var10 * 1.02F - var34,
                    var33[2] * var10 * 1.02F - var34,
                    var33[0] * var10 * 1.02F + var34,
                    var33[1] * var10 * 1.02F + var34,
                    var33[2] * var10 * 1.02F + var34,
                    -8339201,
                    15728880,
                    OverlayTexture.NO_OVERLAY
                );
            }

            var4.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }

        public ResourceLocation getTextureLocation(AxiomSentinel var1) {
            return ExpansionRenderers.WHITE;
        }

        static {
            double var0 = ExpansionRenderers.PHI;
            double[][] var2 = new double[][]{
                {-1.0, var0, 0.0},
                {1.0, var0, 0.0},
                {-1.0, -var0, 0.0},
                {1.0, -var0, 0.0},
                {0.0, -1.0, var0},
                {0.0, 1.0, var0},
                {0.0, -1.0, -var0},
                {0.0, 1.0, -var0},
                {var0, 0.0, -1.0},
                {var0, 0.0, 1.0},
                {-var0, 0.0, -1.0},
                {-var0, 0.0, 1.0}
            };
            double var3 = Math.sqrt(1.0 + var0 * var0);

            for (int var5 = 0; var5 < 12; var5++) {
                for (int var6 = 0; var6 < 3; var6++) {
                    ICO[var5][var6] = (float)(var2[var5][var6] / var3);
                }
            }

            FACES = new int[][]{
                {0, 11, 5},
                {0, 5, 1},
                {0, 1, 7},
                {0, 7, 10},
                {0, 10, 11},
                {1, 5, 9},
                {5, 11, 4},
                {11, 10, 2},
                {10, 7, 6},
                {7, 1, 8},
                {3, 9, 4},
                {3, 4, 2},
                {3, 2, 6},
                {3, 6, 8},
                {3, 8, 9},
                {4, 9, 5},
                {2, 4, 11},
                {6, 2, 10},
                {8, 6, 7},
                {9, 8, 1}
            };
        }
    }

    public static class Wyrm extends EntityRenderer<FractalWyrm> {
        public Wyrm(Context var1) {
            super(var1);
            this.shadowRadius = 0.5F;
        }

        public void render(FractalWyrm var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            float var7 = (float)var1.tickCount + var3;
            int var8 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            float var9 = var1.deathTime > 0 ? 1.0F - Math.min(1.0F, ((float)var1.deathTime + var3) / 20.0F) : 1.0F;
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.get("fractal_wyrm")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.eyes(Skin14.get("fractal_wyrm")));
            Vec3 var12 = var1.getPosition(var3).add(0.0, (double)(var1.getBbHeight() / 2.0F), 0.0);
            Object[] var13 = var1.trail.toArray();
            byte var14 = 16;

            for (int var15 = var14 - 1; var15 >= 0; var15--) {
                int var16 = Math.min(var13.length - 1, var15 * 4);
                Vec3 var17 = var16 < 0 ? var12 : (Vec3)var13[var16];
                if (var15 == 0) {
                    var17 = var12;
                }

                Vec3 var18 = var17.subtract(var1.getPosition(var3));
                float var19 = (float)(0.42 * Math.pow(0.86, (double)var15)) * var9;
                if (var15 <= 0 || !(var9 < 1.0F) || !((float)var15 > (float)var14 * var9)) {
                    var4.pushPose();
                    var4.translate(var18.x, var18.y, var18.z);
                    var4.mulPose(Axis.YP.rotationDegrees(-var1.getYRot()));
                    var4.pushPose();
                    var4.scale(var19 / 0.42F / 16.0F, var19 / 0.42F / 16.0F, var19 / 0.42F / 16.0F);
                    Rig14 var20 = new Rig14(var4, var10, var11, var10, var6, var8, var7, 0.0F, 0.0F);
                    var20.opacity = 1.0F;
                    var20.wyrm(var15);
                    var4.popPose();
                    var4.popPose();
                }
            }

            super.render(var1, var2, var3, var4, var5, var6);
        }

        public ResourceLocation getTextureLocation(FractalWyrm var1) {
            return ExpansionRenderers.WHITE;
        }
    }
}
