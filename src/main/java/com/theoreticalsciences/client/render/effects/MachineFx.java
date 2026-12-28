// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.blaze3d.vertex.PoseStack;
import com.theoreticalsciences.client.render.effects.EndgameFx.Ctx;
import com.theoreticalsciences.machine.ControllerBlockEntity;
import com.theoreticalsciences.multiblock.MultiblockDefinition;
import com.theoreticalsciences.recipe.QHRecipe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class MachineFx {
    private static final Map<MultiblockDefinition, List<MachineFx.Entry>> PARSED = new WeakHashMap<>();
    private static final Map<Object, float[]> HEAT = new WeakHashMap<>();
    private static final Map<String, Integer> COLOURS = new ConcurrentHashMap<>();
    private static final Map<MultiblockDefinition, Float> REACH = new WeakHashMap<>();
    private static MultiblockDefinition lastDef;

    private static JsonObject numbersParsed(JsonObject var0) {
        JsonObject var1 = new JsonObject();

        for (Map.Entry<String, JsonElement> var3 : var0.entrySet()) {
            JsonElement var4 = (JsonElement)var3.getValue();
            if (var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isNumber()) {
                var4 = new JsonPrimitive(var4.getAsDouble());
            }

            var1.add((String)var3.getKey(), (JsonElement)var4);
        }

        return var1;
    }

    static List<MachineFx.Entry> entries(MultiblockDefinition var0) {
        return PARSED.computeIfAbsent(var0, var0x -> {
            ArrayList var1 = new ArrayList();

            for (JsonElement var3 : var0x.fx) {
                JsonObject var4 = var3.getAsJsonObject();
                ArrayList var5 = new ArrayList();
                if (var4.has("points")) {
                    for (JsonElement var7 : var4.getAsJsonArray("points")) {
                        JsonArray var8 = var7.getAsJsonArray();
                        var5.add(new Vec3(var8.get(0).getAsDouble(), var8.get(1).getAsDouble(), var8.get(2).getAsDouble()));
                    }
                }

                ArrayList var12 = new ArrayList();
                if (var4.has("chars")) {
                    String var13 = var4.get("chars").getAsString();

                    for (int var15 = 0; var15 < var0x.layers.size(); var15++) {
                        for (int var9 = 0; var9 < var0x.layers.get(var15).size(); var9++) {
                            String var10 = var0x.layers.get(var15).get(var9);

                            for (int var11 = 0; var11 < var10.length(); var11++) {
                                if (var13.indexOf(var10.charAt(var11)) >= 0) {
                                    var12.add(new BlockPos(var11, var15, var9));
                                }
                            }
                        }
                    }
                }

                ArrayList var14 = new ArrayList();
                if (var4.has("blocks")) {
                    for (JsonElement var17 : var4.getAsJsonArray("blocks")) {
                        Block var18 = BuiltInRegistries.BLOCK.get(ResourceLocation.parse(var17.getAsString()));
                        if (var18 != Blocks.AIR) {
                            var14.add(var18.defaultBlockState());
                        }
                    }
                }

                if (var14.isEmpty()) {
                    var14.add(Blocks.OBSIDIAN.defaultBlockState());
                }

                var1.add(new MachineFx.Entry(var4.has("type") ? var4.get("type").getAsString() : "", numbersParsed(var4), var5, var12, List.copyOf(var14)));
            }

            return var1;
        });
    }

    static int col(JsonObject var0, String var1, int var2) {
        if (!var0.has(var1)) {
            return var2;
        } else {
            String var3 = var0.get(var1).getAsString();
            Integer var4 = COLOURS.get(var3);
            if (var4 == null) {
                int var5 = FxSpec.parseColor(var3, Integer.MIN_VALUE);
                var4 = var5;
                COLOURS.put(var3, var4);
            }

            return var4 == Integer.MIN_VALUE ? var2 : var4;
        }
    }

    static float num(JsonObject var0, String var1, float var2) {
        return var0.has(var1) ? var0.get(var1).getAsFloat() : var2;
    }

    static Vec3 world(MultiblockDefinition var0, Vec3 var1, Direction var2, double var3, double var5, double var7) {
        return FxFrame.toWorld(var1, var2, var3 - (double)var0.cx, var5 - (double)var0.cy, var7 - (double)var0.cz);
    }

    public static boolean has(ControllerBlockEntity var0) {
        MultiblockDefinition var1 = var0.definition();
        return var1 != null && !var1.fx.isEmpty();
    }

    public static float reach(ControllerBlockEntity var0) {
        MultiblockDefinition var1 = var0.definition();
        if (var1 != null && !var1.layers.isEmpty()) {
            Float var2 = REACH.get(var1);
            if (var2 != null) {
                return var2;
            } else {
                int var3 = 0;
                int var4 = var1.layers.size();
                int var5 = 0;

                for (List<String> var7 : var1.layers) {
                    var5 = Math.max(var5, var7.size());

                    for (String var9 : var7) {
                        var3 = Math.max(var3, var9.length());
                    }
                }

                float var10 = (float)Math.sqrt((double)(var3 * var3 + var4 * var4 + var5 * var5)) + 4.0F;
                REACH.put(var1, var10);
                return var10;
            }
        } else {
            return 0.0F;
        }
    }

    public static void drawOpaque(
        FxFrame var0, ControllerBlockEntity var1, Vec3 var2, Direction var3, float var4, long var5, PoseStack var7, MultiBufferSource var8, float var9
    ) {
        MultiblockDefinition var10 = var1.definition();
        if (var10 != null && !(var4 <= 0.002F)) {
            Matrix4f var11 = var0.machine(var2, var3);
            lastDef = var10;
            Vector3f var12 = new Vector3f((float)(var10.ex - (double)var10.cx), (float)(var10.ey - (double)var10.cy), (float)(var10.ez - (double)var10.cz));

            for (MachineFx.Entry var14 : entries(var10)) {
                String var15 = var14.type;
                switch (var15) {
                    case "process_model":
                        break;
                    case "star":
                        StarEffect.drawSurface(var0, var11, at(var14.o, var12), num(var14.o, "radius", 3.0F), col(var14.o, "color", 16747050), var4);
                        break;
                    case "shell":
                        SpaceShellEffect.draw(var0, var11, at(var14.o, var12), num(var14.o, "radius", 8.0F), col(var14.o, "color", 8413439), var4);
                        break;
                    case "orbiters":
                        List var22 = var14.orbiterBlocks();
                        float var23 = num(var14.o, "inner", 3.0F);
                        float var24 = num(var14.o, "outer", var23 + 4.0F);
                        OrbiterEffect.draw(
                            var7,
                            var0.machineLocal(var2, var3),
                            var8,
                            at(var14.o, var12),
                            Math.min(16, (int)num(var14.o, "count", 8.0F)),
                            var23,
                            var24,
                            var22,
                            var5,
                            var9,
                            var4
                        );
                        break;
                    case "universe":
                        float var21 = num(var14.o, "radius", 4.0F);
                        SpaceShellEffect.draw(var0, var11, var12, var21, col(var14.o, "color", 8413439), var4);
                        StarEffect.drawSurface(var0, var11, var12, var21 * 0.1F, 16767120, var4);
                        break;
                    case "bubbles":
                        for (int var17 = 0; var17 < var14.points.size(); var17++) {
                            MachineFx.Bubble var18 = bubble(var14, var17, var0.time, var5);
                            if (!(var18.r <= 0.02F)) {
                                Vec3 var19 = var14.points.get(var17);
                                Vector3f var20 = new Vector3f(
                                    (float)(var19.x - (double)var10.cx + (double)var18.dx),
                                    (float)(var19.y - (double)var10.cy + (double)var18.dy),
                                    (float)(var19.z - (double)var10.cz + (double)var18.dz)
                                );
                                SpaceShellEffect.draw(var0, var11, var20, var18.r, col(var14.o, "color", 8454112), var4 * var18.a);
                            }
                        }
                        break;
                    default:
                        if (EndgameFx.TYPES.contains(var14.type)) {
                            EndgameFx.drawOpaque(var14.type, var14.o, var0, var11, var10, var12, var4, var5);
                        }
                }
            }
        }
    }

    static Vector3f at(JsonObject var0, Vector3f var1) {
        if (!var0.has("at")) {
            return var1;
        } else {
            JsonArray var2 = var0.getAsJsonArray("at");
            return new Vector3f(var2.get(0).getAsFloat(), var2.get(1).getAsFloat(), var2.get(2).getAsFloat())
                .sub(lastDef == null ? 0.0F : (float)lastDef.cx, lastDef == null ? 0.0F : (float)lastDef.cy, lastDef == null ? 0.0F : (float)lastDef.cz);
        }
    }

    static MachineFx.Bubble bubble(MachineFx.Entry var0, int var1, float var2, long var3) {
        float var5 = num(var0.o, "period", 9.0F);
        float var6 = num(var0.o, "rise", 6.0F);
        float var7 = num(var0.o, "size", 0.9F);
        float var8 = (float)(((double)var1 * 0.6180339887 + (double)(var3 & 255L) / 255.0) % 1.0);
        float var9 = (var2 / var5 + var8) % 1.0F;
        float var11 = 0.0F;
        float var12 = 1.0F;
        float var10;
        if (var9 < 0.35F) {
            var10 = var7 * smooth(var9 / 0.35F);
        } else {
            float var13 = (var9 - 0.35F) / 0.65F;
            var10 = var7 * (1.0F + 0.25F * var13);
            var11 = var6 * var13 * var13 * (3.0F - 2.0F * var13) + var10;
            var12 = 1.0F - smooth((var13 - 0.7F) / 0.3F);
        }

        float var14 = (float)Math.sin((double)var2 * 0.7 + (double)var1 * 2.1) * 0.4F * (float)(var9 > 0.35F ? 1 : 0);
        return new MachineFx.Bubble(
            var10, var14, var11, (float)Math.cos((double)var2 * 0.6 + (double)var1 * 1.3) * 0.4F * (float)(var9 > 0.35F ? 1 : 0), Math.max(0.0F, var12)
        );
    }

    static float smooth(float var0) {
        var0 = Math.max(0.0F, Math.min(1.0F, var0));
        return var0 * var0 * (3.0F - 2.0F * var0);
    }

    public static void drawLight(
        FxFrame var0,
        ControllerBlockEntity var1,
        final Vec3 var2,
        final Direction var3,
        final float var4,
        boolean var5,
        double var6,
        PoseStack var8,
        MultiBufferSource var9,
        long var10
    ) {
        final MultiblockDefinition var12 = var1.definition();
        if (var12 != null) {
            float[] var13 = HEAT.computeIfAbsent(var1, var0x -> new float[1]);
            var13[0] = var5 ? Math.min(1.0F, var13[0] + (float)var6 / 10.0F) : Math.max(0.0F, var13[0] - (float)var6 / 25.0F);
            if (!(var4 <= 0.002F) || !(var13[0] <= 0.002F)) {
                Vec3 var14 = world(var12, var2, var3, var12.ex, var12.ey, var12.ez);
                Vec3 var15 = FxFrame.toWorld(Vec3.ZERO, var3, 0.0, 1.0, 0.0);
                float var16 = var0.time;
                lastDef = var12;
                Vector3f var17 = new Vector3f((float)(var12.ex - (double)var12.cx), (float)(var12.ey - (double)var12.cy), (float)(var12.ez - (double)var12.cz));
                boolean var18 = !FxDraw.active();
                if (var18) {
                    FxDraw.begin(var0.cam, var0.left, var0.up);
                }

                List var19 = null;
                float var20 = 0.0F;

                for (MachineFx.Entry var22 : entries(var12)) {
                    JsonObject var23 = var22.o;
                    String var24 = var22.type;
                    switch (var24) {
                        case "process_model":
                            if (!(var4 < 0.004F) && var23.has("scene")) {
                                WorkCycle.Site[] var46 = ProcessRenderer.plans
                                    .computeIfAbsent(var12, var1x -> ProcessRenderer.read(var23, var1x.layers.size()));
                                ProcessRenderer.Servo var52 = ProcessRenderer.servos.get(var1);
                                double var58 = (double)num(var23, "period", 8.0F);
                                double var70 = var52 == null ? WorkCycle.frac((double)var16 / var58) : var52.position;
                                double var81 = var52 == null ? (double)var16 : var52.seconds;
                                Phenomena.Ink var88 = new Phenomena.Ink() {
                                    Vec3 pos(Phenomena.P var1) {
                                        return MachineFx.world(var12, var2, var3, var1.x(), var1.y(), var1.z());
                                    }

                                    @Override
                                    public void mark(
                                        int var1, double var2x, double var4x, Phenomena.P var6, Phenomena.P var7, Phenomena.P var8, Phenomena.P var9
                                    ) {
                                        float var10 = (float)(var2x * (double)var4);
                                        if (var7 == null) {
                                            FxDraw.glow(this.pos(var6), (float)var4x, var1, var10);
                                        } else if (var8 == null) {
                                            FxDraw.ribbon(this.pos(var6), this.pos(var7), (float)var4x, var1, var10, var1, var10);
                                        } else {
                                            FxDraw.facet(this.pos(var6), this.pos(var7), this.pos(var8), this.pos(var9), var1, var10);
                                        }
                                    }
                                };
                                new Phenomena(var88, var23.get("scene").getAsInt(), var46, new Phenomena.P(var12.ex, var12.ey, var12.ez), var70, var81).run();
                            }
                            break;
                        case "star":
                            StarEffect.drawCorona(
                                var0, var0.machine(var2, var3), at(var23, var17), num(var23, "radius", 3.0F), col(var23, "color", 16747050), var4
                            );
                            break;
                        case "beam":
                            if (var4 > 0.01F) {
                                float var45 = num(var23, "start_back", 2.0F) - (float)var12.cz;
                                float var51 = num(var23, "end_back", (float)var12.ez) - (float)var12.cz;
                                float var57 = num(var23, "up", (float)var12.ey) - (float)var12.cy;
                                float var63 = num(var23, "width", 0.8F);
                                float var69 = Math.min(1.0F, var4);
                                float var75 = var16 * 0.6F;
                                int var80 = col(var23, "color", 16747050);
                                Matrix4f var84 = var0.machineLocal(var2, var3);
                                BeamEffect.draw(var8, var84, var9, var57, var45, var51, var63 * var69, var80, 0.55F * var69, var75, true);
                                BeamEffect.draw(var8, var84, var9, var57, var45, var51, var63 * 0.3F * var69, 16777215, 0.9F * var69, var75 * 1.7F, false);
                            }
                            break;
                        case "glow":
                            float var44 = var13[0];
                            int var50 = col(var23, "color", 16728096);
                            int var56 = col(var23, "hot", 16773312);
                            float var62 = 0.9F + 0.1F * (float)Math.sin((double)(var16 * 3.0F));
                            int var68 = FxDraw.lerpColor(var50, var56, var44 * var44);
                            float var74 = (0.08F + 0.5F * var44) * var62;

                            for (BlockPos var83 : var22.cells) {
                                Vec3 var87 = world(var12, var2, var3, (double)var83.getX(), (double)var83.getY(), (double)var83.getZ());
                                if (!(var87.distanceToSqr(var0.cam) > 25600.0)) {
                                    FxDraw.box(var87.add(-0.51, -0.51, -0.51), 1.02, var68, var74);
                                }
                            }
                            break;
                        case "inflow":
                            float var43 = num(var23, "radius", 6.0F);
                            float var49 = num(var23, "period", 2.5F);
                            int var55 = (int)num(var23, "waves", 4.0F);
                            int var61 = col(var23, "color", 8438015);

                            for (int var66 = 0; var66 < var55; var66++) {
                                float var72 = (var16 / var49 + (float)var66 / (float)var55) % 1.0F;
                                double var77 = (double)(var43 * (1.0F - var72));
                                float var85 = var4 * smooth(var72 / 0.15F) * (1.0F - smooth((var72 - 0.8F) / 0.2F));
                                FxDraw.circle(var14, var15, var77, 0.12F + 0.25F * (1.0F - var72), var61, 0.7F * var85, (double)var16 * 0.3);
                                FxDraw.circle(var14, var15, var77, 0.5F + 0.6F * (1.0F - var72), var61, 0.12F * var85, (double)var16 * 0.3);
                            }

                            byte var67 = 12;

                            for (int var73 = 0; var73 < var67; var73++) {
                                double var78 = (double)var73 * Math.PI * 2.0 / (double)var67;
                                Vec3 var86 = FxFrame.toWorld(Vec3.ZERO, var3, Math.cos(var78), 0.0, Math.sin(var78));

                                for (int var89 = 0; var89 < 3; var89++) {
                                    float var90 = (var16 / var49 * 1.3F + (float)var89 / 3.0F + (float)var73 * 0.17F) % 1.0F;
                                    Vec3 var91 = var14.add(var86.scale((double)(var43 * (1.0F - var90))));
                                    Vec3 var92 = var14.add(var86.scale(Math.max(0.0, (double)(var43 * (1.0F - var90)) - 1.2)));
                                    FxDraw.ribbon(var91, var92, 0.12F, var61, 0.0F, 16777215, 0.8F * var4 * (1.0F - var90));
                                }
                            }

                            FxDraw.glow(var14, 1.2F + 0.3F * (float)Math.sin((double)(var16 * 4.0F)), var61, 0.5F * var4);
                            break;
                        case "inject":
                            int var42 = col(var23, "color", 16756832);
                            float var48 = num(var23, "width", 0.35F);

                            for (int var54 = 0; var54 < var22.points.size(); var54++) {
                                Vec3 var60 = var22.points.get(var54);
                                Vec3 var65 = world(var12, var2, var3, var60.x, var60.y, var60.z);
                                float var71 = 0.85F + 0.15F * (float)Math.sin((double)(var16 * 9.0F) + (double)var54 * 1.7);
                                FxDraw.beam(var65, var14, var48 * var71, var42, var4);

                                for (int var76 = 0; var76 < 4; var76++) {
                                    float var82 = (var16 * 0.8F + (float)var76 / 4.0F + (float)var54 * 0.13F) % 1.0F;
                                    FxDraw.glow(
                                        var65.add(var14.subtract(var65).scale((double)var82)),
                                        var48 * 2.2F,
                                        16777215,
                                        0.7F * var4 * (float)Math.sin((double)var82 * Math.PI)
                                    );
                                }

                                FxDraw.glow(var65, var48 * 4.0F, var42, 0.8F * var4);
                            }

                            FxDraw.glow(var14, var48 * 8.0F * (0.9F + 0.1F * (float)Math.sin((double)(var16 * 7.0F))), var42, 0.5F * var4);
                            FxDraw.glow(var14, var48 * 3.0F, 16777215, 0.8F * var4);
                            break;
                        case "universe":
                            float var41 = num(var23, "radius", 4.0F);
                            galaxies(var14, var41, var16, var10, var4, col(var23, "color", 8413439));
                            FxDraw.glow(var14, var41 * 0.35F, 16769184, 0.5F * var4);
                            break;
                        case "swirl":
                            var20 = num(var23, "radius", 4.0F);
                            var19 = ingredients(var1);
                            break;
                        case "bubbles":
                            int var40 = col(var23, "color", 8454112);

                            for (int var47 = 0; var47 < var22.points.size(); var47++) {
                                MachineFx.Bubble var53 = bubble(var22, var47, var16, var10);
                                if (!(var53.r <= 0.02F)) {
                                    Vec3 var59 = var22.points.get(var47);
                                    Vec3 var64 = world(var12, var2, var3, var59.x + (double)var53.dx, var59.y + (double)var53.dy, var59.z + (double)var53.dz);
                                    FxDraw.circle(var64, var64.subtract(var0.cam), (double)var53.r * 1.02, 0.06F, var40, 0.8F * var4 * var53.a, 0.0);
                                    FxDraw.glow(var64, var53.r * 1.6F, var40, 0.15F * var4 * var53.a);
                                }
                            }
                            break;
                        case "drips":
                            int var26 = col(var23, "color", 16769152);
                            float var27 = num(var23, "fall", 6.0F);
                            float var28 = num(var23, "period", 3.0F);

                            for (int var29 = 0; var29 < var22.points.size(); var29++) {
                                Vec3 var30 = var22.points.get(var29);
                                Vec3 var31 = world(var12, var2, var3, var30.x, var30.y, var30.z);
                                float var32 = var23.has("floor") ? (float)Math.max(0.5, var30.y - var23.get("floor").getAsDouble()) : var27;
                                float var33 = (var16 / var28 + (float)(((double)var29 * 0.37 + (double)(var10 & 63L) / 63.0) % 1.0)) % 1.0F;
                                if (var33 < 0.45F) {
                                    FxDraw.glow(var31, 0.08F + 0.14F * (var33 / 0.45F), var26, 0.9F * var4);
                                } else {
                                    float var34 = (var33 - 0.45F) / 0.55F;
                                    float var35 = var32 * var34 * var34;
                                    Vec3 var36 = var31.subtract(var15.scale((double)var35));
                                    Vec3 var37 = var36.add(var15.scale(Math.min(1.2, 0.3 + (double)var35 * 0.3)));
                                    if (var34 < 0.92F) {
                                        FxDraw.ribbon(var37, var36, 0.1F, var26, 0.0F, var26, 0.8F * var4);
                                        FxDraw.glow(var36, 0.18F, var26, 0.9F * var4);
                                    } else {
                                        float var38 = (var34 - 0.92F) / 0.08F;
                                        Vec3 var39 = var31.subtract(var15.scale((double)var32));
                                        FxDraw.circle(var39, var15, 0.2 + (double)var38 * 0.9, 0.06F, var26, 0.8F * var4 * (1.0F - var38), 0.0);
                                    }
                                }
                            }
                            break;
                        case "echo":
                            TranscendentalEcho.draw(var14, num(var23, "scale", 1.0F), num(var23, "sky", 14.0F), var16, var4);
                            break;
                        default:
                            if (!var23.has("pressDriven") && EndgameFx.TYPES.contains(var22.type) && var4 > 0.002F) {
                                EndgameFx.drawLight(var22.type, var23, var22.points, new Ctx(var12, var2, var3, var14, var16, var4, var10, var0.cam));
                            }
                    }
                }

                if (var18) {
                    FxDraw.end();
                }

                if (var19 != null && !var19.isEmpty() && var4 > 0.01F) {
                    swirlItems(var0, var14, var20, var19, var16, var4, var8, var9);
                }
            }
        }
    }

    static void galaxies(Vec3 var0, float var1, float var2, long var3, float var5, int var6) {
        Random var7 = new Random(var3 ^ 24301L);

        for (int var8 = 0; var8 < 3; var8++) {
            Vec3 var9 = var0.add(
                (var7.nextDouble() - 0.5) * (double)var1 * 1.1, (var7.nextDouble() - 0.5) * (double)var1 * 0.8, (var7.nextDouble() - 0.5) * (double)var1 * 1.1
            );
            double var10 = var7.nextDouble() * Math.PI;
            double var12 = var7.nextDouble() * Math.PI * 2.0;
            float var14 = var1 * (0.18F + 0.12F * var7.nextFloat());
            double var15 = (double)var2 * (0.15 + 0.1 * (double)var8) * (double)(var8 % 2 == 0 ? 1 : -1);
            int var17 = var8 == 1 ? 16765088 : 12636415;

            for (int var18 = 0; var18 < 60; var18++) {
                double var19 = (double)var18 / 60.0;
                double var21 = (double)(var18 % 2) * Math.PI;
                double var23 = var15 + var21 + var19 * 4.5;
                double var25 = (double)var14 * var19;
                double var27 = Math.cos(var23) * var25;
                double var29 = Math.sin(var23) * var25;
                double var31 = (var7.nextDouble() - 0.5) * (double)var14 * 0.08;
                double var33 = var31 * Math.cos(var10) - var29 * Math.sin(var10);
                double var35 = var31 * Math.sin(var10) + var29 * Math.cos(var10);
                double var37 = var27 * Math.cos(var12) - var35 * Math.sin(var12);
                double var39 = var27 * Math.sin(var12) + var35 * Math.cos(var12);
                FxDraw.glow(
                    var9.add(var37, var33, var39),
                    0.05F + 0.06F * (float)(1.0 - var19),
                    FxDraw.lerpColor(var17, var6, (float)var19),
                    0.8F * var5 * (float)(1.0 - var19 * 0.6)
                );
            }

            FxDraw.glow(var9, var14 * 0.25F, var17, 0.6F * var5);
        }
    }

    static List<ItemStack> ingredients(ControllerBlockEntity var0) {
        ResourceLocation var1 = var0.shownRecipe();
        ClientLevel var2 = Minecraft.getInstance().level;
        if (var1 != null && var2 != null) {
            Optional var3 = var2.getRecipeManager().byKey(var1);
            if (!var3.isEmpty() && ((RecipeHolder)var3.get()).value() instanceof QHRecipe var4) {
                ArrayList var9 = new ArrayList();

                for (SizedIngredient var7 : var4.itemInputs) {
                    ItemStack[] var8 = var7.getItems();
                    if (var8.length > 0) {
                        var9.add(var8[0]);
                    }
                }

                return var9;
            } else {
                return List.of();
            }
        } else {
            return List.of();
        }
    }

    static void swirlItems(FxFrame var0, Vec3 var1, float var2, List<ItemStack> var3, float var4, float var5, PoseStack var6, MultiBufferSource var7) {
        ItemRenderer var8 = Minecraft.getInstance().getItemRenderer();
        int var9 = Math.min(24, Math.max(var3.size() * 3, 6));

        for (int var10 = 0; var10 < var9; var10++) {
            ItemStack var11 = (ItemStack)var3.get(var10 % var3.size());
            double var12 = ((double)var4 * 0.05 + (double)var10 / (double)var9) % 1.0;
            double var14 = (double)var2 * (1.0 - 0.45 * var12);
            double var16 = (double)var4 * (0.6 + 0.3 * (double)(var10 % 3)) / Math.max(0.5, var14 / (double)var2) + (double)var10 * 2.399;
            double var18 = (double)(var10 % 5 - 2) * 0.25;
            double var20 = Math.cos(var16) * var14;
            double var22 = Math.sin(var16) * var14;
            double var24 = Math.sin(var16) * var14 * var18;
            var6.pushPose();
            var6.translate(var1.x - var0.cam.x + var20, var1.y - var0.cam.y + var24, var1.z - var0.cam.z + var22);
            var6.mulPose(new Quaternionf().rotateY(var4 * 2.0F + (float)var10));
            float var26 = (0.55F + 0.25F * (float)Math.sin((double)(var4 * 2.0F + (float)var10))) * Math.min(1.0F, var5) * (float)(1.0 - 0.6 * var12);
            var6.scale(var26, var26, var26);
            var8.renderStatic(var11, ItemDisplayContext.FIXED, 15728880, OverlayTexture.NO_OVERLAY, var6, var7, Minecraft.getInstance().level, var10);
            var6.popPose();
        }
    }

    private MachineFx() {
    }

    static record Bubble(float r, float dx, float dy, float dz, float a) {
    }

    static record Entry(String type, JsonObject o, List<Vec3> points, List<BlockPos> cells, List<BlockState> orbiterBlocks) {
    }
}
