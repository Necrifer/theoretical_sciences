// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.entity.ParadoxEcho;
import java.util.Random;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ClockworkRenderer extends EntityRenderer<ParadoxEcho> {
    private static final ResourceLocation WHITE = Skin14.get("paradox_echo");
    private static final int BRASS = 13148224;
    private static final int BRASS_DARK = 9071144;
    private static final int STEEL = 10134196;
    private static final int DARK = 3816004;
    private static final int DIAL = 15260864;
    private static final int HAND = 2105376;
    private PoseStack ps;
    private VertexConsumer vc;
    private int light;
    private int overlay;
    private float death;
    private float alpha;
    private Random rnd;

    public ClockworkRenderer(Context var1) {
        super(var1);
        this.shadowRadius = 0.45F;
    }

    private int col(int var1) {
        return ProcMesh.withAlpha(var1, this.alpha);
    }

    private void begin(int var1, float var2, float var3, float var4) {
        this.ps.pushPose();
        this.ps.translate(var2, var3, var4);
        if (this.death > 0.0F) {
            this.rnd.setSeed((long)var1 * 7919L + 13L);
            float var5 = (this.rnd.nextFloat() - 0.5F) * 2.6F;
            float var6 = 0.4F + this.rnd.nextFloat() * 1.4F;
            float var7 = (this.rnd.nextFloat() - 0.5F) * 2.6F;
            this.ps.translate(var5 * this.death, var6 * this.death - this.death * this.death * 1.8F, var7 * this.death);
            this.ps.mulPose(Axis.XP.rotationDegrees(this.death * (this.rnd.nextFloat() - 0.5F) * 900.0F));
            this.ps.mulPose(Axis.ZP.rotationDegrees(this.death * (this.rnd.nextFloat() - 0.5F) * 900.0F));
        }
    }

    private void end() {
        this.ps.popPose();
    }

    private void box(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
        ProcMesh.box(this.ps, this.vc, var1, var2, var3, var4, var5, var6, this.col(var7), this.light, this.overlay);
    }

    private void gear(char var1, float var2, int var3, float var4, float var5, int var6) {
        this.ps.pushPose();
        if (var1 == 'x') {
            this.ps.mulPose(Axis.YP.rotationDegrees(90.0F));
        } else if (var1 == 'y') {
            this.ps.mulPose(Axis.XP.rotationDegrees(90.0F));
        }

        ProcMesh.gear(this.ps, this.vc, var2, var3, var4, var5, this.col(var6), this.light, this.overlay);
        this.ps.popPose();
    }

    private void ring(char var1, float var2, float var3, int var4, int var5) {
        this.ps.pushPose();
        if (var1 == 'x') {
            this.ps.mulPose(Axis.YP.rotationDegrees(90.0F));
        } else if (var1 == 'y') {
            this.ps.mulPose(Axis.XP.rotationDegrees(90.0F));
        }

        ProcMesh.ring(this.ps, this.vc, var2, var3, var3, var4, this.col(var5), this.light, this.overlay);
        this.ps.popPose();
    }

    public void render(ParadoxEcho var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
        this.ps = var4;
        this.light = var6;
        this.rnd = new Random();
        float var7 = (float)var1.tickCount + var3;
        this.death = var1.deathTime > 0 ? Math.min(1.0F, ((float)var1.deathTime + var3) / 20.0F) : 0.0F;
        this.alpha = 1.0F - this.death;
        this.overlay = OverlayTexture.pack(0.0F, var1.hurtTime > 0 || var1.deathTime > 0);
        this.vc = SafeBuffer.of(var5, this.death > 0.0F ? RenderType.entityTranslucent(WHITE) : RenderType.entitySolid(WHITE));
        float var8 = var1.walkAnimation.position(var3);
        float var9 = Math.min(1.0F, var1.walkAnimation.speed(var3));
        float var10 = Mth.cos(var8 * 0.6662F) * 1.1F * var9;
        float var11 = Math.abs(Mth.sin(var8 * 0.6662F)) * 0.04F * var9;
        this.ps.pushPose();
        this.ps.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));

        for (byte var12 = -1; var12 <= 1; var12 += 2) {
            float var13 = var10 * (float)var12;
            this.begin(var12 < 0 ? 0 : 1, (float)var12 * 0.15F, 0.95F + var11, 0.0F);
            this.ps.mulPose(Axis.XP.rotation(var13));
            this.box(-0.04F, -0.47F, -0.04F, 0.04F, 0.0F, 0.04F, 10134196);
            this.ps.translate(0.0F, -0.47F, 0.0F);
            this.gear('x', 0.07F, 8, 0.05F, var7 * 6.0F * (float)var12, 13148224);
            this.ps.mulPose(Axis.XP.rotation(Math.max(0.0F, -var13) * 0.6F));
            this.box(-0.035F, -0.46F, -0.035F, 0.035F, 0.0F, 0.035F, 13148224);
            this.box(-0.08F, -0.48F, -0.13F, 0.08F, -0.44F, 0.07F, 3816004);
            this.end();
        }

        this.begin(2, 0.0F, 0.95F + var11, 0.0F);
        this.box(-0.24F, -0.03F, -0.1F, 0.24F, 0.05F, 0.1F, 3816004);
        this.end();
        float var19 = 1.0F + var11;
        this.begin(3, 0.0F, var19, 0.0F);

        for (byte var20 = -1; var20 <= 1; var20 += 2) {
            this.ps.pushPose();
            this.ps.translate((float)var20 * 0.21F, 0.3F, 0.0F);
            this.ps.mulPose(Axis.ZP.rotation((float)var20 * 0.06F * Mth.sin(var7 * 0.17F)));
            this.box(-0.045F, -0.3F, -0.15F, 0.045F, 0.3F, 0.15F, 9071144);
            this.box(-0.055F, 0.12F, -0.17F, 0.055F, 0.26F, 0.17F, 13148224);
            this.box(-0.04F, -0.12F, -0.17F, 0.04F, 0.11F, -0.15F, 10134196);
            this.ps.popPose();
        }

        this.end();
        this.begin(4, 0.0F, var19 + 0.02F, 0.0F);
        this.ring('y', 0.25F, 0.035F, 18, 13148224);
        this.end();
        this.begin(5, 0.0F, var19 + 0.58F, 0.0F);
        this.ring('y', 0.25F, 0.035F, 18, 13148224);
        this.end();
        this.begin(6, 0.0F, var19 + 0.3F, 0.0F);
        this.ps.mulPose(Axis.YP.rotationDegrees(var7 * 2.0F));
        this.ring('x', 0.26F, 0.025F, 18, 9071144);
        this.end();
        this.begin(7, 0.0F, var19, 0.0F);
        this.box(-0.015F, 0.0F, -0.015F, 0.015F, 0.62F, 0.015F, 10134196);
        this.end();
        this.begin(8, 0.0F, var19 + 0.16F, 0.02F);
        this.ps.mulPose(Axis.XP.rotationDegrees(var7 * 1.5F));
        this.ps.mulPose(Axis.YP.rotationDegrees(90.0F));
        ProcMesh.drum(this.ps, this.vc, 0.11F, 0.16F, this.col(9071144), this.light, this.overlay);
        ProcMesh.gear(this.ps, this.vc, 0.12F, 14, 0.04F, 0.0F, this.col(13148224), this.light, this.overlay);
        this.ps.popPose();
        this.begin(9, 0.0F, var19 + 0.36F, -0.09F);
        this.gear('z', 0.16F, 16, 0.05F, var7 * 2.0F, 13148224);
        this.end();
        this.begin(10, 0.1F, var19 + 0.42F, 0.05F);
        this.gear('x', 0.11F, 12, 0.05F, -var7 * 2.9F, 10134196);
        this.end();
        this.begin(11, 0.0F, var19 + 0.5F, 0.0F);
        this.gear('y', 0.12F, 14, 0.04F, var7 * 3.4F, 13148224);
        this.end();
        this.begin(12, -0.11F, var19 + 0.22F, 0.06F);
        this.gear('z', 0.07F, 10, 0.04F, -var7 * 7.0F, 10134196);
        this.end();

        for (byte var21 = -1; var21 <= 1; var21 += 2) {
            this.begin(var21 < 0 ? 13 : 14, (float)var21 * 0.28F, var19 + 0.55F, 0.0F);
            this.gear('x', 0.07F, 8, 0.05F, var7 * 5.0F * (float)var21, 13148224);
            this.ps.mulPose(Axis.XP.rotationDegrees(-80.0F - var10 * (float)var21 * 20.0F + Mth.sin(var7 * 0.12F + (float)var21) * 4.0F));
            this.box(-0.03F, -0.34F, -0.03F, 0.03F, 0.0F, 0.03F, 13148224);
            this.ps.translate(0.0F, -0.34F, 0.0F);
            this.box(-0.045F, -0.045F, -0.045F, 0.045F, 0.045F, 0.045F, 10134196);
            this.ps.mulPose(Axis.XP.rotationDegrees(-10.0F + Mth.sin(var7 * 0.3F) * 6.0F));
            this.box(-0.025F, -0.3F, -0.025F, 0.025F, 0.0F, 0.025F, 10134196);
            this.ps.translate(0.0F, -0.3F, 0.0F);
            this.box(-0.07F, -0.03F, -0.025F, 0.07F, 0.01F, 0.025F, 10134196);
            this.box(-0.07F, -0.11F, -0.02F, -0.04F, -0.03F, 0.02F, 10134196);
            this.box(0.04F, -0.11F, -0.02F, 0.07F, -0.03F, 0.02F, 10134196);
            this.end();
        }

        float var22 = Mth.rotLerp(var3, var1.yHeadRotO, var1.yHeadRot) - Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot);
        float var14 = Mth.lerp(var3, var1.xRotO, var1.getXRot());
        float var15 = var19 + 0.78F;
        this.begin(15, 0.0F, var19 + 0.6F, 0.0F);
        this.box(-0.03F, 0.0F, -0.03F, 0.03F, 0.08F, 0.03F, 10134196);
        this.end();
        this.begin(16, 0.0F, var15, 0.0F);
        this.ps.mulPose(Axis.YP.rotationDegrees(-var22));
        this.ps.mulPose(Axis.XP.rotationDegrees(-var14));
        this.ps.pushPose();
        this.ps.scale(0.05375F, 0.05375F, 0.05375F);
        this.ps.mulPose(Axis.YP.rotation((float) Math.PI));
        Rig14 var16 = new Rig14(this.ps, this.vc, this.vc, this.vc, this.light, this.overlay, var7, 0.0F, 0.0F);
        var16.opacity = this.alpha;
        var16.echoHead();
        this.ps.popPose();
        this.end();
        if (this.alpha > 0.05F) {
            VertexConsumer var17 = this.vc;
            this.vc = SafeBuffer.of(var5, RenderType.eyes(WHITE));
            this.begin(16, 0.0F, var15, 0.0F);
            float var18 = 0.035F * this.alpha;
            ProcMesh.box(this.ps, this.vc, -var18, -var18, -var18, var18, var18, var18, -15811, 15728880, OverlayTexture.NO_OVERLAY);
            this.end();
            this.begin(9, 0.0F, var19 + 0.36F, -0.12F);
            ProcMesh.box(this.ps, this.vc, -var18, -var18, -var18, var18, var18, var18, -12176, 15728880, OverlayTexture.NO_OVERLAY);
            this.end();
            this.vc = var17;
        }

        this.ps.popPose();
        super.render(var1, var2, var3, var4, var5, var6);
    }

    public ResourceLocation getTextureLocation(ParadoxEcho var1) {
        return WHITE;
    }
}
