// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.client.ClientHooks;
import com.theoreticalsciences.deeptime.DeepTimeRegistry;
import com.theoreticalsciences.engineering.EngineeringRegistry;
import com.theoreticalsciences.entity.NaniteSwarmEntity;
import com.theoreticalsciences.frontier.FrontierRegistry;
import com.theoreticalsciences.home.HomeRegistry;
import com.theoreticalsciences.inner.InnerRegistry;
import com.theoreticalsciences.interior.InteriorRegistry;
import com.theoreticalsciences.math.MathRegistry;
import com.theoreticalsciences.mind.MindRegistry;
import com.theoreticalsciences.ocean.OceanRegistry;
import com.theoreticalsciences.registry.QHEntities;
import com.theoreticalsciences.titan.TitanRegistry;
import com.theoreticalsciences.transcend.TranscendRegistry;
import com.theoreticalsciences.weather.WeatherRegistry;
import net.minecraft.client.model.ZombieModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers;

public final class QHEntityRenderers {
    static final ResourceLocation WHITE = TheoreticalSciences.id("textures/misc/white.png");

    private static ResourceLocation tex(String var0) {
        return TheoreticalSciences.id("textures/entity/" + var0 + ".png");
    }

    public static void register(RegisterRenderers var0) {
        var0.registerEntityRenderer(
            QHEntities.DESTABILISED_HUSK.get(),
            var0x -> new ZombieRenderer(var0x) {
                    private final ResourceLocation skin;

                    {
                        this.addLayer(new EyesLayer<Zombie, ZombieModel<Zombie>>(this) {
                            private final RenderType glow = RenderType.eyes(QHEntityRenderers.tex("destabilised_husk_glow"));

                            @Override
                            public RenderType renderType() {
                                return this.glow;
                            }
                        });
                        this.skin = QHEntityRenderers.tex("destabilised_husk");
                    }

                    @Override
                    protected boolean isShaking(Zombie var1) {
                        return super.isShaking(var1);
                    }

                    protected boolean shouldShowName(Zombie var1) {
                        return super.shouldShowName(var1);
                    }

                    protected float getShadowRadius(Zombie var1) {
                        return super.getShadowRadius(var1);
                    }

                    public void render(Zombie var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
                        super.render(var1, var2, var3, var4, var5, var6);
                        if (!var1.isInvisible() && var1.deathTime <= 0) {
                            var4.pushPose();
                            var4.mulPose(Axis.YP.rotationDegrees(-Mth.rotLerp(var3, var1.yBodyRotO, var1.yBodyRot)));
                            VertexConsumer var7 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.get("destabilised_husk")));
                            VertexConsumer var8 = SafeBuffer.of(var5, RenderType.eyes(Skin14.get("destabilised_husk")));
                            var4.pushPose();
                            var4.scale(0.0625F, 0.0625F, 0.0625F);
                            Rig14 var9 = new Rig14(
                                var4, var7, var8, var7, var6, OverlayTexture.pack(0.0F, var1.hurtTime > 0), (float)var1.tickCount + var3, 0.0F, 0.0F
                            );
                            var9.opacity = 1.0F;
                            var9.husk();
                            var4.popPose();
                            var4.popPose();
                        }
                    }

                    @Override
                    public ResourceLocation getTextureLocation(Zombie var1) {
                        return this.skin;
                    }
                }
        );
        var0.registerEntityRenderer(QHEntities.VOID_WRAITH.get(), QHEntityRenderers.SpaceWarpRenderer::new);
        var0.registerEntityRenderer(QHEntities.LAW_WRAITH.get(), QHEntityRenderers.SpaceWarpRenderer::new);
        var0.registerEntityRenderer(QHEntities.PARADOX_ECHO.get(), ClockworkRenderer::new);
        var0.registerEntityRenderer(QHEntities.NANITE_SWARM.get(), QHEntityRenderers.NaniteRenderer::new);
        var0.registerEntityRenderer(QHEntities.CONTAINMENT_RUPTURE.get(), NoopRenderer::new);
        var0.registerEntityRenderer(QHEntities.GRAVITON_WISP.get(), BulkCreatureRenderers.Wisp::new);
        var0.registerEntityRenderer(QHEntities.BRANE_STRIDER.get(), BulkCreatureRenderers.Strider::new);
        var0.registerEntityRenderer(QHEntities.MODULI_CRAWLER.get(), BulkCreatureRenderers.Crawler::new);
        var0.registerEntityRenderer(TranscendRegistry.HYPEROBJECT.get(), ExpansionRenderers.Hyperobject::new);
        var0.registerEntityRenderer(TranscendRegistry.GENESIS.get(), AlphaOmegaRenderers.Genesis::new);
        var0.registerEntityRenderer(TranscendRegistry.ALPHA_OMEGA.get(), AlphaOmegaRenderers.Boss::new);
        var0.registerEntityRenderer(TranscendRegistry.FRACTAL_WYRM.get(), ExpansionRenderers.Wyrm::new);
        var0.registerEntityRenderer(TranscendRegistry.AXIOM_SENTINEL.get(), ExpansionRenderers.Sentinel::new);
        var0.registerEntityRenderer(TranscendRegistry.VIRTUAL_PAIR.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(InteriorRegistry.MAGMA_CRAWLER.get(), InteriorMobRenderers.Mob::new);
        var0.registerEntityRenderer(InteriorRegistry.PLUME_ELEMENTAL.get(), InteriorMobRenderers.Mob::new);
        var0.registerEntityRenderer(InteriorRegistry.FISSION_HUSK.get(), InteriorMobRenderers.Mob::new);
        var0.registerEntityRenderer(InteriorRegistry.GEODYNAMO_WRAITH.get(), InteriorMobRenderers.Mob::new);
        var0.registerEntityRenderer(InteriorRegistry.RANDOM_WALKER.get(), InteriorMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.NEBULOID.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.PULSAR_WISP.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.TIDAL_STRETCHER.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.LENS_PHANTOM.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.HAWKING_IMP.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.BOLTZMANN_BRAIN.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.BLACK_SWAN.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.BINARY_SERPENT.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(FrontierRegistry.KARMAN_WRAITH.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.HADAL_ANGLERFISH.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.SIPHONOPHORE.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(WeatherRegistry.STORM_ELEMENTAL.get(), FrontierMobRenderers.Mob::new);
        var0.registerEntityRenderer(DeepTimeRegistry.MAMMOTH.get(), DeepTimeRenderers.Mob::new);
        var0.registerEntityRenderer(DeepTimeRegistry.MEGANEURA.get(), DeepTimeRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.LAMB.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.CHERUB.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.SERAPH.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.RAY.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.DWELLER.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(HomeRegistry.WARDEN.get(), HomeMobRenderers.Mob::new);
        var0.registerEntityRenderer(MindRegistry.DREAMING_COLONY.get(), MindEngRenderers.Mob::new);
        var0.registerEntityRenderer(EngineeringRegistry.RUST_MITE.get(), MindEngRenderers.Mob::new);
        var0.registerEntityRenderer(TitanRegistry.THOLIN_DRIFTER.get(), TitanMobRenderers.Mob::new);
        var0.registerEntityRenderer(TitanRegistry.CATALYST_SPRITE.get(), TitanMobRenderers.Mob::new);
        var0.registerEntityRenderer(TitanRegistry.METHANE_SKATER.get(), TitanMobRenderers.Mob::new);
        var0.registerEntityRenderer(TitanRegistry.CRYOLAVA_SLUG.get(), TitanMobRenderers.Mob::new);
        var0.registerEntityRenderer(TitanRegistry.OUROBOROS.get(), TitanMobRenderers.Mob::new);
        var0.registerEntityRenderer(MathRegistry.EUCLIDS_AUTOMATON.get(), MathMobRenderers.Mob::new);
        var0.registerEntityRenderer(MathRegistry.PARADOX_SHADE.get(), LayerMobRenderers.Mob::new);
        var0.registerEntityRenderer(MathRegistry.TESSELLATE.get(), LayerMobRenderers.Mob::new);
        var0.registerEntityRenderer(MathRegistry.FOURIER_WISP.get(), LayerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.RED_CELL.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.MACROPHAGE.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.T_CELL.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.POLYMERASE.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.TUMOUR_HYDRA.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.VENT_GRAZER.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.ICE_EEL.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.BRINE_JELLY.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(OceanRegistry.VENT_CRAB.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(InnerRegistry.MIRROR_MICROBE.get(), InnerMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.HYPERCUBE_DRIFTER.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.PHOTON_MOTH.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.PLANCK_MITE.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.ANNIHILATOR.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.POSITRONIUM_SKITTERER.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.ANTIHYDROGEN_WISP.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.VACUUM_DRIFTER.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.TIDAL_HORROR.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.ORDINAL_HOUND.get(), ExpansionMobRenderers.Mob::new);
        var0.registerEntityRenderer(TranscendRegistry.HILBERT_BELLHOP.get(), ExpansionMobRenderers.Mob::new);
    }

    private static boolean unused(LivingEntity var0) {
        return false;
    }

    private QHEntityRenderers() {
    }

    static class NaniteRenderer extends EntityRenderer<NaniteSwarmEntity> {
        NaniteRenderer(Context var1) {
            super(var1);
            this.shadowRadius = 0.3F;
        }

        public void render(NaniteSwarmEntity var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            float var7 = (float)var1.tickCount + var3;
            int var8 = var1.getSize();
            float var9 = 0.22F * (float)var8 + 0.1F;
            int var10 = 18 + var8 * 22;
            var4.pushPose();
            var4.translate(0.0F, var1.getBbHeight() / 2.0F, 0.0F);
            if (var1.deathTime > 0) {
                float var11 = Math.min(1.0F, Mth.sqrt(((float)var1.deathTime + var3 - 1.0F) / 20.0F * 1.6F));
                var4.mulPose(Axis.ZP.rotationDegrees(var11 * 90.0F));
            }

            boolean var16 = var1.hurtTime > 0 || var1.deathTime > 0;
            VertexConsumer var12 = SafeBuffer.of(var5, RenderType.entitySolid(Skin14.get("nanite_swarm")));
            VertexConsumer var13 = SafeBuffer.of(var5, RenderType.eyes(Skin14.get("nanite_swarm")));
            int var14 = OverlayTexture.pack(0.0F, var16);
            var4.pushPose();
            var4.scale(0.0625F, 0.0625F, 0.0625F);
            Rig14 var15 = new Rig14(var4, var12, var13, var12, var6, var14, var7, 0.0F, 0.0F);
            var15.opacity = 1.0F;
            var15.swarm(var8);
            var4.popPose();
            var4.popPose();
            super.render(var1, var2, var3, var4, var5, var6);
        }

        public ResourceLocation getTextureLocation(NaniteSwarmEntity var1) {
            return QHEntityRenderers.WHITE;
        }
    }

    static class SpaceWarpRenderer<T extends Entity> extends EntityRenderer<T> {
        SpaceWarpRenderer(Context var1) {
            super(var1);
            this.shadowRadius = 0.0F;
        }

        @Override
        public void render(T var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6) {
            ClientHooks.WRAITHS.add(var1);
            super.render((T)var1, var2, var3, var4, var5, var6);
        }

        @Override
        public ResourceLocation getTextureLocation(T var1) {
            return QHEntityRenderers.WHITE;
        }
    }
}
