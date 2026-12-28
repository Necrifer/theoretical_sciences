// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.entity.BraneStrider;
import com.theoreticalsciences.entity.GravitonWisp;
import com.theoreticalsciences.entity.ModuliCrawler;
import java.util.Random;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class BulkCreatureRenderers {
    private static final ResourceLocation WHITE = TheoreticalSciences.id("textures/entity/bulkcreature.png");

    static void deathTilt(LivingEntity var0, float var1, PoseStack var2) {
        if (var0.deathTime > 0) {
            float var3 = Math.min(1.0F, Mth.sqrt(((float)var0.deathTime + var1 - 1.0F) / 20.0F * 1.6F));
            var2.mulPose(Axis.ZP.rotationDegrees(var3 * 90.0F));
        }
    }

    private BulkCreatureRenderers() {
    }

    public static class Crawler extends EntityRenderer<ModuliCrawler> {
        private static final ResourceLocation WHITE = Skin14.get("moduli_crawler");

        public Crawler(Context var1) {
            super(var1);
            this.shadowRadius = 0.35F;
        }

        public void render(ModuliCrawler var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            float var7 = (float)var1.tickCount + var3;
            int var8 = OverlayTexture.pack(0.0F, var1.hurtTime > 0 || var1.deathTime > 0);
            VertexConsumer var9 = SafeBuffer.of(var5, RenderType.entitySolid(WHITE));
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.eyes(WHITE));
            float var11 = var1.walkAnimation.position(var3);
            float var12 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            BulkCreatureRenderers.deathTilt(var1, var3, var4);
            var4.pushPose();
            var4.scale(0.0625F, 0.0625F, 0.0625F);
            var4.mulPose(Axis.YP.rotation((float) Math.PI));
            Rig14 var13 = new Rig14(var4, var9, var10, var9, var6, var8, var7, var11, var12);
            var13.opacity = 1.0F;
            var13.moduli();
            var4.popPose();
            var4.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }

        public ResourceLocation getTextureLocation(ModuliCrawler var1) {
            return WHITE;
        }
    }

    public static class Strider extends EntityRenderer<BraneStrider> {
        private static final ResourceLocation WHITE = Skin14.get("brane_strider");
        private static final int FRAME = -12967856;
        private static final int MEMBRANE = -4161281;

        public Strider(Context var1) {
            super(var1);
            this.shadowRadius = 0.6F;
        }

        public void render(BraneStrider var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            float var7 = (float)var1.tickCount + var3;
            int var8 = OverlayTexture.pack(0.0F, var1.hurtTime > 0 || var1.deathTime > 0);
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            BulkCreatureRenderers.deathTilt(var1, var3, var4);
            this.draw(
                var1,
                var7,
                var3,
                var4,
                SafeBuffer.of(var5, RenderType.entitySolid(WHITE)),
                SafeBuffer.of(var5, RenderType.entityTranslucent(WHITE)),
                SafeBuffer.of(var5, RenderType.eyes(WHITE)),
                var6,
                var8,
                1.0F
            );
            var4.pushPose();
            var4.translate(0.35F + Mth.sin(var7 * 0.05F) * 0.15F, 0.0F, 0.1F);
            VertexConsumer var9 = SafeBuffer.of(var5, RenderType.entityTranslucent(WHITE));
            this.draw(var1, var7 + 7.0F, var3, var4, var9, var9, var9, var6, var8, 0.18F);
            var4.popPose();
            var4.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }

        private void draw(
            BraneStrider var1,
            float var2,
            float var3,
            PoseStack var4,
            VertexConsumer var5,
            VertexConsumer var6,
            VertexConsumer var7,
            int var8,
            int var9,
            float var10
        ) {
            var4.pushPose();
            var4.scale(0.0625F, 0.0625F, 0.0625F);
            var4.mulPose(Axis.YP.rotation((float) Math.PI));
            Rig14 var11 = new Rig14(var4, var5, var7, var6, var8, var9, var2, var1.walkAnimation.position(var3), var1.walkAnimation.speed(var3));
            var11.opacity = var10;
            var11.strider();
            var4.popPose();
        }

        public static void limb(
            PoseStack var0,
            VertexConsumer var1,
            float var2,
            float var3,
            float var4,
            float var5,
            float var6,
            float var7,
            float var8,
            int var9,
            int var10,
            int var11
        ) {
            float var12 = var5 - var2;
            float var13 = var6 - var3;
            float var14 = var7 - var4;
            float var15 = Mth.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
            if (!(var15 < 1.0E-4F)) {
                var0.pushPose();
                var0.translate(var2, var3, var4);
                var0.mulPose(Axis.YP.rotation((float)Math.atan2((double)var12, (double)var14)));
                var0.mulPose(Axis.XP.rotation((float)Math.acos((double)Mth.clamp(var13 / var15, -1.0F, 1.0F))));
                ProcMesh.box(var0, var1, -var8, 0.0F, -var8, var8, var15, var8, var9, var10, var11);
                var0.popPose();
            }
        }

        public ResourceLocation getTextureLocation(BraneStrider var1) {
            return WHITE;
        }
    }

    public static class Wisp extends EntityRenderer<GravitonWisp> {
        public Wisp(Context var1) {
            super(var1);
            this.shadowRadius = 0.2F;
        }

        public void render(GravitonWisp var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            float var7 = (float)var1.tickCount + var3;
            float var8 = var1.deathTime > 0 ? 1.0F - Math.min(1.0F, ((float)var1.deathTime + var3) / 20.0F) : 1.0F;
            int var9 = OverlayTexture.pack(0.0F, var1.hurtTime > 0);
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(BulkCreatureRenderers.WHITE));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.eyes(BulkCreatureRenderers.WHITE));
            var4.pushPose();
            var4.translate(0.0F, 0.4F + Mth.sin(var7 * 0.1F) * 0.08F, 0.0F);
            var4.scale(var8, var8, var8);
            float var12 = 0.12F + 0.03F * Mth.sin(var7 * 0.4F);
            ProcMesh.box(var4, var11, -var12, -var12, -var12, var12, var12, var12, -4140801, 15728880, OverlayTexture.NO_OVERLAY);

            for (int var13 = 0; var13 < 3; var13++) {
                var4.pushPose();
                var4.mulPose(Axis.YP.rotationDegrees(var7 * (float)(3 + var13 * 2) + (float)(var13 * 60)));
                var4.mulPose(Axis.XP.rotationDegrees((float)(55 * var13) + var7 * (1.5F - (float)var13)));
                ProcMesh.ring(var4, var10, 0.32F + (float)var13 * 0.06F, 0.03F, 0.03F, 18, -10456896, var6, var9);
                ProcMesh.ring(var4, var11, 0.32F + (float)var13 * 0.06F, 0.012F, 0.036F, 18, -8351489, 15728880, OverlayTexture.NO_OVERLAY);
                var4.popPose();
            }

            Random var19 = new Random((long)var1.getId());

            for (int var14 = 0; var14 < 10; var14++) {
                float var15 = (var7 * 0.02F + var19.nextFloat()) % 1.0F;
                float var16 = 0.7F * (1.0F - var15);
                float var17 = var19.nextFloat() * 6.28F + var7 * 0.05F;
                float var18 = 0.025F;
                var4.pushPose();
                var4.translate(Mth.cos(var17) * var16, (var19.nextFloat() - 0.5F) * var16, Mth.sin(var17) * var16);
                ProcMesh.box(var4, var11, -var18, -var18, -var18, var18, var18, var18, -6246145, 15728880, OverlayTexture.NO_OVERLAY);
                var4.popPose();
            }

            var4.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }

        public ResourceLocation getTextureLocation(GravitonWisp var1) {
            return BulkCreatureRenderers.WHITE;
        }
    }
}
