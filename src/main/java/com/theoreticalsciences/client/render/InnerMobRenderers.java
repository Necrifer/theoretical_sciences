// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.inner.MirrorMicrobe;
import com.theoreticalsciences.inner.InnerMobs.Macrophage;
import com.theoreticalsciences.inner.InnerMobs.Polymerase;
import com.theoreticalsciences.inner.InnerMobs.RedCell;
import com.theoreticalsciences.inner.InnerMobs.TCell;
import com.theoreticalsciences.inner.TumourHydra.Hydra;
import com.theoreticalsciences.ocean.HadalMobs.Anglerfish;
import com.theoreticalsciences.ocean.HadalMobs.Siphonophore;
import com.theoreticalsciences.ocean.OceanMobs.BrineJelly;
import com.theoreticalsciences.ocean.OceanMobs.IceEel;
import com.theoreticalsciences.ocean.OceanMobs.VentCrab;
import com.theoreticalsciences.ocean.OceanMobs.VentGrazer;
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

public final class InnerMobRenderers {
    private static final int FULL = 15728880;
    static final int[] RC = c(-2080694, -7332826);
    static final int[] RC_DIMPLE = c(-5234126, -9433064);
    static final int[] RC_RIM = c(-1023896, -6281168);
    static final int[] MEM = c(-1326127396, -1865895772);
    static final int[] NUC = c(-7708480, -11916168);
    static final int[] GRAN = c(-1521568, -6260688);
    static final int[] MEAL = c(-3131324, -9433056);
    static final int[] TC = c(-2825473, -9402176);
    static final int[] TC_DARK = c(-5718808, -10982244);
    static final int[] TCR = c(-6228737, -11484929);
    static final int[] PALM = c(-6499140, -11632016);
    static final int[] FINGER = c(-5316408, -10578816);
    static final int[] DNA_A = c(-11501328, -13610832);
    static final int[] DNA_B = c(-11480944, -13594528);
    static final int[] RUNG = c(-6000, -22432);
    static final int[] RNA = c(-20400, -36816);
    static final int[] FLESH = c(-2331516, -7722428);
    static final int[] FLESH_D = c(-4173718, -9823696);
    static final int[] FLESH_L = c(-1274720, -6274984);
    static final int[] EYE = c(-3984, -16352);
    static final int[] TOOTH = c(-2328, -2569036);
    static final int[] WOUND = c(-51128, -6289384);
    static final int[] NODULE = c(-26440, -4177808);
    static final int[] MIR = c(-721665, -6502184);
    static final int[] MIR_D = c(-2560266, -8343360);
    static final int[] FLAG = c(-7277313, -12537648);
    static final int[] SHELL = c(-465192, -4156286);
    static final int[] SHELL_D = c(-1521484, -5736350);
    static final int[] LEG = c(-19308, -3118000);
    static final int[] BLACK = c(-14671840, -16250872);
    static final int[] EEL = c(-12950408, -15456198);
    static final int[] EEL_B = c(-8612708, -12824488);
    static final int[] PHOTO = c(-6750222, -12525376);
    static final int[] BELL = c(-1866141441, 1619050720);
    static final int[] BELL_RIM = c(-1595868929, 1888538856);
    static final int[] GONAD = c(-30504, -4177760);
    static final int[] TENT = c(-6755073, -12545856);
    static final int[] ARM = c(-1326136088, -2134867776);
    static final int[] CRAB = c(-593690, -4938604);
    static final int[] CRAB_D = c(-2042168, -6780808);
    static final int[] HAIR = c(-3094344, -7568268);
    static final int[] ANGLER = c(-12897234, -15396594);
    static final int[] ANGLER_BELLY = c(-11911626, -14673644);
    static final int[] ANGLER_JAW = c(-13752284, -15725558);
    static final int[] ANGLER_MOUTH = c(-10872288, -14022130);
    static final int[] ANGLER_TOOTH = c(-724762, -4673376);
    static final int[] ANGLER_FIN = c(-11910596, -14541800);
    static final int[] ANGLER_ROD = c(-10858940, -14015972);
    static final int[] SIPH_FLOAT = c(-1326125825, 1891150040);
    static final int[] SIPH_BELL = c(-1863786241, 1621661904);
    static final int[] SIPH_BELL_IN = c(1891676400, 1348489376);
    static final int[] SIPH_STEM = c(-1057963800, -1866432328);
    static final int[] SIPH_GUT = c(-520122272, -1061138384);
    static final int[] SIPH_BRACT = c(1625878783, 1084272848);
    static final int[] SIPH_TENT = c(-1594308376, 1891668152);

    static void px(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int[] var8, int var9, int var10) {
        MathMobRenderers.cbox(var0, var1, var2 / 16.0F, var3 / 16.0F, var4 / 16.0F, var5 / 32.0F, var6 / 32.0F, var7 / 32.0F, var8, var9, var10);
    }

    static int[] c(int var0, int var1) {
        return new int[]{var0, var1};
    }

    static void redCell(PoseStack var0, VertexConsumer var1, float var2, int var3, int var4) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var5 = new Rig14(var0, var1, var1, var1, var3, var4, var2, 0.0F, 0.0F);
        var5.opacity = 1.0F;
        var5.redCell();
        var0.popPose();
    }

    static void macrophage(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, boolean var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var2, var2, var1, var7, var8, var3, var5, var4);
        var9.opacity = 1.0F;
        var9.macrophage(var6);
        var0.popPose();
    }

    static void tCell(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, int var6, int var7) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var8 = new Rig14(var0, var1, var2, var1, var6, var7, var3, var4, var5);
        var8.opacity = 1.0F;
        var8.tCell();
        var0.popPose();
    }

    static void polymerase(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, float var5, boolean var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var1, var2, var1, var7, var8, var3, var4, var5);
        var9.opacity = 1.0F;
        var9.polymerase(var6);
        var0.popPose();
    }

    static void hydra(
        PoseStack var0,
        VertexConsumer var1,
        VertexConsumer var2,
        float var3,
        float var4,
        float var5,
        Hydra var6,
        int var7,
        float var8,
        int var9,
        float var10,
        int var11,
        int var12
    ) {
        var0.translate(0.0F, -4.5F * (1.0F - var8), 0.0F);
        float var13 = 1.5F * var5 * Mth.sin(var4 * 0.4F) + 1.2F * Mth.sin(var3 * 0.09F);
        float var14 = 1.0F + 0.07F * Mth.sin(var3 * 0.11F);
        px(var0, var1, 0.0F, 30.0F + var13, 0.0F, 64.0F * var14, 44.0F, 58.0F * var14, FLESH, var11, var12);
        px(var0, var1, 0.0F, 30.0F + var13, 0.0F, 54.0F, 54.0F, 48.0F, FLESH_D, var11, var12);
        px(var0, var1, 4.0F, 58.0F + var13, -3.0F, 36.0F, 14.0F, 32.0F, FLESH_L, var11, var12);

        for (int var15 = 0; var15 < 8; var15++) {
            float var16 = (float)var15 * (float) Math.PI * 0.25F;
            float var17 = Mth.sin(var3 * 0.16F + (float)var15);
            float var18 = 30.0F + 2.0F * var17;
            var0.pushPose();
            var0.mulPose(Axis.YP.rotation(var16));
            var0.translate(0.0F, (17.0F + var13 + 2.0F * var17) / 16.0F, var18 / 16.0F);
            var0.mulPose(Axis.XP.rotation(0.15F * var17));
            px(var0, var1, 0.0F, 0.0F, 0.0F, 20.0F, 27.0F, 14.0F, FLESH_D, var11, var12);
            px(var0, var1, 0.0F, 8.0F, 5.0F, 14.0F, 14.0F, 10.0F, FLESH_L, var11, var12);
            px(var0, var2, 0.0F, 6.0F, 10.0F, 5.0F, 4.0F + 2.0F * var17, 2.0F, NODULE, 15728880, var12);
            px(var0, var1, 0.0F, -12.0F, 5.0F, 16.0F, 9.0F, 16.0F, FLESH, var11, var12);
            var0.popPose();
        }

        for (int var39 = 0; var39 < 9; var39++) {
            boolean var40 = var39 == var7;
            if (var40 || var6.alive(var39)) {
                float[] var41 = Hydra.headLocal(var39, var3);
                float var42 = var41[6];
                float var19 = Mth.cos(var42);
                float var20 = Mth.sin(var42);
                float var21 = var39 == var9
                    ? (var10 < 0.35F ? -0.8F * var10 / 0.35F : -0.8F + 2.8F * Mth.sin((var10 - 0.35F) / 0.65F * (float) Math.PI))
                    : 0.0F;
                float var22 = var41[0];
                float var23 = var41[2];
                float var24 = var41[1] + var13 / 16.0F;
                if (var40) {
                    for (int var43 = 0; var43 <= 5; var43++) {
                        float[] var45 = Hydra.neckLocal(var39, (float)var43 * 0.13F, var3);
                        px(
                            var0,
                            var1,
                            var45[0] * 16.0F,
                            (var45[1] + var13 / 16.0F) * 16.0F,
                            var45[2] * 16.0F,
                            12.0F - (float)var43 * 0.4F,
                            12.0F - (float)var43 * 0.4F,
                            12.0F - (float)var43 * 0.4F,
                            (var43 & 1) == 0 ? FLESH : FLESH_D,
                            var11,
                            var12
                        );
                    }

                    float[] var44 = Hydra.neckLocal(var39, 0.75F, var3);
                    px(var0, var2, var44[0] * 16.0F, (var44[1] + var13 / 16.0F) * 16.0F, var44[2] * 16.0F, 11.0F, 11.0F, 11.0F, WOUND, 15728880, var12);
                } else {
                    float var25 = var41[3] + var19 * var21;
                    float var26 = var41[4] + var13 / 16.0F - Math.max(0.0F, var21) * 0.7F;
                    float var27 = var41[5] + var20 * var21;

                    for (int var28 = 0; var28 <= 10; var28++) {
                        float var29 = (float)var28 / 10.0F;
                        float var30 = 1.0F - var29;
                        float var31 = var22 + var19 * 2.4F;
                        float var32 = var24 + 0.2F;
                        float var33 = var23 + var20 * 2.4F;
                        float var34 = var30 * var30 * var22 + 2.0F * var30 * var29 * var31 + var29 * var29 * var25;
                        float var35 = var30 * var30 * var24 + 2.0F * var30 * var29 * var32 + var29 * var29 * var26;
                        float var36 = var30 * var30 * var23 + 2.0F * var30 * var29 * var33 + var29 * var29 * var27;
                        float var37 = 12.0F - 4.0F * var29;
                        float var38 = 0.35F * Mth.sin(var3 * 0.2F + (float)var39 * 1.7F - (float)var28 * 0.6F) * Mth.sin(var29 * (float) Math.PI);
                        px(
                            var0,
                            var1,
                            (var34 + var20 * var38) * 16.0F,
                            (var35 + 0.5F * var38) * 16.0F,
                            (var36 - var19 * var38) * 16.0F,
                            var37,
                            var37,
                            var37,
                            (var28 & 1) == 0 ? FLESH : FLESH_D,
                            var11,
                            var12
                        );
                    }

                    var0.pushPose();
                    var0.translate(var25, var26, var27);
                    var0.mulPose(Axis.YP.rotation(-var42 + (float) (Math.PI / 2)));
                    float var46 = 1.5F + 3.5F * Math.max(Math.max(0.0F, var21) / 2.0F, 0.3F + 0.3F * Mth.sin(var3 * 0.25F + (float)var39));
                    var0.mulPose(Axis.XP.rotation(0.25F * Mth.sin(var3 * 0.1F + (float)var39) + Math.max(0.0F, var21) * 0.35F));
                    var0.mulPose(Axis.ZP.rotation(0.2F * Mth.sin(var3 * 0.08F + (float)(var39 * 2))));
                    var0.pushPose();
                    var0.scale(0.0625F, 0.0625F, 0.0625F);
                    Rig14 var47 = new Rig14(var0, var1, var2, var1, var11, var12, var3, 0.0F, 0.0F);
                    var47.opacity = 1.0F;
                    var47.hydraHead(var39 == var9 ? (double)var10 : 0.0);
                    var0.popPose();
                    var0.popPose();
                }
            }
        }
    }

    static void mirrorMicrobe(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var6 = new Rig14(var0, var1, var2, var1, var4, var5, var3, 0.0F, 0.0F);
        var6.opacity = 1.0F;
        var6.mirror();
        var0.popPose();
    }

    static void grazer(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11.InnerMob_grazer(var0, var1, var2, var3, var4, var5, var6);
    }

    static void eel(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11.InnerMob_eel(var0, var1, var2, var3, var4, var5, var6);
    }

    static void jelly(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, LivingEntity var5, float var6, int var7, int var8) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var9 = new Rig14(var0, var1, var2, var1, var7, var8, var3, 0.0F, 0.0F);
        var9.opacity = 1.0F;
        var9.brine((double)var4, Math.min(1.1, Math.atan2(var5.getDeltaMovement().horizontalDistance(), Math.max(0.02, var5.getDeltaMovement().y + 0.04))));
        var0.popPose();
    }

    static void angler(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, float var4, int var5, int var6) {
        Rig11.InnerMob_angler(var0, var1, var2, var3, var4, var5, var6);
    }

    static void siphonophore(PoseStack var0, VertexConsumer var1, VertexConsumer var2, float var3, int var4, int var5) {
        var0.pushPose();
        var0.scale(0.0625F, 0.0625F, 0.0625F);
        Rig14 var6 = new Rig14(var0, var1, var2, var1, var4, var5, var3, 0.0F, 0.0F);
        var6.opacity = 1.0F;
        var6.siphon();
        var0.popPose();
    }

    static void crab(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5, int var6) {
        Rig11.InnerMob_crab(var0, var1, var2, var3, var4, var5, var6);
    }

    private InnerMobRenderers() {
    }

    public static class Mob<T extends LivingEntity> extends EntityRenderer<T> {
        public Mob(Context var1) {
            super(var1);
            this.shadowRadius = 0.5F;
        }

        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            String var7 = BuiltInRegistries.ENTITY_TYPE.getKey(var1.getType()).getPath();
            float var8 = (float)((LivingEntity)var1).tickCount + var3;
            int var9 = OverlayTexture.pack(0.0F, ((LivingEntity)var1).hurtTime > 0);
            VertexConsumer var10 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.mob(var7, "innermob")));
            VertexConsumer var11 = SafeBuffer.of(var5, RenderType.entityTranslucent(Skin14.mob(var7, "innermob")));
            VertexConsumer var12 = SafeBuffer.of(var5, RenderType.eyes(Skin14.mob(var7, "innermob")));
            float var13 = ((LivingEntity)var1).walkAnimation.position(var3);
            float var14 = Math.min(1.0F, ((LivingEntity)var1).walkAnimation.speed(var3));
            var4.pushPose();
            var4.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(var3, ((LivingEntity)var1).yBodyRotO, ((LivingEntity)var1).yBodyRot)));
            if (!DeathAnim.apply(var4, (LivingEntity)var1, var3, var7)) {
                var4.popPose();
                super.render((T)var1, var2, var3, var4, var5, var6);
            } else {
                float var15 = var1.getViewXRot(var3);
                Objects.requireNonNull(var1);
                switch (var1) {
                    case RedCell var18:
                        InnerMobRenderers.redCell(var4, var10, var8, var6, var9);
                        break;
                    case Macrophage var19:
                        InnerMobRenderers.macrophage(var4, var11, var10, var8, var14, var13, var19.full(), var6, var9);
                        break;
                    case TCell var20:
                        InnerMobRenderers.tCell(var4, var10, var12, var8, var13, var14, var6, var9);
                        break;
                    case Polymerase var21:
                        InnerMobRenderers.polymerase(var4, var10, var12, var8, var13, var14, var21.working(), var6, var9);
                        break;
                    case Hydra var22:
                        InnerMobRenderers.hydra(
                            var4,
                            var10,
                            var12,
                            var8,
                            var13,
                            var14,
                            var22,
                            var22.stumpSlot(),
                            var22.rise(var3),
                            var22.bitingHead(),
                            var22.biteProgress(var3),
                            var6,
                            var9
                        );
                        break;
                    case MirrorMicrobe var23:
                        InnerMobRenderers.mirrorMicrobe(var4, var10, var12, var8, var6, var9);
                        break;
                    case VentGrazer var24:
                        InnerMobRenderers.grazer(var4, var10, var12, var8, var15, var6, var9);
                        break;
                    case IceEel var25:
                        InnerMobRenderers.eel(var4, var10, var12, var8, var15, var6, var9);
                        break;
                    case BrineJelly var26:
                        InnerMobRenderers.jelly(
                            var4, var11, var12, var8, BrineJelly.stroke(var1.level(), var1.getId(), var3), (LivingEntity)var1, var3, var6, var9
                        );
                        break;
                    case VentCrab var27:
                        InnerMobRenderers.crab(var4, var10, var8, var13, var14, var6, var9);
                        break;
                    case Anglerfish var28:
                        InnerMobRenderers.angler(
                            var4,
                            var10,
                            var12,
                            var8,
                            ((LivingEntity)var1).deathTime > 0 ? Math.min(1.0F, ((float)((LivingEntity)var1).deathTime + var3) / 20.0F) : 0.0F,
                            var6,
                            var9
                        );
                        break;
                    case Siphonophore var29:
                        InnerMobRenderers.siphonophore(var4, var11, var12, var8, var6, var9);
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
