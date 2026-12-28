// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.registry.QHItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(
    modid = "theoreticalsciences",
    bus = Bus.MOD,
    value = {Dist.CLIENT}
)
public final class AstralArmor {
    private static final ResourceLocation ATLAS = TheoreticalSciences.id("textures/models/armor/transcendence_layer_1.png");

    @SubscribeEvent
    public static void register(RegisterClientExtensionsEvent var0) {
        var0.registerItem(
            new IClientItemExtensions() {
                @Override
                public Model getGenericArmorModel(final LivingEntity var1, ItemStack var2, final EquipmentSlot var3, final HumanoidModel<?> var4) {
                    return new Model(RenderType::entityCutoutNoCull) {
                        @Override
                        public void renderToBuffer(PoseStack var1x, VertexConsumer var2, int var3x, int var4x, int var5) {
                            var1x.pushPose();
                            if (var4.young) {
                                boolean var6 = var3 == EquipmentSlot.HEAD;
                                float var7 = var6 ? 0.75F : 0.5F;
                                var1x.scale(var7, var7, var7);
                                var1x.translate(0.0F, var6 ? 1.0F : 1.5F, var6 ? 0.25F : 0.0F);
                            }

                            new AstralArmor.Pass(var1x, var2, AstralArmor.time(var1), -1.0, var4x).slot(var4, var3);
                            var1x.popPose();
                        }
                    };
                }
            },
            QHItems.get("crown_of_transcendence"),
            QHItems.get("mantle_of_omnipotence"),
            QHItems.get("greaves_of_the_absolute"),
            QHItems.get("treads_of_infinity")
        );
    }

    static double time(LivingEntity var0) {
        return ((double)var0.tickCount + (double)Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false)) / 20.0;
    }

    static AstralArmor.Pass pass(PoseStack var0, MultiBufferSource var1, double var2, double var4) {
        return new AstralArmor.Pass(var0, SafeBuffer.of(var1, RenderType.entityCutoutNoCull(ATLAS)), var2, var4, OverlayTexture.NO_OVERLAY);
    }

    static void full(PoseStack var0, MultiBufferSource var1, HumanoidModel<?> var2, double var3, double var5) {
        AstralArmor.Pass var7 = pass(var0, var1, var3, var5);
        var7.slot(var2, EquipmentSlot.HEAD);
        var7.slot(var2, EquipmentSlot.CHEST);
        var7.slot(var2, EquipmentSlot.LEGS);
        var7.slot(var2, EquipmentSlot.FEET);
    }

    static record Pass(PoseStack ps, VertexConsumer vc, double t, double open, int overlay) implements AstralMesh.Sink {
        void slot(HumanoidModel<?> var1, EquipmentSlot var2) {
            switch (var2) {
                case HEAD:
                    this.part(var1.head, 0);
                    break;
                case CHEST:
                    this.part(var1.body, 1);
                    this.part(var1.leftArm, 2);
                    this.part(var1.rightArm, 3);
                    break;
                case LEGS:
                    this.part(var1.body, 4);
                    this.part(var1.leftLeg, 5);
                    this.part(var1.rightLeg, 6);
                    break;
                case FEET:
                    this.part(var1.leftLeg, 7);
                    this.part(var1.rightLeg, 8);
            }
        }

        void part(ModelPart var1, int var2) {
            if (var1.visible) {
                this.ps.pushPose();
                var1.translateAndRotate(this.ps);
                AstralMesh.draw(var2, this.t, this.open, this);
                this.ps.popPose();
            }
        }

        @Override
        public void face(int var1, AstralMesh.P var2, AstralMesh.P var3, AstralMesh.P var4, AstralMesh.P var5) {
            float var6 = ((float)(var1 % 8 * 16) + 0.1F) / 128.0F;
            float var7 = ((float)(var1 / 8 * 16) + 0.1F) / 128.0F;
            float var8 = 0.1234375F;
            this.vertex(var2, var6, var7);
            this.vertex(var3, var6 + var8, var7);
            this.vertex(var4, var6 + var8, var7 + var8);
            this.vertex(var5, var6, var7 + var8);
        }

        void vertex(AstralMesh.P var1, float var2, float var3) {
            this.vc
                .addVertex(this.ps.last().pose(), (float)var1.x() / 16.0F, (float)var1.y() / 16.0F, (float)var1.z() / 16.0F)
                .setColor(-1)
                .setUv(var2, var3)
                .setOverlay(this.overlay)
                .setLight(15728880)
                .setNormal(this.ps.last(), 0.0F, -1.0F, 0.0F);
        }
    }
}
