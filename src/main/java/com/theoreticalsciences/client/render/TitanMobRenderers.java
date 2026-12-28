// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.titan.OuroborosBoss.Serpent;
import com.theoreticalsciences.titan.TitanMobs.MethaneSkater;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Quaternionf;

public final class TitanMobRenderers {
    private static final ResourceLocation WHITE = Skin14.base("titanmob");
    private static final int FULL = 15728880;
    private static final int NO = OverlayTexture.NO_OVERLAY;

    static void cube(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
        ProcMesh.box(var0, var1, var2 - var5, var3 - var5, var4 - var5, var2 + var5, var3 + var5, var4 + var5, var6, var7, var8);
    }

    static void box(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10) {
        ProcMesh.box(var0, var1, var2 - var5, var3 - var6, var4 - var7, var2 + var5, var3 + var6, var4 + var7, var8, var9, var10);
    }

    static void drifter(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Rig11.TitanMob_drifter(var0, var1, var2, var3, var4, var5, var6);
    }

    static void sprite(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        Rig11.TitanMob_sprite(var0, var1, var2, var3, var4, var5);
    }

    static void seg(
        PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11
    ) {
        float var12 = var5 - var2;
        float var13 = var6 - var3;
        float var14 = var7 - var4;
        float var15 = Mth.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
        if (!(var15 < 1.0E-4F)) {
            var0.pushPose();
            var0.translate(var2, var3, var4);
            var0.mulPose(new Quaternionf().rotationTo(1.0F, 0.0F, 0.0F, var12 / var15, var13 / var15, var14 / var15));
            ProcMesh.box(var0, var1, 0.0F, -var8, -var8, var15, var8, var8, var9, var10, var11);
            var0.popPose();
        }
    }

    static float pace(LivingEntity var0, float var1) {
        double var2 = Math.hypot(var0.getX() - var0.xo, var0.getZ() - var0.zo);
        return Mth.clamp(Math.max(var1 * 1.5F, (float)var2 * 9.0F), 0.0F, 1.0F);
    }

    static void skater(PoseStack var0, VertexConsumer var1, VertexConsumer var2, LivingEntity var3, float var4, float var5, float var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var9 = new Rig14(var0, var1, var2, var1, var7, var8, var4, var5, var6);
        var9.opacity = 1.0F;
        var9.skater(
            MethaneSkater.methane(var3.level().getFluidState(var3.blockPosition()))
                || MethaneSkater.methane(var3.level().getFluidState(var3.blockPosition().below()))
        );
        var0.popPose();
    }

    static void slug(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, float var5, float var6, int var7, int var8) {
        Rig11.TitanMob_slug(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static void ouroboros(
        PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, boolean var5, float var6, float var7, int var8, int var9
    ) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var10 = new Rig14(var0, var1, var2, var3, var8, var9, var4, 0.0F, 0.0F);
        var10.opacity = 1.0F;
        var10.ouro(var5, (double)var6, (double)var7);
        var0.popPose();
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
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.mob(var7, "titanmob")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(Skin14.mob(var7, "titanmob")));
            VertexConsumer var12 = SafeBuffer.of(var5, RenderType.eyes(Skin14.mob(var7, "titanmob")));
            float var13 = var1.walkAnimation.position(var3);
            float var14 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            if (!var7.equals("ouroboros") && !DeathAnim.apply(var4, var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                switch (var7) {
                    case "tholin_drifter":
                        TitanMobRenderers.drifter(var4, var11, var10, var8, var1.getId(), var6, var9);
                        break;
                    case "catalyst_sprite":
                        TitanMobRenderers.sprite(var4, var10, var12, var8, var6, var9);
                        break;
                    case "methane_skater":
                        TitanMobRenderers.skater(var4, var10, var12, var1, var8, var13, var14, var6, var9);
                        break;
                    case "cryolava_slug":
                        TitanMobRenderers.slug(var4, var10, var11, var12, var8, var13, var14, var6, var9);
                        break;
                    case "ouroboros":
                        Serpent var17 = (Serpent)var1;
                        TitanMobRenderers.ouroboros(
                            var4,
                            var10,
                            var12,
                            var11,
                            var8,
                            var17.open(),
                            var17.rise(var3),
                            var1.deathTime > 0 ? ((float)var1.deathTime + var3) / 50.0F : 0.0F,
                            var6,
                            var9
                        );
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return TitanMobRenderers.WHITE;
        }
    }
}
