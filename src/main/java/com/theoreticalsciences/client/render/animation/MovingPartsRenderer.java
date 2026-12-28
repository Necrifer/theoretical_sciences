// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.animation;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.theoreticalsciences.QHConfig;
import com.theoreticalsciences.client.render.SodiumSprites;
import com.theoreticalsciences.client.render.animation.StructureAnimation.Part;
import com.theoreticalsciences.client.render.effects.FxFrame;
import com.theoreticalsciences.client.render.effects.FxRenderer;
import com.theoreticalsciences.client.render.effects.ProcessRenderer;
import com.theoreticalsciences.machine.ControllerBlockEntity;
import com.theoreticalsciences.machine.MachineBlockEntity;
import com.theoreticalsciences.multiblock.MultiblockDefinition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class MovingPartsRenderer implements BlockEntityRenderer<MachineBlockEntity> {
    public MovingPartsRenderer(Context var1) {
    }

    public void render(MachineBlockEntity var1, float var2, PoseStack var3, MultiBufferSource var4, int var5, int var6) {
        if (var1 instanceof ControllerBlockEntity var7 && var7.isFormed() && var1.getLevel() != null) {
            MultiblockDefinition var8 = var7.definition();
            if (var8 == null) {
                return;
            }

            draw(var7, var8.moving.isEmpty() ? null : MovingParts.get(var7), false, var3, var4, var2);
            if (var8.animation != null) {
                draw(var7, Animations.baked(var8.animation), true, var3, var4, var2);
            }

            return;
        }
    }

    private static void draw(ControllerBlockEntity var0, Animations.Baked var1, boolean var2, PoseStack var3, MultiBufferSource var4, float var5) {
        if (var1 != null || !var2) {
            Matrix4f[] var6 = var1 == null ? null : FxRenderer.transformsFor(var0, var2, var1.anim);
            Minecraft var7 = Minecraft.getInstance();
            Vec3 var8 = var7.gameRenderer.getMainCamera().getPosition();
            double var9 = (double)QHConfig.ANIMATION_DISTANCE.get().intValue();
            Frustum var11 = FxRenderer.frustum;
            float var12 = var7.level != null ? var7.level.getSkyDarken(1.0F) : 1.0F;
            var3.pushPose();
            var3.translate(0.5, 0.5, 0.5);
            Matrix4f var13 = FxFrame.basis(var0.facing());
            var3.last().pose().mul(var13);
            var3.last().normal().mul(new Matrix3f(var13));
            if (!var2) {
                if (var1 != null && var6 == null) {
                    var6 = new Matrix4f[var1.anim.ordered.size()];

                    for (int var14 = 0; var14 < var6.length; var14++) {
                        var6[var14] = new Matrix4f();
                    }
                }

                ProcessRenderer.drive(var0, var1 == null ? null : var1.anim, var6, var3, var4, var5);
                if (var1 == null) {
                    var3.popPose();
                    return;
                }
            }

            BlockPos var37 = var0.getBlockPos();
            Matrix4f var15 = new Matrix4f()
                .translate((float)var37.getX() + 0.5F, (float)var37.getY() + 0.5F, (float)var37.getZ() + 0.5F)
                .mul(FxFrame.basis(var0.facing()));

            for (Part var17 : var1.anim.ordered) {
                Animations.BakedPart var18 = var1.parts[var17.index];
                if (var18 != null) {
                    Matrix4f var19 = var6 != null ? var6[var17.index] : new Matrix4f();
                    Vector4f var20 = new Matrix4f(var15).mul(var19).transform(new Vector4f(var17.pivot, 1.0F));
                    double var21 = (double)var20.x - var8.x;
                    double var23 = (double)var20.y - var8.y;
                    double var25 = (double)var20.z - var8.z;
                    double var27 = Math.sqrt(var21 * var21 + var23 * var23 + var25 * var25) - (double)var18.radius;
                    if (!(var27 > var9)
                        && (
                            var11 == null
                                || var11.isVisible(
                                    new AABB((double)var20.x, (double)var20.y, (double)var20.z, (double)var20.x, (double)var20.y, (double)var20.z)
                                        .inflate((double)(var18.radius + 1.0F))
                                )
                        )) {
                        int var29;
                        if (var17.fullBright) {
                            var29 = 15728880;
                        } else {
                            var29 = LevelRenderer.getLightColor(var0.getLevel(), BlockPos.containing((double)var20.x, (double)var20.y, (double)var20.z));
                            var29 = Math.max(var29 & 65535, 80) | var29 & -65536;
                        }

                        var3.pushPose();
                        var3.last().pose().mul(var19);
                        var3.last().normal().mul(new Matrix3f(var19));
                        boolean var30 = false;
                        SodiumSprites.mark(var18.animated);
                        if (!Animations.cpuOnly()) {
                            float var31 = var17.fullBright
                                ? 1.0F
                                : 0.25F + 0.75F * Math.max((float)LightTexture.block(var29) / 15.0F, (float)LightTexture.sky(var29) / 15.0F * var12);
                            Matrix4f var32 = new Matrix4f(RenderSystem.getModelViewMatrix()).mul(var3.last().pose());

                            for (int var33 = 0; var33 < Animations.LAYERS.length; var33++) {
                                VertexBuffer var34 = var18.layers[var33];
                                if (var34 != null) {
                                    var30 = true;
                                    RenderType var35 = Animations.LAYERS[var33];
                                    var35.setupRenderState();
                                    ShaderInstance var36 = RenderSystem.getShader();
                                    if (var36 != null) {
                                        if (var36.CHUNK_OFFSET != null) {
                                            var36.CHUNK_OFFSET.set(0.0F, 0.0F, 0.0F);
                                        }

                                        RenderSystem.setShaderColor(var31, var31, var31, 1.0F);
                                        var34.bind();
                                        var34.drawWithShader(var32, RenderSystem.getProjectionMatrix(), var36);
                                        VertexBuffer.unbind();
                                        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                                    }

                                    var35.clearRenderState();
                                }
                            }
                        }

                        if (!var30) {
                            for (int var39 = 0; var39 < Animations.LAYERS.length; var39++) {
                                Animations.Rec var40 = var18.cpu[var39];
                                if (var40 != null && var40.n != 0) {
                                    var40.emit(var4.getBuffer(Animations.LAYERS[var39]), var3.last(), var29, OverlayTexture.NO_OVERLAY);
                                }
                            }
                        }

                        var3.popPose();
                    }
                }
            }

            var3.popPose();
        }
    }

    public boolean shouldRenderOffScreen(MachineBlockEntity var1) {
        if (var1 instanceof ControllerBlockEntity var2 && var2.definition() != null) {
            return var2.definition().fx.size() > 0 || !var2.definition().moving.isEmpty() || var2.definition().animation != null;
        }

        return false;
    }

    @Override
    public int getViewDistance() {
        return Math.max(64, QHConfig.ANIMATION_DISTANCE.get());
    }

    public AABB getRenderBoundingBox(MachineBlockEntity var1) {
        if (var1 instanceof ControllerBlockEntity var2 && var2.definition() != null) {
            MultiblockDefinition var3 = var2.definition();
            double var4 = (double)(Math.max(var3.sizeX, Math.max(var3.sizeY, var3.sizeZ)) + 4);
            return new AABB(Vec3.atCenterOf(var1.getBlockPos()), Vec3.atCenterOf(var1.getBlockPos())).inflate(var4);
        }

        return new AABB(var1.getBlockPos()).inflate(2.0);
    }
}
