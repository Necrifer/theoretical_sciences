// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.interior.InteriorMobs.FissionHusk;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public final class InteriorMobRenderers {
    private static final ResourceLocation WHITE = Skin14.base("interiormob");
    private static final int FULL = 15728880;

    static void walker(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var7 = new Rig14(var0, var2, var1, var2, var5, var6, var3, 0.0F, 0.0F);
        var7.opacity = 1.0F;
        var7.walker(var4);
        var0.popPose();
    }

    static void cube(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
        ProcMesh.box(var0, var1, var2 - var5, var3 - var5, var4 - var5, var2 + var5, var3 + var5, var4 + var5, var6, var7, var8);
    }

    static void crawler(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, boolean var6, int var7, int var8) {
        Rig11.InteriorMob_crawler(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static void plume(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, int var5, int var6) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var7 = new Rig14(var0, var1, var3, var2, var5, var6, var4, 0.0F, 0.0F);
        var7.opacity = 1.0F;
        var7.plume();
        var0.popPose();
    }

    static void husk(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7, float var8) {
        Rig11.InteriorMob_husk(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static void wraith(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, int var5, int var6) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var7 = new Rig14(var0, var1, var3, var2, var5, var6, var4, 0.0F, 0.0F);
        var7.opacity = 1.0F;
        var7.dynamo();
        var0.popPose();
    }

    private InteriorMobRenderers() {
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
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.mob(var7, "interiormob")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(Skin14.mob(var7, "interiormob")));
            VertexConsumer var12 = SafeBuffer.of(var5, RenderType.eyes(Skin14.mob(var7, "interiormob")));
            float var13 = var1.walkAnimation.position(var3);
            float var14 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            if (!DeathAnim.apply(var4, var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                switch (var7) {
                    case "magma_crawler":
                        InteriorMobRenderers.crawler(var4, var10, var12, var8, var13, var14, var1.isInFluidType(), var6, var9);
                        break;
                    case "plume_elemental":
                        InteriorMobRenderers.plume(var4, var10, var11, var12, var8, var6, var9);
                        break;
                    case "fission_husk":
                        InteriorMobRenderers.husk(var4, var10, var12, var8, var13, var14, var6, var9, var1 instanceof FissionHusk var17 ? var17.scale() : 1.0F);
                        break;
                    case "geodynamo_wraith":
                        InteriorMobRenderers.wraith(var4, var10, var11, var12, var8, var6, var9);
                        break;
                    case "random_walker":
                        InteriorMobRenderers.walker(var4, var12, var11, var8, var1.getId(), var6, var9);
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return InteriorMobRenderers.WHITE;
        }
    }
}
