// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.engineering.RustMite;
import com.theoreticalsciences.mind.DreamingColony;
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

public final class MindEngRenderers {
    private static final int FULL = 15728880;
    static final int[] SAC = c(-1863656202, 1890884820);
    static final int[] LOBE = c(-1998532364, 1755877580);
    static final int[] TENDRIL = c(-2966304, -7704408);
    static final int[] NUCLEUS = c(-9811824, -12966824);
    static final int SOMA_DIM = -6262560;
    static final int SOMA_LIT = -5889;
    static final int TIP = -16144;
    static final int[] SHELL = c(-5218262, -9817578);
    static final int[] SHELL_DARK = c(-7715552, -11918834);
    static final int[] FLAKE = c(-3110840, -6663128);
    static final int[] LEG = c(-10867692, -12969462);
    static final int[] JAW = c(-12962254, -14672872);
    static final int EYE = -28624;

    static void px(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9, int var10) {
        MathMobRenderers.cbox(var0, var1, var2 / 16.0F, var3 / 16.0F, var4 / 16.0F, var5 / 32.0F, var6 / 32.0F, var7 / 32.0F, var8, var9, var10);
    }

    static int[] c(int var0, int var1) {
        return new int[]{var0, var1};
    }

    static int lerp(int var0, int var1, float var2) {
        var2 = Mth.clamp(var2, 0.0F, 1.0F);
        int var3 = var0 >>> 24 & 0xFF;
        int var4 = var0 >> 16 & 0xFF;
        int var5 = var0 >> 8 & 0xFF;
        int var6 = var0 & 0xFF;
        int var7 = var1 >>> 24 & 0xFF;
        int var8 = var1 >> 16 & 0xFF;
        int var9 = var1 >> 8 & 0xFF;
        int var10 = var1 & 0xFF;
        return (int)((float)var3 + (float)(var7 - var3) * var2) << 24
            | (int)((float)var4 + (float)(var8 - var4) * var2) << 16
            | (int)((float)var5 + (float)(var9 - var5) * var2) << 8
            | (int)((float)var6 + (float)(var10 - var6) * var2);
    }

    static void colony(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, float var5, int var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var1, var3, var2, var7, var8, var4, 0.0F, 0.0F);
        var9.opacity = 1.0F;
        var9.colony((double)var5, var6);
        var0.popPose();
    }

    static void mite(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, float var6, int var7, int var8) {
        Rig11.MindEng_mite(var0, var1, var2, var3, var4, var5, var6, var7, var8);
    }

    private MindEngRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.45F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)((LivingEntity)var1).tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, ((LivingEntity)var1).hurtTime > 0);
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.mob(var7, "mindeng")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(Skin14.mob(var7, "mindeng")));
            VertexConsumer var12 = SafeBuffer.of(var5, RenderType.eyes(Skin14.mob(var7, "mindeng")));
            float var13 = ((LivingEntity)var1).walkAnimation.position(var3);
            float var14 = Math.min(1.0F, ((LivingEntity)var1).walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(var3, ((LivingEntity)var1).yBodyRotO, ((LivingEntity)var1).yBodyRot)));
            if (!DeathAnim.apply(var4, (LivingEntity)var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                Objects.requireNonNull(var1);
                switch (var1) {
                    case DreamingColony var17:
                        MindEngRenderers.colony(var4, var10, var11, var12, var8, (float)var17.pulseAge + var3, var1.getId(), var6, var9);
                        break;
                    case RustMite var18:
                        MindEngRenderers.mite(var4, var10, var12, var8, var13, var14, var18.feedAnim > 0 ? (float)var18.feedAnim - var3 : 0.0F, var6, var9);
                        break;
                    default:
                        break;
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return QHEntityRenderers.WHITE;
        }
    }
}
