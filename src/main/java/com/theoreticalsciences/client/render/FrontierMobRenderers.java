// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.frontier.BinaryBoss.Serpent;
import com.theoreticalsciences.frontier.FrontierMobs.HawkingImp;
import com.theoreticalsciences.frontier.FrontierMobs.LensPhantom;
import com.theoreticalsciences.frontier.FrontierMobs.PulsarWisp;
import com.theoreticalsciences.weather.StormElemental;
import java.util.Random;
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

public final class FrontierMobRenderers {
    private static final ResourceLocation WHITE = Skin14.base("frontiermob");
    private static final int FULL = 15728880;
    private static final int NO = OverlayTexture.NO_OVERLAY;
    static final int[] WR_HEAD = new int[]{-655296257, -1732718360};
    static final int[] WR_RIB = new int[]{-1327173382, 1620095184};
    static final int[] WR_EDGE = new int[]{-788988673, -1865883408};
    static final int[] WR_EDDY = new int[]{-1863781121, 1352186072};
    static final int[] ST_BASE = new int[]{-11643812, -14276048};
    static final int[] ST_TOWER = new int[]{-2564637, -8616818};
    static final int[] ST_TOWER_DARK = new int[]{-6643028, -11248796};
    static final int[] ST_ANVIL = new int[]{-1643794, -5853512};
    static final int[] ST_MAMMA = new int[]{-7564130, -10722452};

    static int dim(int var0, float var1) {
        int var2 = (int)((float)(var0 >> 16 & 0xFF) * var1);
        int var3 = (int)((float)(var0 >> 8 & 0xFF) * var1);
        int var4 = (int)((float)(var0 & 0xFF) * var1);
        return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
    }

    static void cube(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8) {
        ProcMesh.box(var0, var1, var2 - var5, var3 - var5, var4 - var5, var2 + var5, var3 + var5, var4 + var5, var6, var7, var8);
    }

    static void nebuloid(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5, int var6) {
        Random var7 = new Random((long)var4 * 31L);

        for (int var8 = 0; var8 < 12; var8++) {
            float var9 = var7.nextFloat() * 6.28F;
            float var10 = 0.2F + var7.nextFloat() * 0.45F;
            float var11 = 0.3F + var7.nextFloat() * 0.7F;
            float var12 = Mth.cos(var9 + var3 * 0.01F) * var10;
            float var13 = Mth.sin(var9 + var3 * 0.01F) * var10;
            int var14 = 939524096 | (var8 % 3 == 0 ? 12620031 : (var8 % 3 == 1 ? 8417472 : 14721216));
            cube(var0, var1, var12, var11 + 0.04F * Mth.sin(var3 * 0.05F + (float)var8), var13, 0.22F + var7.nextFloat() * 0.15F, var14, var5, var6);
        }

        for (int var15 = 0; var15 < 3; var15++) {
            float var16 = (float)var15 * 2.1F + var3 * 0.02F;
            cube(var0, var2, Mth.cos(var16) * 0.2F, 0.6F + 0.1F * (float)var15, Mth.sin(var16) * 0.2F, 0.03F, -1, 15728880, NO);
        }
    }

    static void wraith(PoseStack var0, VertexConsumer var1, VertexConsumer var2, LivingEntity var3, float var4, int var5, int var6) {
        float var7 = (float)var3.level().getGameTime() + var4;
        wraithAt(var0, var1, var2, var7, (float)((double)((var7 + (float)(var3.getId() * 7)) / 24.0F) * Math.PI * 2.0), var5, var6);
    }

    static void wraithAt(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var7 = new Rig14(var0, var1, var2, var1, var5, var6, var3, 0.0F, 0.0F);
        var7.opacity = 1.0F;
        var7.karman((double)var4);
        var0.popPose();
    }

    static void storm(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, LivingEntity var4, float var5, int var6, int var7) {
        int var8 = var4 instanceof StormElemental var9 ? var9.flashTicks() : 0;
        stormAt(var0, var1, var2, var3, var5, var4.getId(), var8, var6, var7);
    }

    static void stormAt(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, float var4, int var5, int var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var9 = new Rig14(var0, var1, var3, var2, var7, var8, var4, 0.0F, 0.0F);
        var9.opacity = 1.0F;
        var9.storm(var6);
        var0.popPose();
    }

    static void wisp(PoseStack var0, VertexConsumer var1, VertexConsumer var2, VertexConsumer var3, LivingEntity var4, float var5, int var6, int var7) {
        var0.translate(0.0F, 0.4F, 0.0F);
        float var8 = ((float)(var4.level().getGameTime() % 30L) + var5) / 30.0F;
        float var9 = (float)Math.exp((double)(-var8 * 7.0F));
        cube(var0, var2, 0.0F, 0.0F, 0.0F, 0.11F + 0.09F * var9, -2033409, 15728880, NO);
        cube(var0, var2, 0.0F, 0.0F, 0.0F, 0.22F + 0.12F * var9, dim(6340863, 0.25F + 0.45F * var9), 15728880, NO);
        if (var8 < 0.6F) {
            float var10 = var8 / 0.6F;
            cube(var0, var2, 0.0F, 0.0F, 0.0F, 0.3F + 1.6F * var10, dim(10543359, 0.22F * (1.0F - var10)), 15728880, NO);
        }

        double var15 = PulsarWisp.beamAngle(var4.level().getGameTime(), var5);
        var0.pushPose();
        var0.mulPose(Axis.YP.rotation((float)var15));
        var0.mulPose(Axis.ZP.rotation(0.4F));

        for (byte var12 = -1; var12 <= 1; var12 += 2) {
            for (int var13 = 1; var13 < 14; var13++) {
                float var14 = 1.0F - (float)var13 / 14.0F;
                cube(
                    var0,
                    var2,
                    0.0F,
                    (float)(var12 * var13) * 0.18F,
                    0.0F,
                    (0.02F + 0.03F * var14) * (1.0F + 0.6F * var9),
                    (int)(255.0F * var14 * (0.45F + 0.55F * var9)) << 24 | 8446207,
                    15728880,
                    NO
                );
            }
        }

        var0.popPose();
    }

    static void stretcher(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11.FrontierMob_stretcher(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    static void phantom(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        Rig11.FrontierMob_phantom(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    static void imp(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        float var7 = 0.12F + 0.2F * Math.max(0.0F, var4);
        var0.translate(0.0F, 0.3F, 0.0F);
        cube(var0, var1, 0.0F, 0.0F, 0.0F, var7, -16777216, var5, var6);
        int var8 = var4 > 0.6F ? -28608 : (var4 > 0.3F ? -8032 : -2035457);
        var0.mulPose(Axis.YP.rotation(var3 * (0.1F + 0.4F * (1.0F - var4))));

        for (int var9 = 0; var9 < 16; var9++) {
            float var10 = (float)var9 * (float) (Math.PI * 2) / 16.0F;
            cube(var0, var2, Mth.cos(var10) * var7 * 1.8F, 0.0F, Mth.sin(var10) * var7 * 1.8F, 0.02F + 0.02F * (1.0F - var4), var8, 15728880, NO);
        }
    }

    static void brain(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        var0.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var6 = new Rig14(var0, var1, var2, var1, var4, var5, var3, 0.0F, 0.0F);
        var6.opacity = 1.0F;
        var6.brain();
        var0.popPose();
    }

    static void swan(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6, int var7) {
        Rig11.FrontierMob_swan(var0, var1, var2, var3, var4, var5, var6, var7);
    }

    static void serpent(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        float var7 = Mth.clamp(1.0F - (var4 - 1.6F) / 10.4F, 0.0F, 1.0F);
        int var8 = var7 > 0.7F ? -1 : (var7 > 0.35F ? -8064 : -20416);
        var0.translate(0.0F, 0.6F, 0.0F);
        cube(var0, var2, 0.0F, 0.0F, 0.0F, 0.3F + 0.1F * var7, var8, 15728880, NO);

        for (int var9 = 1; var9 < 10; var9++) {
            float var10 = (float)var9 * 0.6F - var3 * (0.1F + 0.3F * var7);
            float var11 = 0.4F + (float)var9 * 0.06F;
            cube(
                var0,
                var1,
                Mth.cos(var10) * var11 * 0.5F,
                Mth.sin(var10 * 0.5F) * 0.15F,
                (float)var9 * 0.18F,
                0.18F - (float)var9 * 0.012F,
                -15720384,
                var5,
                var6
            );
            cube(var0, var2, Mth.cos(var10) * var11 * 0.5F, Mth.sin(var10 * 0.5F) * 0.15F + 0.12F, (float)var9 * 0.18F, 0.03F, var8, 15728880, NO);
        }
    }

    private FrontierMobRenderers() {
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

            ResourceLocation var10 = switch (var7) {
                case "nebuloid", "hawking_imp", "pulsar_wisp", "binary_serpent" -> FrontierMobRenderers.WHITE;
                default -> Skin14.mob(var7, "frontiermob");
            };
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entitySolid(var10));
            VertexConsumer var19 = SafeBuffer.of(var5, RenderType.entityTranslucent(var10));
            VertexConsumer var13 = SafeBuffer.of(var5, RenderType.eyes(var10));
            float var14 = var1.walkAnimation.position(var3);
            float var15 = Math.min(1.0F, var1.walkAnimation.speed(var3));
            var4.pushPose();
            if (var7.equals("lens_phantom")) {
                Vec3 var16 = LensPhantom.imageOffset(var1, var3);
                var4.translate(var16.x, var16.y, var16.z);
            }

            var4.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
            if (!DeathAnim.apply(var4, var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                switch (var7) {
                    case "nebuloid":
                        FrontierMobRenderers.nebuloid(var4, var19, var13, var8, var1.getId(), var6, var9);
                        break;
                    case "pulsar_wisp":
                        FrontierMobRenderers.wisp(var4, var11, var13, var19, var1, var3, var6, var9);
                        break;
                    case "tidal_stretcher":
                        FrontierMobRenderers.stretcher(var4, var11, var13, var8, var14, var15, var6, var9);
                        break;
                    case "lens_phantom":
                        FrontierMobRenderers.phantom(var4, var19, var13, var8, var14, var15, var6, var9);
                        break;
                    case "hawking_imp":
                        FrontierMobRenderers.imp(var4, var11, var13, var8, var1 instanceof HawkingImp var20 ? var20.mass() : 1.0F, var6, var9);
                        break;
                    case "boltzmann_brain":
                        FrontierMobRenderers.brain(var4, var11, var13, var8, var6, var9);
                        break;
                    case "black_swan":
                        FrontierMobRenderers.swan(var4, var11, var8, var14, var15, var1.hurtTime, var6, var9);
                        break;
                    case "binary_serpent":
                        FrontierMobRenderers.serpent(var4, var11, var13, var8, var1 instanceof Serpent var18 ? var18.separation() : 12.0F, var6, var9);
                        break;
                    case "karman_wraith":
                        FrontierMobRenderers.wraith(var4, var19, var13, var1, var3, var6, var9);
                        break;
                    case "storm_elemental":
                        FrontierMobRenderers.storm(var4, var11, var19, var13, var1, var8, var6, var9);
                }

                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            }
        }

        public ResourceLocation getTextureLocation(T var1) {
            return FrontierMobRenderers.WHITE;
        }
    }
}
