// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.animation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.blaze3d.vertex.VertexBuffer.Usage;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.theoreticalsciences.QHConfig;
import com.theoreticalsciences.TheoreticalSciences;
import com.theoreticalsciences.client.render.SodiumSprites;
import com.theoreticalsciences.client.render.animation.StructureAnimation.Part;
import com.theoreticalsciences.client.render.effects.FxSpec;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class Animations {
    public static final RenderType[] LAYERS = new RenderType[]{RenderType.solid(), RenderType.cutoutMipped(), RenderType.cutout(), RenderType.translucent()};
    static final int FULL = 15728880;
    private static final Map<ResourceLocation, StructureAnimation> DEFS = new HashMap<>();
    private static final Map<ResourceLocation, Animations.Baked> BAKED = new HashMap<>();
    private static Boolean cpuOnly;
    private static final Set<ResourceLocation> MISSING = new HashSet<>();
    private static final Direction[] DIRS = Direction.values();
    private static final ResourceLocation HARDWARE = ResourceLocation.fromNamespaceAndPath("theoreticalsciences", "process/hardware");
    private static final Map<Animations.Finish, Animations.BakedPart> hardware = new HashMap<>();

    public static boolean cpuOnly() {
        if (cpuOnly == null) {
            boolean var0;
            try {
                var0 = QHConfig.MOVING_PARTS_COMPAT.get();
            } catch (RuntimeException var2) {
                var0 = false;
            }

            cpuOnly = var0 || ModList.get().isLoaded("sable");
        }

        return cpuOnly;
    }

    public static void reload(ResourceManager var0) {
        release();
        cpuOnly = null;
        MISSING.clear();
        DEFS.clear();
        Map<ResourceLocation, Resource> var1 = var0.listResources("ts_animations", var0x -> var0x.getPath().endsWith(".json"));

        for (Entry<ResourceLocation, Resource> var3 : var1.entrySet()) {
            ResourceLocation var4 = (ResourceLocation)var3.getKey();
            String var5 = var4.getPath().substring("ts_animations/".length(), var4.getPath().length() - 5);
            ResourceLocation var6 = ResourceLocation.fromNamespaceAndPath(var4.getNamespace(), var5);

            try (BufferedReader var7 = ((Resource)var3.getValue()).openAsReader()) {
                DEFS.put(var6, StructureAnimation.parse(var6, JsonParser.parseReader(var7).getAsJsonObject()));
            } catch (Exception var12) {
                TheoreticalSciences.LOGGER.error("Bad structure animation {}: {}", var6, var12.toString());
            }
        }

        TheoreticalSciences.LOGGER.info("Loaded {} structure animations", DEFS.size());
    }

    public static void release() {
        ArrayList<Animations.Baked> var0 = new ArrayList<>(BAKED.values());
        BAKED.clear();
        hardware.clear();
        if (!var0.isEmpty()) {
            RenderSystem.recordRenderCall(() -> {
                for (Animations.Baked var2 : var0) {
                    for (Animations.BakedPart var6 : var2.parts) {
                        for (VertexBuffer var10 : var6.layers) {
                            if (var10 != null) {
                                var10.close();
                            }
                        }
                    }
                }
            });
        }
    }

    public static Set<ResourceLocation> ids() {
        return Collections.unmodifiableSet(DEFS.keySet());
    }

    @Nullable
    public static StructureAnimation get(ResourceLocation var0) {
        return DEFS.get(var0);
    }

    @Nullable
    public static Animations.Baked baked(ResourceLocation var0) {
        Animations.Baked var1 = BAKED.get(var0);
        if (var1 != null) {
            return var1;
        } else {
            StructureAnimation var2 = DEFS.get(var0);
            if (var2 == null) {
                if (MISSING.add(var0)) {
                    TheoreticalSciences.LOGGER
                        .warn("No structure animation called {} (looked for assets/{}/ts_animations/{}.json)", var0, var0.getNamespace(), var0.getPath());
                }

                return null;
            } else {
                Animations.BakedPart[] var3 = new Animations.BakedPart[var2.ordered.size()];

                for (Part var5 : var2.ordered) {
                    try {
                        var3[var5.index] = bake(var5);
                    } catch (RuntimeException var7) {
                        TheoreticalSciences.LOGGER.error("Could not bake part {} of animation {}: {}", var5.id, var0, var7.toString());
                        var3[var5.index] = new Animations.BakedPart();
                    }
                }

                var1 = new Animations.Baked(var2, var3);
                BAKED.put(var0, var1);
                return var1;
            }
        }
    }

    public static Animations.Baked bakeLive(StructureAnimation var0) {
        Animations.BakedPart[] var1 = new Animations.BakedPart[var0.ordered.size()];

        for (Part var3 : var0.ordered) {
            try {
                var1[var3.index] = bake(var3, !cpuOnly());
            } catch (RuntimeException var5) {
                TheoreticalSciences.LOGGER.error("Could not bake moving part {}: {}", var3.id, var5.toString());
                var1[var3.index] = new Animations.BakedPart();
            }
        }

        return new Animations.Baked(var0, var1);
    }

    public static void close(@Nullable Animations.Baked var0) {
        if (var0 != null) {
            RenderSystem.recordRenderCall(() -> {
                for (Animations.BakedPart var4 : var0.parts) {
                    if (var4 != null) {
                        for (VertexBuffer var8 : var4.layers) {
                            if (var8 != null) {
                                var8.close();
                            }
                        }
                    }
                }
            });
        }
    }

    public static int bakedCount() {
        return BAKED.size();
    }

    static Animations.BakedPart bake(Part var0) {
        return bake(var0, true);
    }

    static Animations.BakedPart bake(Part var0, boolean var1) {
        Animations.Builder var2 = new Animations.Builder(var0.pivot, var1);
        JsonObject var3 = var0.source;
        switch (var0.type) {
            case BLOCKS:
                blocks(var2, var3);
                break;
            case MODEL:
                BlockState var7 = state(var3.get("block"));
                Vector3f var9 = StructureAnimation.vec(var3.get("position"), new Vector3f(var0.pivot));
                float var11 = var3.has("scale") ? var3.get("scale").getAsFloat() : 1.0F;
                if (var7 != null) {
                    emitBlock(var2, var7, var9, var11, null, 0, 0, 0);
                }
                break;
            case MESH:
                mesh(var2, var3, var0.pivot);
                break;
            case CELLS:
                HashMap var4 = new HashMap();

                for (Animations.Cell var6 : var0.cells) {
                    var4.put(BlockPos.asLong(var6.x(), var6.y(), var6.z()), var6.state());
                }

                for (Animations.Cell var10 : var0.cells) {
                    emitBlock(
                        var2, var10.state(), new Vector3f((float)var10.x(), (float)var10.y(), (float)var10.z()), 1.0F, var4, var10.x(), var10.y(), var10.z()
                    );
                }
        }

        return var2.finish();
    }

    static void blocks(Animations.Builder var0, JsonObject var1) {
        HashMap var2 = new HashMap();
        if (var1.has("key")) {
            for (Entry var4 : var1.getAsJsonObject("key").entrySet()) {
                if (!((String)var4.getKey()).isEmpty()) {
                    BlockState var5 = state((JsonElement)var4.getValue());
                    if (var5 != null && !var5.isAir()) {
                        var2.put(((String)var4.getKey()).charAt(0), var5);
                    }
                }
            }
        }

        Vector3f var15 = StructureAnimation.vec(var1.get("origin"), new Vector3f());
        int var16 = Math.round(var15.x);
        int var17 = Math.round(var15.y);
        int var6 = Math.round(var15.z);
        HashMap<Long, BlockState> var7 = new HashMap<>();
        JsonArray var8 = var1.has("layers") ? var1.getAsJsonArray("layers") : new JsonArray();

        for (int var9 = 0; var9 < var8.size(); var9++) {
            JsonArray var10 = var8.get(var9).getAsJsonArray();

            for (int var11 = 0; var11 < var10.size(); var11++) {
                String var12 = var10.get(var11).getAsString();

                for (int var13 = 0; var13 < var12.length(); var13++) {
                    BlockState var14 = (BlockState)var2.get(var12.charAt(var13));
                    if (var14 != null) {
                        var7.put(BlockPos.asLong(var16 + var13, var17 + var9, var6 + var11), var14);
                    }
                }
            }
        }

        for (Entry<Long, BlockState> var19 : var7.entrySet()) {
            BlockPos var20 = BlockPos.of((Long)var19.getKey());
            emitBlock(
                var0,
                (BlockState)var19.getValue(),
                new Vector3f((float)var20.getX(), (float)var20.getY(), (float)var20.getZ()),
                1.0F,
                var7,
                var20.getX(),
                var20.getY(),
                var20.getZ()
            );
        }
    }

    @Nullable
    static BlockState state(@Nullable JsonElement var0) {
        if (var0 == null || var0.isJsonNull()) {
            return null;
        } else if (var0.isJsonArray()) {
            return var0.getAsJsonArray().isEmpty() ? null : state(var0.getAsJsonArray().get(0));
        } else {
            String var1 = var0.isJsonObject() ? var0.getAsJsonObject().get("block").getAsString() : var0.getAsString();

            try {
                return BlockStateParser.parseForBlock(BuiltInRegistries.BLOCK.asLookup(), var1, false).blockState();
            } catch (Exception var5) {
                ResourceLocation var3 = ResourceLocation.tryParse(var1);
                Block var4 = var3 == null ? Blocks.AIR : BuiltInRegistries.BLOCK.get(var3);
                if (var4 == Blocks.AIR) {
                    TheoreticalSciences.LOGGER.warn("Structure animation: unknown block {}", var1);
                }

                return var4 == Blocks.AIR ? null : var4.defaultBlockState();
            }
        }
    }

    static float shade(@Nullable Direction var0) {
        if (var0 == null) {
            return 1.0F;
        } else {
            return switch (var0) {
                case DOWN -> 0.5F;
                case UP -> 1.0F;
                case NORTH, SOUTH -> 0.8F;
                default -> 0.6F;
            };
        }
    }

    static int layerOf(RenderType var0) {
        if (var0 == RenderType.translucent()) {
            return 3;
        } else if (var0 == RenderType.cutout()) {
            return 2;
        } else {
            return var0 == RenderType.cutoutMipped() ? 1 : 0;
        }
    }

    static void emitBlock(
        Animations.Builder var0, BlockState var1, Vector3f var2, float var3, @Nullable Map<Long, BlockState> var4, int var5, int var6, int var7
    ) {
        BlockRenderDispatcher var8 = Minecraft.getInstance().getBlockRenderer();
        BakedModel var9 = var8.getBlockModel(var1);
        RandomSource var10 = RandomSource.create(42L);
        PoseStack var11 = new PoseStack();
        var11.translate(var2.x, var2.y, var2.z);
        var11.scale(var3, var3, var3);
        var11.translate(-0.5F, -0.5F, -0.5F);
        float var12 = 0.866F * var3;
        var0.reach(var2.x + var12, var2.y + var12, var2.z + var12);
        var0.reach(var2.x - var12, var2.y - var12, var2.z - var12);
        byte var13 = -1;

        for (RenderType var15 : var9.getRenderTypes(var1, var10, ModelData.EMPTY)) {
            int var16 = layerOf(var15);

            for (int var17 = 0; var17 <= DIRS.length; var17++) {
                Direction var18 = var17 < DIRS.length ? DIRS[var17] : null;
                if (var18 != null && var4 != null) {
                    BlockState var19 = (BlockState)var4.get(BlockPos.asLong(var5 + var18.getStepX(), var6 + var18.getStepY(), var7 + var18.getStepZ()));
                    if (var19 != null
                        && (
                            var1.skipRendering(var19, var18)
                                || var19.canOcclude() && Block.isShapeFullBlock(var19.getOcclusionShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO))
                        )) {
                        continue;
                    }
                }

                var10.setSeed(42L);

                for (BakedQuad var20 : var9.getQuads(var1, var18, var10, ModelData.EMPTY, var15)) {
                    var0.sprites.add(var20.getSprite());
                    int var21 = var13;
                    if (var20.isTinted()) {
                        try {
                            var21 = Minecraft.getInstance().getBlockColors().getColor(var1, null, null, var20.getTintIndex());
                        } catch (RuntimeException var26) {
                            var21 = -1;
                        }
                    }

                    float var22 = 1.0F;
                    float var23 = 1.0F;
                    float var24 = 1.0F;
                    if (var21 != -1) {
                        var22 = (float)(var21 >> 16 & 0xFF) / 255.0F;
                        var23 = (float)(var21 >> 8 & 0xFF) / 255.0F;
                        var24 = (float)(var21 & 0xFF) / 255.0F;
                    }

                    float var25 = var20.isShade() ? shade(var20.getDirection()) : 1.0F;
                    var0.get(var16)
                        .putBulkData(
                            var11.last(),
                            var20,
                            new float[]{var25, var25, var25, var25},
                            var22,
                            var23,
                            var24,
                            1.0F,
                            new int[]{15728880, 15728880, 15728880, 15728880},
                            OverlayTexture.NO_OVERLAY,
                            false
                        );
                    var0.quads++;
                }
            }
        }
    }

    static void mesh(Animations.Builder var0, JsonObject var1, Vector3f var2) {
        if (var1.has("facets")) {
            facets(var0, var1, 0, "steel", null);
        } else {
            String var3 = var1.has("shape") ? var1.get("shape").getAsString().toLowerCase(Locale.ROOT) : "hoop";
            ResourceLocation var4 = ResourceLocation.tryParse(
                var1.has("texture") ? var1.get("texture").getAsString() : "theoreticalsciences:block/neutronium_block"
            );
            TextureAtlasSprite var5 = Minecraft.getInstance().getModelManager().getAtlas(TextureAtlas.LOCATION_BLOCKS).getSprite(var4);
            var0.sprites.add(var5);
            int var6 = FxSpec.parseColor(var1.has("color") ? var1.get("color").getAsString() : null, 16777215);
            boolean var7 = var1.has("translucent") && var1.get("translucent").getAsBoolean();
            VertexConsumer var8 = var0.get(var7 ? 3 : 0);
            if (var3.equals("box")) {
                Vector3f var32 = StructureAnimation.vec(var1.get("from"), new Vector3f(-0.5F));
                Vector3f var33 = StructureAnimation.vec(var1.get("to"), new Vector3f(0.5F));
                box(var0, var8, var5, var6, var32, var33);
            } else {
                Vector3f var9 = StructureAnimation.vec(var1.get("centre"), StructureAnimation.vec(var1.get("center"), new Vector3f(var2)));
                Vector3f var10 = StructureAnimation.axis(var1.get("axis"));
                float var11 = var1.has("inner_radius") ? var1.get("inner_radius").getAsFloat() : 4.0F;
                float var12 = var1.has("outer_radius") ? var1.get("outer_radius").getAsFloat() : var11 + 1.0F;
                float var13 = (var1.has("height") ? var1.get("height").getAsFloat() : 1.0F) / 2.0F;
                int var14 = var1.has("segments") ? Mth.clamp(var1.get("segments").getAsInt(), 8, 512) : Mth.clamp((int)(var12 / 2.0F), 24, 128);
                Vector3f var15 = Math.abs(var10.y) < 0.9F
                    ? new Vector3f(0.0F, 1.0F, 0.0F).cross(var10).normalize()
                    : new Vector3f(1.0F, 0.0F, 0.0F).cross(var10).normalize();
                Vector3f var16 = new Vector3f(var10).cross(var15).normalize();
                float var17 = var1.has("tile") ? var1.get("tile").getAsFloat() : 1.0F;
                int var18 = Math.max(1, Math.round(2.0F * var13 / var17));
                int var19 = Math.max(1, Math.round((var12 - var11) / var17));

                for (int var20 = 0; var20 < var14; var20++) {
                    float var21 = (float) (Math.PI * 2) * (float)var20 / (float)var14;
                    float var22 = (float) (Math.PI * 2) * (float)(var20 + 1) / (float)var14;
                    int var23 = Math.max(1, Math.round(var12 * (var22 - var21) / var17));

                    for (int var24 = 0; var24 < var23; var24++) {
                        float var25 = Mth.lerp((float)var24 / (float)var23, var21, var22);
                        float var26 = Mth.lerp((float)(var24 + 1) / (float)var23, var21, var22);
                        Vector3f var27 = dir(var15, var16, var25);
                        Vector3f var28 = dir(var15, var16, var26);

                        for (int var29 = 0; var29 < var18; var29++) {
                            float var30 = -var13 + 2.0F * var13 * (float)var29 / (float)var18;
                            float var31 = -var13 + 2.0F * var13 * (float)(var29 + 1) / (float)var18;
                            quad(
                                var0,
                                var8,
                                var5,
                                var6,
                                0.7F,
                                pt(var9, var27, var12, var10, var30),
                                pt(var9, var28, var12, var10, var30),
                                pt(var9, var28, var12, var10, var31),
                                pt(var9, var27, var12, var10, var31)
                            );
                            quad(
                                var0,
                                var8,
                                var5,
                                var6,
                                0.6F,
                                pt(var9, var28, var11, var10, var30),
                                pt(var9, var27, var11, var10, var30),
                                pt(var9, var27, var11, var10, var31),
                                pt(var9, var28, var11, var10, var31)
                            );
                        }

                        for (int var34 = 0; var34 < var19; var34++) {
                            float var35 = Mth.lerp((float)var34 / (float)var19, var11, var12);
                            float var36 = Mth.lerp((float)(var34 + 1) / (float)var19, var11, var12);
                            quad(
                                var0,
                                var8,
                                var5,
                                var6,
                                1.0F,
                                pt(var9, var27, var35, var10, var13),
                                pt(var9, var27, var36, var10, var13),
                                pt(var9, var28, var36, var10, var13),
                                pt(var9, var28, var35, var10, var13)
                            );
                            quad(
                                var0,
                                var8,
                                var5,
                                var6,
                                0.5F,
                                pt(var9, var28, var35, var10, -var13),
                                pt(var9, var28, var36, var10, -var13),
                                pt(var9, var27, var36, var10, -var13),
                                pt(var9, var27, var35, var10, -var13)
                            );
                        }
                    }
                }
            }
        }
    }

    private static Vector3f dir(Vector3f var0, Vector3f var1, float var2) {
        return new Vector3f(var0).mul(Mth.cos(var2)).add(new Vector3f(var1).mul(Mth.sin(var2)));
    }

    private static Vector3f pt(Vector3f var0, Vector3f var1, float var2, Vector3f var3, float var4) {
        return new Vector3f(var0).add(new Vector3f(var1).mul(var2)).add(new Vector3f(var3).mul(var4));
    }

    static void box(Animations.Builder var0, VertexConsumer var1, TextureAtlasSprite var2, int var3, Vector3f var4, Vector3f var5) {
        float var6 = Math.min(var4.x, var5.x);
        float var7 = Math.min(var4.y, var5.y);
        float var8 = Math.min(var4.z, var5.z);
        float var9 = Math.max(var4.x, var5.x);
        float var10 = Math.max(var4.y, var5.y);
        float var11 = Math.max(var4.z, var5.z);
        quad(
            var0,
            var1,
            var2,
            var3,
            1.0F,
            new Vector3f(var6, var10, var8),
            new Vector3f(var6, var10, var11),
            new Vector3f(var9, var10, var11),
            new Vector3f(var9, var10, var8)
        );
        quad(
            var0,
            var1,
            var2,
            var3,
            0.5F,
            new Vector3f(var6, var7, var11),
            new Vector3f(var6, var7, var8),
            new Vector3f(var9, var7, var8),
            new Vector3f(var9, var7, var11)
        );
        quad(
            var0,
            var1,
            var2,
            var3,
            0.8F,
            new Vector3f(var6, var7, var8),
            new Vector3f(var6, var10, var8),
            new Vector3f(var9, var10, var8),
            new Vector3f(var9, var7, var8)
        );
        quad(
            var0,
            var1,
            var2,
            var3,
            0.8F,
            new Vector3f(var9, var7, var11),
            new Vector3f(var9, var10, var11),
            new Vector3f(var6, var10, var11),
            new Vector3f(var6, var7, var11)
        );
        quad(
            var0,
            var1,
            var2,
            var3,
            0.6F,
            new Vector3f(var6, var7, var11),
            new Vector3f(var6, var10, var11),
            new Vector3f(var6, var10, var8),
            new Vector3f(var6, var7, var8)
        );
        quad(
            var0,
            var1,
            var2,
            var3,
            0.6F,
            new Vector3f(var9, var7, var8),
            new Vector3f(var9, var10, var8),
            new Vector3f(var9, var10, var11),
            new Vector3f(var9, var7, var11)
        );
    }

    static void quad(
        Animations.Builder var0, VertexConsumer var1, TextureAtlasSprite var2, int var3, float var4, Vector3f var5, Vector3f var6, Vector3f var7, Vector3f var8
    ) {
        int var9 = (int)((float)(var3 >> 16 & 0xFF) * var4);
        int var10 = (int)((float)(var3 >> 8 & 0xFF) * var4);
        int var11 = (int)((float)(var3 & 0xFF) * var4);
        int var12 = 0xFF000000 | var9 << 16 | var10 << 8 | var11;
        Vector3f var13 = new Vector3f(var6).sub(var5).cross(new Vector3f(var7).sub(var6)).normalize();
        float var14 = var2.getU0();
        float var15 = var2.getU1();
        float var16 = var2.getV0();
        float var17 = var2.getV1();
        var1.addVertex(var5.x, var5.y, var5.z, var12, var14, var17, OverlayTexture.NO_OVERLAY, 15728880, var13.x, var13.y, var13.z);
        var1.addVertex(var6.x, var6.y, var6.z, var12, var15, var17, OverlayTexture.NO_OVERLAY, 15728880, var13.x, var13.y, var13.z);
        var1.addVertex(var7.x, var7.y, var7.z, var12, var15, var16, OverlayTexture.NO_OVERLAY, 15728880, var13.x, var13.y, var13.z);
        var1.addVertex(var8.x, var8.y, var8.z, var12, var14, var16, OverlayTexture.NO_OVERLAY, 15728880, var13.x, var13.y, var13.z);

        for (Vector3f var21 : new Vector3f[]{var5, var6, var7, var8}) {
            var0.reach(var21.x, var21.y, var21.z);
        }

        var0.quads++;
    }

    public static Animations.BakedPart mechanism(String var0, int var1, String var2, Animations.Skin var3) {
        StructureAnimation var4 = DEFS.get(HARDWARE);
        return var4 == null ? null : hardware.computeIfAbsent(new Animations.Finish(var0, var1, var2, var3), var5 -> {
            for (Part var7 : var4.parts) {
                if (var7.id.equals(var0)) {
                    Animations.Builder var8 = new Animations.Builder(var7.pivot, false);
                    facets(var8, var7.source, var1, var2, var3);
                    return var8.finish();
                }
            }

            return null;
        });
    }

    static void facets(Animations.Builder var0, JsonObject var1, int var2, String var3, Animations.Skin var4) {
        TextureAtlas var5 = Minecraft.getInstance().getModelManager().getAtlas(TextureAtlas.LOCATION_BLOCKS);
        HashMap<String, TextureAtlasSprite> var6 = new HashMap<>();

        for (JsonElement var8 : var1.getAsJsonArray("facets")) {
            JsonArray var9 = var8.getAsJsonArray();
            String var10 = var9.get(0).getAsString();
            boolean var11 = var10.equals("@");
            if (var11) {
                var10 = var3;
            }

            String var12 = var4 == null ? null : var4.resolve(var10);
            if (var11 && var12 != null && !var10.equals("gold") && !var10.equals("copper")) {
                var12 = var4.mount();
            }

            String var13 = var12 == null ? "cycle/" + var2 + "_" + var10 : var12;
            TextureAtlasSprite var14 = var6.computeIfAbsent(
                var13, var1x -> var5.getSprite(ResourceLocation.fromNamespaceAndPath("theoreticalsciences", "block/" + var1x))
            );
            var0.sprites.add(var14);
            boolean var15 = var10.equals("arc") || var10.equals("optic") || var10.equals("bus");
            VertexConsumer var16 = var0.get(var15 ? 1 : 0);
            Vector3f[] var17 = new Vector3f[4];

            for (int var18 = 0; var18 < 4; var18++) {
                var17[var18] = new Vector3f(var9.get(1 + 5 * var18).getAsFloat(), var9.get(2 + 5 * var18).getAsFloat(), var9.get(3 + 5 * var18).getAsFloat());
            }

            Vector3f var24 = new Vector3f(var17[1]).sub(var17[0]).cross(new Vector3f(var17[2]).sub(var17[0])).normalize();
            int var19 = var15 ? 255 : Math.round(211.0F + 27.0F * var24.y - 12.0F * var24.x + 9.0F * var24.z);
            if (var12 != null) {
                float var20 = switch (var10) {
                    case "seam", "graphite" -> 0.59F;
                    case "alloy" -> 0.8F;
                    case "ceramic", "rim" -> 1.14F;
                    default -> 1.0F;
                };
                var19 = Math.min(255, Math.round((float)var19 * var20));
            }

            for (int var25 = 0; var25 < 4; var25++) {
                Vector3f var21 = var17[var25];
                float var26 = 0.002F + 0.996F * var9.get(4 + var25 * 5).getAsFloat();
                float var23 = 0.002F + 0.996F * var9.get(5 + var25 * 5).getAsFloat();
                var16.addVertex(var21.x, var21.y, var21.z)
                    .setColor(var19, var19, var19, 255)
                    .setUv(var14.getU(var26), var14.getV(var23))
                    .setNormal(var24.x, var24.y, var24.z);
                var0.reach(var21.x, var21.y, var21.z);
            }

            var0.quads++;
        }
    }

    private Animations() {
    }

    public static final class Baked {
        public final StructureAnimation anim;
        public final Animations.BakedPart[] parts;
        public final float extent;
        public final int quads;

        Baked(StructureAnimation var1, Animations.BakedPart[] var2) {
            this.anim = var1;
            this.parts = var2;
            float var3 = 0.0F;
            int var4 = 0;

            for (Part var6 : var1.ordered) {
                Animations.BakedPart var7 = var2[var6.index];
                float var8 = var7.radius;
                Part var9 = var6;

                while (var9 != null) {
                    Part var10 = var9.parent;
                    var8 += var10 == null ? var9.pivot.length() : new Vector3f(var9.pivot).sub(var10.pivot).length();
                    var9 = var10;
                }

                var3 = Math.max(var3, var8);
                var4 += var7.quads;
            }

            this.extent = var3;
            this.quads = var4;
        }
    }

    public static final class BakedPart {
        public final VertexBuffer[] layers = new VertexBuffer[Animations.LAYERS.length];
        public final Animations.Rec[] cpu = new Animations.Rec[Animations.LAYERS.length];
        public int quads;
        public float radius;
        public TextureAtlasSprite[] animated;
    }

    private static final class Builder {
        final Animations.Rec[] rec = new Animations.Rec[Animations.LAYERS.length];
        final Vector3f pivot;
        final boolean gpu;
        float radius;
        int quads;
        final Set<TextureAtlasSprite> sprites = new HashSet<>();

        Builder(Vector3f var1, boolean var2) {
            this.pivot = var1;
            this.gpu = var2;
        }

        VertexConsumer get(int var1) {
            if (this.rec[var1] == null) {
                this.rec[var1] = new Animations.Rec();
            }

            return this.rec[var1];
        }

        void reach(float var1, float var2, float var3) {
            float var4 = var1 - this.pivot.x;
            float var5 = var2 - this.pivot.y;
            float var6 = var3 - this.pivot.z;
            this.radius = Math.max(this.radius, Mth.sqrt(var4 * var4 + var5 * var5 + var6 * var6));
        }

        Animations.BakedPart finish() {
            Animations.BakedPart var1 = new Animations.BakedPart();

            for (int var2 = 0; var2 < Animations.LAYERS.length; var2++) {
                Animations.Rec var3 = this.rec[var2];
                if (var3 != null && var3.n != 0) {
                    if (!this.gpu || Animations.cpuOnly()) {
                        var1.cpu[var2] = var3;
                    }

                    if (this.gpu) {
                        try (ByteBufferBuilder var4 = new ByteBufferBuilder(var3.n * DefaultVertexFormat.BLOCK.getVertexSize() + 256)) {
                            BufferBuilder var5 = new BufferBuilder(var4, Mode.QUADS, DefaultVertexFormat.BLOCK);

                            for (int var6 = 0; var6 < var3.n; var6++) {
                                int var7 = var6 * 9;
                                var5.addVertex(
                                    var3.v[var7],
                                    var3.v[var7 + 1],
                                    var3.v[var7 + 2],
                                    Float.floatToRawIntBits(var3.v[var7 + 3]),
                                    var3.v[var7 + 4],
                                    var3.v[var7 + 5],
                                    OverlayTexture.NO_OVERLAY,
                                    15728880,
                                    var3.v[var7 + 6],
                                    var3.v[var7 + 7],
                                    var3.v[var7 + 8]
                                );
                            }

                            MeshData var11 = var5.build();
                            if (var11 != null) {
                                VertexBuffer var12 = new VertexBuffer(Usage.STATIC);
                                var12.bind();
                                var12.upload(var11);
                                VertexBuffer.unbind();
                                var1.layers[var2] = var12;
                            }
                        }
                    }
                }
            }

            var1.quads = this.quads;
            var1.radius = this.radius;
            TextureAtlasSprite[] var10 = this.sprites.stream().filter(SodiumSprites::animated).toArray(TextureAtlasSprite[]::new);
            if (var10.length > 0) {
                var1.animated = var10;
            }

            return var1;
        }
    }

    public static record Cell(int x, int y, int z, BlockState state) {
    }

    private static record Finish(String part, int palette, String surface, Animations.Skin skin) {
    }

    public static final class Rec implements VertexConsumer {
        public float[] v = new float[576];
        public int n;

        @Override
        public VertexConsumer addVertex(float var1, float var2, float var3) {
            if ((this.n + 1) * 9 > this.v.length) {
                this.v = Arrays.copyOf(this.v, this.v.length * 2);
            }

            int var4 = this.n * 9;
            this.v[var4] = var1;
            this.v[var4 + 1] = var2;
            this.v[var4 + 2] = var3;
            this.v[var4 + 3] = Float.intBitsToFloat(-1);
            this.v[var4 + 7] = 0.0F;
            this.v[var4 + 8] = 1.0F;
            this.n++;
            return this;
        }

        @Override
        public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
            this.v[(this.n - 1) * 9 + 3] = Float.intBitsToFloat((var4 & 0xFF) << 24 | (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | var3 & 0xFF);
            return this;
        }

        @Override
        public VertexConsumer setUv(float var1, float var2) {
            this.v[(this.n - 1) * 9 + 4] = var1;
            this.v[(this.n - 1) * 9 + 5] = var2;
            return this;
        }

        @Override
        public VertexConsumer setUv1(int var1, int var2) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int var1, int var2) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float var1, float var2, float var3) {
            this.v[(this.n - 1) * 9 + 6] = var1;
            this.v[(this.n - 1) * 9 + 7] = var2;
            this.v[(this.n - 1) * 9 + 8] = var3;
            return this;
        }

        public void emit(VertexConsumer var1, Pose var2, int var3, int var4) {
            Matrix4f var5 = var2.pose();

            for (int var6 = 0; var6 < this.n; var6++) {
                int var7 = var6 * 9;
                int var8 = Float.floatToRawIntBits(this.v[var7 + 3]);
                var1.addVertex(var5, this.v[var7], this.v[var7 + 1], this.v[var7 + 2])
                    .setColor(var8 >> 16 & 0xFF, var8 >> 8 & 0xFF, var8 & 0xFF, var8 >>> 24 & 0xFF)
                    .setUv(this.v[var7 + 4], this.v[var7 + 5])
                    .setOverlay(var4)
                    .setLight(var3)
                    .setNormal(var2, this.v[var7 + 6], this.v[var7 + 7], this.v[var7 + 8]);
            }
        }
    }

    public static record Skin(String frame, String detail, String mount) {
        String resolve(String var1) {
            return switch (var1) {
                case "steel", "alloy", "graphite", "ceramic", "seam", "rim" -> this.frame;
                case "gold", "copper", "inductor" -> this.detail;
                case "solar", "lens", "housing" -> this.mount;
                default -> null;
            };
        }
    }
}
