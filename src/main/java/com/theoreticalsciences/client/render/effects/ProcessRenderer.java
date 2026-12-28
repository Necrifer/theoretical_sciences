// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.theoreticalsciences.client.render.SodiumSprites;
import com.theoreticalsciences.client.render.animation.Animations;
import com.theoreticalsciences.client.render.animation.StructureAnimation;
import com.theoreticalsciences.client.render.animation.StructureAnimation.Part;
import com.theoreticalsciences.machine.ControllerBlockEntity;
import com.theoreticalsciences.multiblock.MultiblockDefinition;
import com.theoreticalsciences.recipe.QHRecipe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public final class ProcessRenderer implements WorkCycle.Sink {
    static final RenderType TYPE = RenderType.entityCutoutNoCull(TextureAtlas.LOCATION_BLOCKS);
    static final Map<MultiblockDefinition, WorkCycle.Site[]> plans = new WeakHashMap<>();
    static final Map<ControllerBlockEntity, ProcessRenderer.Phase> cycles = new WeakHashMap<>();
    static final Map<StructureAnimation, Map<Long, Integer>> owners = new WeakHashMap<>();
    int palette;
    static final Map<ControllerBlockEntity, ProcessRenderer.Servo> servos = new WeakHashMap<>();
    final PoseStack ps;
    final MultiBufferSource buf;
    final ControllerBlockEntity c;
    final QHRecipe recipe;
    final double t;
    final double p;
    final float power;
    final Map<String, ProcessRenderer.Surface> maps = new HashMap<>();
    final Map<String, ItemStack> shown = new HashMap<>();
    final Matrix4f frame = new Matrix4f();
    Animations.Skin skinSet;
    int slot;
    int ambient;
    WorkCycle.Site site;
    final Matrix4f model = new Matrix4f();
    VertexConsumer mesh;
    ProcessRenderer.Surface skin;

    static WorkCycle.Site[] read(JsonObject var0, int var1) {
        if (!var0.has("mounts")) {
            return new WorkCycle.Site[0];
        } else {
            JsonArray var2 = var0.getAsJsonObject("mounts").getAsJsonArray(Integer.toString(var1));
            if (var2 == null) {
                return new WorkCycle.Site[0];
            } else {
                WorkCycle.Site[] var3 = new WorkCycle.Site[var2.size()];

                for (int var4 = 0; var4 < var3.length; var4++) {
                    JsonArray var5 = var2.get(var4).getAsJsonArray();
                    var3[var4] = new WorkCycle.Site(
                        var5.get(0).getAsString(),
                        var5.get(1).getAsInt(),
                        var5.get(2).getAsInt(),
                        var5.get(3).getAsInt(),
                        var5.get(4).getAsInt(),
                        var5.get(5).getAsInt(),
                        var5.get(6).getAsInt(),
                        var5.get(7).getAsDouble(),
                        var5.get(8).getAsDouble(),
                        var5.get(9).getAsBoolean(),
                        var5.get(10).getAsString()
                    );
                }

                return var3;
            }
        }
    }

    static Map<Long, Integer> index(StructureAnimation var0) {
        HashMap var1 = new HashMap();

        for (Part var3 : var0.parts) {
            for (Animations.Cell var5 : var3.cells) {
                var1.put(BlockPos.asLong(var5.x(), var5.y(), var5.z()), var3.index);
            }
        }

        return var1;
    }

    static void tools(ControllerBlockEntity var0, StructureAnimation var1, Matrix4f[] var2, PoseStack var3, MultiBufferSource var4, ProcessRenderer.Servo var5) {
        MultiblockDefinition var6 = var0.definition();
        WorkCycle.Site[] var7 = plans.computeIfAbsent(var6, var1x -> read(var5.spec, var1x.layers.size()));
        ProcessRenderer.Phase var8 = cycles.get(var0);
        double var9 = var5.position;
        double var11 = var5.seconds;
        ProcessRenderer var13 = new ProcessRenderer(var3, var4, var0, var8 == null ? null : var8.current, var11, var9, (float)var5.speed);
        var13.palette = var5.palette;
        WorkCycle var14 = new WorkCycle(var13, var11, var9, new Flow(var5.spec.get("family").getAsInt(), var9, var11));
        Map var15 = var1 == null ? Map.of() : owners.computeIfAbsent(var1, ProcessRenderer::index);
        Direction var16 = var0.facing();

        for (int var17 = 0; var17 < var7.length; var17++) {
            WorkCycle.Site var18 = var7[var17];
            int var19 = var18.x() - var6.cx;
            int var20 = var18.y() - var6.cy;
            int var21 = var18.z() - var6.cz;
            Matrix4f var22 = null;
            double var23 = 0.0;
            if (var18.moving()) {
                Integer var25 = (Integer)var15.get(BlockPos.asLong(var19, var20, var21));
                if (var25 == null || var2 == null || var25 >= var2.length || var2[var25] == null) {
                    continue;
                }

                var22 = var2[var25];
                if (var18.tool().equals("press")) {
                    var23 = (double)(-var22.m31());
                }
            }

            var13.place(var19, var20, var21, var18.dx(), var18.dy(), var18.dz(), var22);
            var13.site = var18;
            var13.slot = var17;
            var13.skinSet = var5.skins.get(var18.block());
            if (!var18.tool().equals("tide")) {
                BlockPos var27 = var6.toWorld(var0.getBlockPos(), var16, var18.x(), var18.y(), var18.z());
                int var26 = LevelRenderer.getLightColor(var0.getLevel(), var27);
                var13.ambient = var26 & -65536 | Math.max(144, var26 & 65535);
            }

            var14.work(var18, var17, var23);
        }

        var13.ambient = 9437328;
        var13.site = null;
        var13.skinSet = var5.frame;
        var13.port(var16);
    }

    public static void drive(ControllerBlockEntity var0, StructureAnimation var1, Matrix4f[] var2, PoseStack var3, MultiBufferSource var4, float var5) {
        ProcessRenderer.Servo var6 = servos.computeIfAbsent(var0, var0x -> new ProcessRenderer.Servo(var0x.definition()));
        if (var6.spec != null) {
            var6.advance(var0, (double)var0.getLevel().getGameTime() + (double)var5);
            if (var1 != null) {
                for (Part var8 : var1.ordered) {
                    if (!var8.cells.isEmpty()) {
                        Animations.Cell var9 = var8.cells.get(0);
                        double var10 = var6.position;
                        if (var8.id.startsWith("rams_")) {
                            double var12 = WorkCycle.frac(var10 - (double)((var9.x() + var0.definition().cx - 4) / 12) * 0.036);
                            var2[var8.index] = new Matrix4f().translation(0.0F, (float)(-WorkCycle.ram(var12)), 0.0F);
                        } else if (var8.id.startsWith("digits_")) {
                            double var14 = var10 - (double)((var9.x() + var0.definition().cx - 8) / 4) * 0.084;
                            var2[var8.index] = new Matrix4f()
                                .translation(0.0F, (float)(0.72 * WorkCycle.ramp(var14, 0.015, 0.09) * (1.0 - WorkCycle.ramp(var14, 0.15, 0.23))), 0.0F);
                        } else if (var8.id.startsWith("plasma_injection_nozzle_")) {
                            double var15 = 0.115 * WorkCycle.ramp(var10, 0.1, 0.29) * (1.0 - WorkCycle.ramp(var10, 0.68, 0.86));
                            var2[var8.index] = new Matrix4f().translation(0.0F, (float)(-var15), 0.0F);
                        }
                    }
                }
            }

            if (!var6.spec.has("chamberOnly")) {
                tools(var0, var1, var2, var3, var4, var6);
            }
        }
    }

    void hardware(Animations.BakedPart var1, double var2, double var4, double var6) {
        SodiumSprites.mark(var1.animated);
        this.ps.pushPose();

        try {
            this.ps.last().pose().set(this.model);
            this.ps.last().normal().set(new Matrix3f(this.model)).invert().transpose();
            this.ps.scale((float)var2, (float)var4, (float)var6);

            for (int var8 = 0; var8 < 2; var8++) {
                if (var1.cpu[var8] != null) {
                    var1.cpu[var8].emit(this.buf.getBuffer(TYPE), this.ps.last(), var8 == 0 ? this.ambient : 15728880, OverlayTexture.NO_OVERLAY);
                }
            }
        } finally {
            this.ps.popPose();
        }
    }

    ProcessRenderer(PoseStack var1, MultiBufferSource var2, ControllerBlockEntity var3, QHRecipe var4, double var5, double var7, float var9) {
        this.ps = var1;
        this.buf = var2;
        this.c = var3;
        this.recipe = var4;
        this.t = var5;
        this.p = var7;
        this.power = var9;
    }

    void place(int var1, int var2, int var3, int var4, int var5, int var6, Matrix4f var7) {
        this.frame.set(this.ps.last().pose());
        if (var7 != null) {
            this.frame.mul(var7);
        }

        this.frame.translate((float)var1 + (float)var4 * 0.5F, (float)var2 + (float)var5 * 0.5F, (float)var3 + (float)var6 * 0.5F);
        if (var5 < 0) {
            this.frame.rotateX((float) Math.PI);
        } else if (var4 != 0) {
            this.frame.rotateZ((float)((double)(-var4) * Math.PI / 2.0));
        } else if (var6 != 0) {
            this.frame.rotateX((float)((double)var6 * Math.PI / 2.0));
        }
    }

    void port(Direction var1) {
        Level var2 = this.c.getLevel();
        BlockPos var3 = this.c.getBlockPos();
        Direction var4 = var1.getClockWise();
        int var5 = 0;

        for (BlockPos var7 : this.c.ports()) {
            if (var2.isLoaded(var7) && var2.getBlockState(var7).is(BuiltInRegistries.BLOCK.get(id("interface_port")))) {
                Direction[] var8 = new Direction[]{var1, Direction.UP, var4, var4.getOpposite(), var1.getOpposite()};
                int var9 = var8.length;
                int var10 = 0;

                while (true) {
                    if (var10 < var9) {
                        Direction var11 = var8[var10];
                        if (!var2.isEmptyBlock(var7.relative(var11))) {
                            var10++;
                            continue;
                        }

                        int var12 = var7.getX() - var3.getX();
                        int var13 = var7.getZ() - var3.getZ();
                        this.place(
                            var12 * var4.getStepX() + var13 * var4.getStepZ(),
                            var7.getY() - var3.getY(),
                            -var12 * var1.getStepX() - var13 * var1.getStepZ(),
                            var11 == var4 ? 1 : (var11 == var4.getOpposite() ? -1 : 0),
                            var11.getStepY(),
                            var11 == var1 ? -1 : (var11 == var1.getOpposite() ? 1 : 0),
                            null
                        );
                        boolean var14 = this.p > 0.66;
                        double var15 = var14 ? WorkCycle.pulse((this.p - 0.66) / 0.34) : (this.p < 0.34 ? WorkCycle.pulse(this.p / 0.34) : 0.0);
                        double var17 = 0.05 + var15 * 0.31;
                        this.part("plate", "graphite", 0.0, 0.03, 0.0, 0.86, 0.06, 0.86, 0.0);

                        for (byte var19 = -1; var19 <= 1; var19 += 2) {
                            this.part("plate", "rim", (double)var19 * (0.19 + 0.18 * var15), 0.09, 0.0, 0.38 - 0.22 * var15, 0.06, 0.75, 0.0);
                        }

                        if (var15 > 0.02) {
                            this.slot = 0;
                            String var20 = var14 ? "output" : "input";
                            if (!this.item(var20).isEmpty()) {
                                this.part("stack", var20, 0.0, var17, 0.0, 0.46 * var15, 0.46, 0.46, this.t * 0.72);
                            } else if (this.fluid(var14) != null) {
                                this.part("round", var14 ? "outFluid" : "inFluid", 0.0, var17 * 0.5, 0.0, 0.45, var17, 0.45, 0.0);
                            }
                        }

                        var5++;
                    }

                    if (var5 >= 2) {
                        return;
                    }
                    break;
                }
            }
        }
    }

    ItemStack item(String var1) {
        boolean var2 = var1.equals("input");
        if (var1.equals("seed")) {
            return this.shown.computeIfAbsent(var1, var0 -> new ItemStack(BuiltInRegistries.ITEM.get(id("engineered_seed"))));
        } else {
            int var3 = var2 ? this.c.type.itemInputs : this.c.type.itemOutputs;
            int var4 = var2 ? 0 : this.c.type.itemInputs;

            for (int var5 = 0; var5 < var3; var5++) {
                ItemStack var6 = this.c.items.getStackInSlot(var4 + (this.slot + var5) % var3);
                if (!var6.isEmpty()) {
                    if (var2 || this.recipe == null) {
                        return var6;
                    }

                    for (ItemStack var8 : this.recipe.itemOutputs) {
                        if (var8.is(var6.getItem())) {
                            return var6;
                        }
                    }
                }
            }

            if (this.recipe != null) {
                if (!var2 && !this.recipe.itemOutputs.isEmpty()) {
                    return this.recipe.itemOutputs.get(0);
                }

                if (var2 && !this.recipe.itemInputs.isEmpty()) {
                    ItemStack[] var9 = this.recipe.itemInputs.get(this.slot % this.recipe.itemInputs.size()).getItems();
                    if (var9.length > 0) {
                        return var9[0];
                    }
                }
            }

            return ItemStack.EMPTY;
        }
    }

    FluidStack fluid(boolean var1) {
        int var2 = var1 ? this.c.type.fluidInputs : 0;
        int var3 = var1 ? this.c.type.fluidOutputs : this.c.type.fluidInputs;

        for (int var4 = 0; var4 < var3; var4++) {
            FluidStack var5 = this.c.tanks[var2 + var4].getFluid();
            if (!var5.isEmpty()) {
                return var5;
            }
        }

        if (this.recipe != null) {
            if (var1 && !this.recipe.fluidOutputs.isEmpty()) {
                return this.recipe.fluidOutputs.get(0);
            }

            if (!var1 && !this.recipe.fluidInputs.isEmpty()) {
                FluidStack[] var6 = this.recipe.fluidInputs.get(0).getFluids();
                if (var6.length > 0) {
                    return var6[0];
                }
            }
        }

        return null;
    }

    static ResourceLocation id(String var0) {
        return ResourceLocation.fromNamespaceAndPath("theoreticalsciences", var0);
    }

    ProcessRenderer.Surface surface(String var1) {
        String var2 = "smooth_stone";
        int var3 = 16777215;
        String var4 = null;
        switch (var1) {
            case "graphite":
            case "ink":
                var2 = "polished_deepslate";
                var3 = 10137545;
                break;
            case "steel":
                var3 = 9676735;
                break;
            case "ceramic":
                var2 = "quartz_block_side";
                break;
            case "rim":
                var2 = "iron_block";
                break;
            case "alloy":
                var2 = "netherite_block";
                break;
            case "gold":
                var2 = "gold_block";
                var3 = 16772019;
                break;
            case "copper":
                var2 = "copper_block";
                break;
            case "lens":
                var2 = "quartz_block_side";
                var3 = 7528169;
                break;
            case "bus":
                var2 = "prismarine_bricks";
                var3 = 10158029;
                break;
            case "ice":
                var2 = "packed_ice";
                break;
            case "rock":
                var2 = "stone";
                break;
            case "solar":
                var2 = "lapis_block";
                var3 = 9613311;
                break;
            case "leaf":
                var2 = "@aureate_leaves";
                break;
            case "bark":
                var2 = "@arbor_heartwood";
                break;
            case "hot":
                var4 = "metallic_hydrogen";
                break;
            case "broth":
                var4 = "primordial_soup";
                break;
            case "plasma":
                var4 = "transcendent_plasma";
                break;
            case "law":
                var4 = "primordial_law";
                break;
            case "feed0":
                var4 = "quintessence";
                break;
            case "feed1":
                var4 = "alkahest";
                break;
            case "feed2":
                var4 = "mathesis";
                break;
            case "feed3":
                var4 = "panacea";
                break;
            case "feed4":
                var4 = "anima_mundi";
                break;
            case "inFluid":
            case "outFluid":
                var4 = this.site != null && this.site.tool().equals("mix") ? "pleroma" : "heavy_water";
        }

        ResourceLocation var5 = var4 != null
            ? id("block/fluid/" + var4 + "_still")
            : (var2.startsWith("@") ? id("block/" + var2.substring(1)) : ResourceLocation.withDefaultNamespace("block/" + var2));
        if (var1.equals("inFluid") || var1.equals("outFluid")) {
            FluidStack var9 = this.fluid(var1.equals("outFluid"));
            if (var9 != null) {
                IClientFluidTypeExtensions var7 = IClientFluidTypeExtensions.of(var9.getFluid());
                ResourceLocation var8 = var7.getStillTexture(var9);
                if (var8 != null) {
                    var5 = var8;
                    var3 = var7.getTintColor(var9);
                }
            }
        }

        switch (var1) {
            case "ink":
                var5 = id("block/cycle/" + this.palette + "_graphite");
                var3 = 6185837;
                break;
            case "steel":
            case "graphite":
            case "ceramic":
            case "alloy":
            case "rim":
            case "gold":
            case "copper":
            case "lens":
            case "solar":
            case "bus":
            case "blade":
            case "grille":
            case "rotor":
            case "rail":
            case "circuit":
            case "iris":
            case "coil":
                var5 = id("block/cycle/" + this.palette + "_" + var1);
                var3 = 16777215;
        }

        TextureAtlasSprite var10 = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(var5);
        SodiumSprites.mark(new TextureAtlasSprite[]{var10});
        return new ProcessRenderer.Surface(var10, var3);
    }

    void vertex(double var1, double var3, double var5, double var7, double var9, float var11) {
        int var12 = this.skin.rgb;
        float var13 = var11 / 255.0F;
        this.mesh
            .addVertex(this.model, (float)var1, (float)var3, (float)var5)
            .setColor((float)(var12 >> 16 & 0xFF) * var13, (float)(var12 >> 8 & 0xFF) * var13, (float)(var12 & 0xFF) * var13, 1.0F)
            .setUv(this.skin.sprite.getU(0.002F + 0.996F * (float)var7), this.skin.sprite.getV(0.002F + 0.996F * (float)var9))
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(15728880)
            .setNormal(0.0F, 1.0F, 0.0F);
    }

    void face(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, float var19) {
        double var20 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
        double var22 = Math.sqrt(var13 * var13 + var15 * var15 + var17 * var17);
        if (!(var20 < 1.0E-5) && !(var22 < 1.0E-5)) {
            for (int var24 = 0; (double)var24 < var20; var24++) {
                for (int var25 = 0; (double)var25 < var22; var25++) {
                    double var26 = Math.min(1.0, var20 - (double)var24);
                    double var28 = Math.min(1.0, var22 - (double)var25);
                    double var30 = var1 + (double)var24 * var7 / var20 + (double)var25 * var13 / var22;
                    double var32 = var3 + (double)var24 * var9 / var20 + (double)var25 * var15 / var22;
                    double var34 = var5 + (double)var24 * var11 / var20 + (double)var25 * var17 / var22;
                    this.vertex(var30, var32, var34, 0.0, 0.0, var19);
                    this.vertex(var30 + var7 * var26 / var20, var32 + var9 * var26 / var20, var34 + var11 * var26 / var20, var26, 0.0, var19);
                    this.vertex(
                        var30 + var7 * var26 / var20 + var13 * var28 / var22,
                        var32 + var9 * var26 / var20 + var15 * var28 / var22,
                        var34 + var11 * var26 / var20 + var17 * var28 / var22,
                        var26,
                        var28,
                        var19
                    );
                    this.vertex(var30 + var13 * var28 / var22, var32 + var15 * var28 / var22, var34 + var17 * var28 / var22, 0.0, var28, var19);
                }
            }
        }
    }

    void machined(double var1, double var3, double var5) {
        double var7 = var1 * 0.5;
        double var9 = var5 * 0.5;
        double var11 = var3 * 0.5;
        double var13 = Math.min(0.13, Math.min(var7, var9) * 0.32);
        double[] var15 = new double[]{-var7 + var13, var7 - var13, var7, var7, var7 - var13, -var7 + var13, -var7, -var7};
        double[] var16 = new double[]{-var9, -var9, -var9 + var13, var9 - var13, var9, var9, var9 - var13, -var9 + var13};

        for (int var17 = 0; var17 < 8; var17++) {
            int var18 = (var17 + 1) % 8;
            this.face(
                var15[var17],
                -var11,
                var16[var17],
                var15[var18] - var15[var17],
                0.0,
                var16[var18] - var16[var17],
                0.0,
                var3,
                0.0,
                (float)(0.78 + 0.16 * Math.cos((double)var17 * Math.PI / 4.0))
            );
        }

        for (byte var25 = -1; var25 <= 1; var25 += 2) {
            float var26 = var25 > 0 ? 1.0F : 0.62F;
            this.face(-var7 + var13, (double)var25 * var11, -var9, var1 - 2.0 * var13, 0.0, 0.0, 0.0, 0.0, var5, var26);

            for (byte var19 = -1; var19 <= 1; var19 += 2) {
                double var20 = (double)var19 * (var7 - var13);
                double var22 = (double)var19 * var7;
                this.face(var20, (double)var25 * var11, -var9 + var13, var22 - var20, 0.0, 0.0, 0.0, 0.0, var5 - 2.0 * var13, var26);

                for (byte var24 = -1; var24 <= 1; var24 += 2) {
                    this.vertex(var20, (double)var25 * var11, (double)var24 * var9, 0.0, 0.0, var26);
                    this.vertex(var22, (double)var25 * var11, (double)var24 * (var9 - var13), var13, var13, var26);
                    this.vertex(var20, (double)var25 * var11, (double)var24 * (var9 - var13), 0.0, var13, var26);
                    this.vertex(var20, (double)var25 * var11, (double)var24 * var9, 0.0, 0.0, var26);
                }
            }
        }
    }

    void cylinder(double var1, double var3, double var5) {
        int var7 = var1 > 0.72 ? 16 : 8;

        for (int var8 = 0; var8 < var7; var8++) {
            double var9 = (double)var8 * (Math.PI * 2) / (double)var7;
            double var11 = (double)(var8 + 1) * (Math.PI * 2) / (double)var7;
            double var13 = Math.cos(var9);
            double var15 = Math.sin(var9);
            double var17 = Math.cos(var11);
            double var19 = Math.sin(var11);
            float var21 = (float)(0.73 + 0.19 * Math.cos(var9 + 0.55));

            for (int var22 = 0; (double)var22 < var3; var22++) {
                double var23 = (double)var22 / var3;
                double var25 = Math.min(1.0, (double)(var22 + 1) / var3);
                double var27 = var1 + (var5 - var1) * var23;
                double var29 = var1 + (var5 - var1) * var25;
                double var31 = Math.min(1.0, (Math.PI * 2) * var1 / (double)var7);
                double var33 = Math.min(1.0, var3 - (double)var22);
                this.vertex(var27 * var13, (double)var22 - var3 * 0.5, var27 * var15, 0.0, var33, var21);
                this.vertex(var27 * var17, (double)var22 - var3 * 0.5, var27 * var19, var31, var33, var21);
                this.vertex(var29 * var17, var25 * var3 - var3 * 0.5, var29 * var19, var31, 0.0, var21);
                this.vertex(var29 * var13, var25 * var3 - var3 * 0.5, var29 * var15, 0.0, 0.0, var21);
            }

            for (int var35 = 0; var35 < 2; var35++) {
                double var36 = var35 == 0 ? var1 : var5;
                double var37 = ((double)var35 - 0.5) * var3;
                float var38 = var35 == 0 ? 0.63F : 1.0F;
                double var28 = Math.min(0.5, var36);
                this.vertex(0.0, var37, 0.0, 0.5, 0.5, var38);
                this.vertex(var13 * var36, var37, var15 * var36, 0.5 + var13 * var28, 0.5 + var15 * var28, var38);
                this.vertex(var17 * var36, var37, var19 * var36, 0.5 + var17 * var28, 0.5 + var19 * var28, var38);
                this.vertex(0.0, var37, 0.0, 0.5, 0.5, var38);
            }
        }
    }

    void wave(double var1, double var3) {
        double var5 = Math.hypot((double)this.site.x() + var1 - 35.0, (double)this.site.z() + var3 - 36.0);
        double var7 = 0.27
            + 0.1 * Math.sin(var5 * 0.53 - this.t * 1.5)
            + 0.19 * WorkCycle.ramp(this.p, 0.08, 0.36) * (1.0 - WorkCycle.ramp(this.p, 0.6, 0.98))
            + 0.075 * Math.cos(var5 * 0.77 + this.p * (Math.PI * 2) * 2.0);
        this.vertex(var1, var7, var3, var1 + 0.5, var3 + 0.5, 1.0F);
    }

    @Override
    public void part(String var1, String var2, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
        if (!var1.equals("stack") || !(this.power < 0.002F)) {
            if (var2.equals("hot") || var2.equals("plasma") || var2.equals("inFluid") || var2.equals("outFluid") || var2.startsWith("feed")) {
                if (this.power < 0.002F) {
                    return;
                }

                var5 -= var11 * (double)(1.0F - this.power) * 0.5;
                var11 *= (double)this.power;
            }

            String var17 = Hardware.model(this.site == null ? "port" : this.site.tool(), var1, var2, var9, var11, var13);
            this.model.set(this.frame).translate((float)var3, (float)var5, (float)var7);
            if (var1.equals("link")) {
                this.model.rotateY((float)(-var15)).rotateZ((float)(0.01 - var13));
                var13 = var9;
            } else if (var1.equals("hinge")) {
                this.model.rotateX((float)var15);
                var1 = "plate";
            } else if (var1.equals("roller")) {
                this.model.rotateZ((float) (Math.PI / 2)).rotateY((float)var15);
                var1 = "round";
            } else {
                this.model.rotateY((float)(-var15));
            }

            if (!var17.isEmpty()) {
                Animations.BakedPart var18 = Animations.mechanism(var17, this.palette, var2.equals("leaf") ? "bud" : var2, this.skinSet);
                if (var18 != null) {
                    this.hardware(var18, var9, var11, var13);
                    return;
                }
            }

            if (var1.equals("stack")) {
                ItemStack var23 = this.item(var2);
                if (!var23.isEmpty()) {
                    this.ps.pushPose();

                    try {
                        this.ps.last().pose().set(this.model);
                        this.ps.last().normal().set(new Matrix3f(this.model));
                        float var24 = (float)(var9 * (double)this.power);
                        this.ps.scale(var24, var24, var24);
                        Minecraft.getInstance()
                            .getItemRenderer()
                            .renderStatic(
                                var23, ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, this.ps, this.buf, Minecraft.getInstance().level, 0
                            );
                    } finally {
                        this.ps.popPose();
                    }
                }
            } else {
                this.skin = this.maps.computeIfAbsent(var2, this::surface);
                this.mesh = this.buf.getBuffer(TYPE);
                switch (var1) {
                    case "water":
                        this.wave(-0.5, -0.5);
                        this.wave(0.5, -0.5);
                        this.wave(0.5, 0.5);
                        this.wave(-0.5, 0.5);
                        break;
                    case "leaf":
                        this.face(-var9 * 0.5, -var11 * 0.5, 0.0, var9, 0.0, 0.0, 0.0, var11, 0.0, 1.0F);
                        this.face(0.0, -var11 * 0.5, -var13 * 0.5, 0.0, 0.0, var13, 0.0, var11, 0.0, 0.86F);
                        break;
                    case "round":
                    case "taper":
                        this.cylinder(var9 * 0.5, var11, var1.equals("round") ? var9 * 0.5 : 0.08 * var9);
                        break;
                    case "plate":
                        if (Math.min(var9, var13) > 0.28 && var11 > 0.06 && !var2.startsWith("feed") && !var2.equals("plasma")) {
                            this.machined(var9, var11, var13);
                        } else {
                            for (byte var20 = -1; var20 <= 1; var20 += 2) {
                                this.face((double)var20 * var9 * 0.5, -var11 * 0.5, -var13 * 0.5, 0.0, 0.0, var13, 0.0, var11, 0.0, var20 == 1 ? 0.78F : 0.65F);
                                this.face(-var9 * 0.5, (double)var20 * var11 * 0.5, -var13 * 0.5, var9, 0.0, 0.0, 0.0, 0.0, var13, var20 == 1 ? 1.0F : 0.58F);
                                this.face(-var9 * 0.5, -var11 * 0.5, (double)var20 * var13 * 0.5, var9, 0.0, 0.0, 0.0, var11, 0.0, var20 == 1 ? 0.83F : 0.9F);
                            }
                        }
                }
            }
        }
    }

    static final class Phase {
        ResourceLocation recipe;
        int value = -1;
        int limit;
        double stamp;
        double rate;
        QHRecipe current;

        double sample(ControllerBlockEntity var1, double var2, double var4, double var6) {
            ResourceLocation var8 = var1.shownRecipe();
            int var9 = var1.getProgress();
            int var10 = var1.getMaxProgress();
            boolean var11 = !Objects.equals(this.recipe, var8);
            if (var11 || this.current == null && var8 != null && var2 - this.stamp > 20.0) {
                this.recipe = var8;
                this.current = null;
                if (var8 != null) {
                    Optional var12 = var1.getLevel().getRecipeManager().byKey(var8);
                    if (var12.isPresent() && ((RecipeHolder)var12.get()).value() instanceof QHRecipe var13) {
                        this.current = var13;
                    }
                }
            }

            if (var11 || this.value != var9 || this.limit != var10 || var2 < this.stamp) {
                this.stamp = var2;
                this.value = var9;
                this.limit = var10;
                this.rate = var1.shownSpeed();
                if (!Double.isFinite(this.rate) || this.rate <= 0.0) {
                    this.rate = 1.0;
                }
            }

            if (var10 > 0 && var8 != null) {
                double var16 = var1.isActive() ? Math.max(0.0, var2 - this.stamp) : 0.0;
                double var17 = ((double)var9 + var16 * this.rate) / (double)var10;
                return (double)var10 / this.rate < 10.0 ? WorkCycle.frac(var4 / 1.4) : WorkCycle.frac(var17);
            } else {
                return WorkCycle.frac(var4 / var6);
            }
        }
    }

    static final class Servo {
        double last = Double.NaN;
        double position;
        double seconds;
        double velocity;
        int palette;
        double period = 6.0;
        double speed;
        JsonObject spec;
        Animations.Skin frame;
        final Map<String, Animations.Skin> skins = new HashMap<>();

        Servo(MultiblockDefinition var1) {
            for (JsonElement var3 : var1.fx) {
                JsonObject var4 = var3.getAsJsonObject();
                if (var4.has("palette")) {
                    if (var4.has("skin")) {
                        JsonObject var5 = var4.getAsJsonObject("skin");
                        String var6 = var5.get("frame").getAsString();
                        String var7 = var5.get("detail").getAsString();
                        this.frame = new Animations.Skin(var6, var7, var6);

                        for (Entry var9 : var5.getAsJsonObject("anchors").entrySet()) {
                            this.skins.put((String)var9.getKey(), new Animations.Skin(var6, var7, ((JsonElement)var9.getValue()).getAsString()));
                        }
                    }

                    this.spec = var4;
                    this.palette = var4.get("palette").getAsInt();
                    this.period = (double)MachineFx.num(var4, "period", 6.0F);
                }
            }
        }

        void advance(ControllerBlockEntity var1, double var2) {
            double var4 = Double.isNaN(this.last) ? 0.0 : Math.max(0.0, Math.min(0.1, (var2 - this.last) / 20.0));
            this.last = var2;
            if (var4 != 0.0) {
                this.speed = Math.max(0.0, Math.min(1.0, this.speed + var4 * (var1.isActive() ? 2.5 : -2.0)));
                this.seconds = this.seconds + var4 * this.speed;
                if (!var1.isActive()) {
                    double var19 = this.position > 0.5 ? 1.0 - this.position : -this.position;
                    this.velocity = this.velocity + (var19 * 6.0 - this.velocity) * (1.0 - Math.exp(-var4 * 9.0));
                    double var8 = Math.max(-0.36, Math.min(0.36, this.velocity)) * var4;
                    if (!(Math.abs(var19) < 1.0E-4) && (!(var8 * var19 > 0.0) || !(Math.abs(var8) >= Math.abs(var19)))) {
                        this.position = WorkCycle.frac(this.position + var8);
                    } else {
                        this.position = this.velocity = 0.0;
                    }
                } else {
                    ProcessRenderer.Phase var6 = ProcessRenderer.cycles.computeIfAbsent(var1, var0 -> new ProcessRenderer.Phase());
                    double var7 = var6.sample(var1, var2, this.seconds, this.period);
                    double var9 = (double)var1.getMaxProgress() / Math.max(0.01, var6.rate) / 20.0;
                    if (var1.shownRecipe() == null || var9 <= 0.0) {
                        var9 = this.period;
                    }

                    double var11 = (double)Math.max(1L, Math.round(var9 / Math.max(4.0, this.period)));
                    if (var9 < 3.5) {
                        var9 = 3.5;
                        var7 = WorkCycle.frac(this.seconds / var9);
                    } else {
                        var7 = WorkCycle.frac(var7 * var11);
                    }

                    double var13 = var7 - this.position;
                    var13 -= Math.floor(var13 + 0.5);
                    double var15 = var11 / var9;
                    double var17 = Math.max(var15 * 0.42, Math.min(0.39, var15 + var13 * 0.72));
                    this.velocity = this.velocity + (var17 - this.velocity) * (1.0 - Math.exp(-var4 * 6.0));
                    this.position = WorkCycle.frac(this.position + var4 * this.velocity);
                }
            }
        }
    }

    static record Surface(TextureAtlasSprite sprite, int rgb) {
    }
}
