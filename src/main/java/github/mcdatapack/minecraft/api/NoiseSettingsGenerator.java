package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import github.mcdatapack.minecraft.Items;

public class NoiseSettingsGenerator extends Generator.TypedGenerator {
    private int seaLevel;
    private boolean disableMobGeneration = false;
    private boolean aquifersEnabled = false;
    private boolean legacyRandomSource = false;
    private boolean oreVeinsEnabled = false;
    private Items.VersionId defaultBlock, defaultFluid;

    private int minY, height, sizeHorizontal, sizeVertical;
    private final NoiseRouter noiseRouter = new NoiseRouter(this);
    private SurfaceRule surfaceRule;

    protected NoiseSettingsGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(108);
        generator.registerOverlay(115);
        generator.registerOverlay(118);
        generator.registerOverlay(122);
    }

    public NoiseSettingsGenerator seaLevel(int seaLevel) {
        this.seaLevel = seaLevel;
        return this;
    }

    public NoiseSettingsGenerator disableMobGeneration() {
        disableMobGeneration = true;
        return this;
    }

    public NoiseSettingsGenerator aquifersEnabled() {
        aquifersEnabled = true;
        return this;
    }

    public NoiseSettingsGenerator legacyRandomSource() {
        legacyRandomSource = true;
        return this;
    }

    public NoiseSettingsGenerator oreVeinsEnabled() {
        oreVeinsEnabled = true;
        return this;
    }

    public NoiseSettingsGenerator defaultBlock(Items.VersionId block) {
        defaultBlock = block;
        return this;
    }

    public NoiseSettingsGenerator defaultFluid(Items.VersionId fluid) {
        defaultFluid = fluid;
        return this;
    }

    public NoiseSettingsGenerator minY(int minY) {
        this.minY = minY;
        return this;
    }

    public NoiseSettingsGenerator height(int height) {
        this.height = height;
        return this;
    }

    public NoiseSettingsGenerator sizeHorizontal(int sizeHorizontal) {
        this.sizeHorizontal = sizeHorizontal;
        return this;
    }

    public NoiseSettingsGenerator sizeVertical(int sizeVertical) {
        this.sizeVertical = sizeVertical;
        return this;
    }

    public NoiseSettingsGenerator surfaceRule(SurfaceRule rule) {
        this.surfaceRule = rule;
        rule.registerOverlays(generator);
        return this;
    }

    public NoiseRouter configureNoiseRouter() {
        return noiseRouter;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/noise_settings";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        object.addProperty("sea_level", seaLevel);
        object.addProperty("disable_mob_generation", disableMobGeneration);
        object.addProperty("aquifers_enabled", aquifersEnabled);
        if (version.getDataPackVersion() < 118)
            object.addProperty("ore_veins_enabled", oreVeinsEnabled);
        object.addProperty("legacy_random_source", legacyRandomSource);
        if (version.getDataPackVersion() < 115) {
            JsonObject state = new JsonObject();
            state.addProperty("Name", identifier(defaultBlock, version));
            state.add("Properties", new JsonObject());
            object.add("default_block", state);
            JsonObject fluidState = new JsonObject();
            fluidState.addProperty("Name", identifier(defaultFluid, version));
            fluidState.add("Properties", new JsonObject());
            object.add("default_fluid", fluidState);
        } else {
            if (version.getDataPackVersion() < 122)
                object.addProperty("default_block", identifier(defaultBlock, version));
            object.addProperty("default_fluid", identifier(defaultFluid, version));
        }
        object.add("spawn_target", new JsonArray());
        if (version.getDataPackVersion() >= 118)
            object.add("debug_functions", new JsonArray());
        JsonObject noise = new JsonObject();
        noise.addProperty("min_y", minY);
        noise.addProperty("height", height);
        if (version.getDataPackVersion() < 118) {
            noise.addProperty("size_horizontal", sizeHorizontal);
            noise.addProperty("size_vertical", sizeVertical);
        }
        object.add("noise", noise);
        object.add("noise_router", noiseRouter.getJson(version));
        if (version.getDataPackVersion() < 108)
            object.add("surface_rule", surfaceRule.getJson(this, version));
        else
            object.add("material_rule", surfaceRule.getJson(this, version));
        return object;
    }

    public static class NoiseRouter {
        private final NoiseSettingsGenerator generator;
        private DensityFunction barrier, fluidLevelFloodedness, fluidLevelSpread, lava, temperature, vegetation, continents, erosion, depth, ridges,
                initialDensityWithoutJaggedness, finalDensity, veinToggle, veinRidged, veinGap;

        protected NoiseRouter(NoiseSettingsGenerator generator) {
            this.generator = generator;
        }

        public NoiseRouter barrier(DensityFunction barrier) {
            this.barrier = barrier;
            barrier.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter fluidLevelFloodedness(DensityFunction fluidLevelFloodedness) {
            this.fluidLevelFloodedness = fluidLevelFloodedness;
            fluidLevelFloodedness.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter fluidLevelSpread(DensityFunction fluidLevelSpread) {
            this.fluidLevelSpread = fluidLevelSpread;
            fluidLevelSpread.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter lava(DensityFunction lava) {
            this.lava = lava;
            lava.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter temperature(DensityFunction temperature) {
            this.temperature = temperature;
            temperature.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter vegetation(DensityFunction vegetation) {
            this.vegetation = vegetation;
            vegetation.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter continents(DensityFunction continents) {
            this.continents = continents;
            continents.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter erosion(DensityFunction erosion) {
            this.erosion = erosion;
            erosion.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter depth(DensityFunction depth) {
            this.depth = depth;
            depth.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter ridges(DensityFunction ridges) {
            this.ridges = ridges;
            ridges.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter initialDensityWithoutJaggedness(DensityFunction initialDensityWithoutJaggedness) {
            this.initialDensityWithoutJaggedness = initialDensityWithoutJaggedness;
            initialDensityWithoutJaggedness.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter finalDensity(DensityFunction finalDensity) {
            this.finalDensity = finalDensity;
            finalDensity.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter veinToggle(DensityFunction veinToggle) {
            this.veinToggle = veinToggle;
            veinToggle.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter veinRidged(DensityFunction veinRidged) {
            this.veinRidged = veinRidged;
            veinRidged.registerOverlays(generator.generator);
            return this;
        }

        public NoiseRouter veinGap(DensityFunction veinGap) {
            this.veinGap = veinGap;
            veinGap.registerOverlays(generator.generator);
            return this;
        }

        public void registerOverlays(OverlayAccess generator) {
            generator.registerOverlay(82);
            generator.registerOverlay(118);
        }

        public JsonObject getJson(OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.add("barrier", barrier.getJson(generator, version));
            object.add("fluid_level_floodedness", fluidLevelFloodedness.getJson(generator, version));
            object.add("fluid_level_spread", fluidLevelSpread.getJson(generator, version));
            object.add("lava", lava.getJson(generator, version));
            object.add("temperature", temperature.getJson(generator, version));
            object.add("vegetation", vegetation.getJson(generator, version));
            object.add("continents", continents.getJson(generator, version));
            object.add("erosion", erosion.getJson(generator, version));
            object.add("depth", depth.getJson(generator, version));
            object.add("ridges", ridges.getJson(generator, version));
            if (version.getDataPackVersion() < 82)
                object.add("initial_density_without_jaggedness", initialDensityWithoutJaggedness.getJson(generator, version));
            else if (version.getDataPackVersion() < 118)
                object.add("preliminary_surface_level", initialDensityWithoutJaggedness.getJson(generator, version));
            else
                object.add("chunk_surface_level", initialDensityWithoutJaggedness.getJson(generator, version));
            object.add("final_density", finalDensity.getJson(generator, version));
            object.add("vein_toggle", veinToggle.getJson(generator, version));
            object.add("vein_ridged", veinRidged.getJson(generator, version));
            object.add("vein_gap", veinGap.getJson(generator, version));
            return object;
        }

        public interface DensityFunction {
            void registerOverlays(OverlayAccess generator);

            JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version);
        }

        public record ConstantValueDensityFunction(double value) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                return new JsonPrimitive(value);
            }
        }

        public record ShiftedNoise(Items.VersionId noise, double xzScale, double yScale,
                                   Either<Double, Items.VersionId> shiftX, Either<Double, Items.VersionId> shiftY,
                                   Either<Double, Items.VersionId> shiftZ) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(118);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                if (version.getDataPackVersion() < 118)
                    object.addProperty("type", generator.identifier("shifted_noise", version));
                else
                    object.addProperty("type", generator.identifier("noise", version));
                object.addProperty("noise", generator.identifier(noise, version));
                object.addProperty("xz_scale", xzScale);
                object.addProperty("y_scale", yScale);
                if (shiftX.a().isPresent())
                    object.addProperty("shift_x", shiftX.a().get());
                else
                    object.addProperty("shift_x", generator.identifier(shiftX.b().get(), version));
                if (shiftY.a().isPresent())
                    object.addProperty("shift_y", shiftY.a().get());
                else
                    object.addProperty("shift_y", generator.identifier(shiftY.b().get(), version));
                if (shiftZ.a().isPresent())
                    object.addProperty("shift_z", shiftZ.a().get());
                else
                    object.addProperty("shift_z", generator.identifier(shiftZ.b().get(), version));
                return object;
            }
        }

        public record Noise(Items.VersionId noise, double xzScale, double yScale) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("noise", version));
                object.addProperty("noise", generator.identifier(noise, version));
                object.addProperty("xz_scale", xzScale);
                object.addProperty("y_scale", yScale);
                return object;
            }
        }

        public record Squeeze(DensityFunction input) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(111);
                input.registerOverlays(generator);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("squeeze", version));
                if (version.getDataPackVersion() < 111)
                    object.add("argument", input.getJson(generator, version));
                else
                    object.add("input", input.getJson(generator, version));
                return object;
            }
        }

        public record Add(DensityFunction left, DensityFunction right) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(111);
                left.registerOverlays(generator);
                right.registerOverlays(generator);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("add", version));
                if (version.getDataPackVersion() < 111) {
                    object.add("argument1", left.getJson(generator, version));
                    object.add("argument2", right.getJson(generator, version));
                } else {
                    object.add("left", left.getJson(generator, version));
                    object.add("right", right.getJson(generator, version));
                }
                return object;
            }
        }

        public record Mul(DensityFunction left, DensityFunction right) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(111);
                left.registerOverlays(generator);
                right.registerOverlays(generator);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("mul", version));
                if (version.getDataPackVersion() < 111) {
                    object.add("argument1", left.getJson(generator, version));
                    object.add("argument2", right.getJson(generator, version));
                } else {
                    object.add("left", left.getJson(generator, version));
                    object.add("right", right.getJson(generator, version));
                }
                return object;
            }
        }

        public record Interpolated(DensityFunction input) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(111);
                generator.registerOverlay(125);
                input.registerOverlays(generator);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier(version.getDataPackVersion() < 125 ? "interpolated" : "upscale", version));
                if (version.getDataPackVersion() < 111)
                    object.add("argument", input.getJson(generator, version));
                else if (version.getDataPackVersion() < 125) {
                    object.add("input", input.getJson(generator, version));
                    object.addProperty("cell_size_xz", 4 * generator.sizeHorizontal);
                    object.addProperty("cell_size_y", 4 * generator.sizeVertical);
                } else {
                    object.add("input", input.getJson(generator, version));
                    JsonObject horizontal = new JsonObject();
                    horizontal.addProperty("cell_size", 4 * generator.sizeHorizontal);
                    horizontal.addProperty("mode", "interpolate_linear");
                    JsonObject vertical = new JsonObject();
                    vertical.addProperty("cell_size", 4 * generator.sizeHorizontal);
                    vertical.addProperty("mode", "interpolate_linear");
                    object.add("x", horizontal);
                    object.add("y", vertical);
                    object.add("z", horizontal);
                }
                return object;
            }
        }

        public record BlendDensity(DensityFunction input) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(111);
                input.registerOverlays(generator);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("blend_density", version));
                if (version.getDataPackVersion() < 111)
                    object.add("argument", input.getJson(generator, version));
                else
                    object.add("input", input.getJson(generator, version));
                return object;
            }
        }

        public record YClampedGradient(int fromY, int toY, float fromValue,
                                       float toValue) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
                generator.registerOverlay(113);
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                if (version.getDataPackVersion() < 113) {
                    object.addProperty("type", generator.identifier("y_clamped_gradient", version));
                    object.addProperty("from_y", fromY);
                    object.addProperty("to_y", toY);
                    object.addProperty("from_value", fromValue);
                    object.addProperty("to_value", toValue);
                } else {
                    object.addProperty("type", generator.identifier("gradient", version));
                    object.addProperty("axis", "y");
                    object.addProperty("tiling", "clamp_to_edge");
                    object.addProperty("from_coordinate", fromY);
                    object.addProperty("to_coordinate", toY);
                    object.addProperty("from_value", fromValue);
                    object.addProperty("to_value", toValue);
                }
                return object;
            }
        }

        public record OldBlendedNoise(double xzScale, double yScale, double xzFactor, double yFactor,
                                      double smearScaleMultiplier) implements DensityFunction {
            @Override
            public void registerOverlays(OverlayAccess generator) {
            }

            @Override
            public JsonElement getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("old_blended_noise", version));
                object.addProperty("xz_scale", xzScale);
                object.addProperty("y_scale", yScale);
                object.addProperty("xz_factor", xzFactor);
                object.addProperty("y_factor", yFactor);
                object.addProperty("smear_scale_multiplier", smearScaleMultiplier);
                return object;
            }
        }
    }

    public interface SurfaceRule {
        void registerOverlays(OverlayAccess generator);

        JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version);
    }

    public record BlockSurfaceRule(Items.VersionId block) implements SurfaceRule {
        @Override
        public void registerOverlays(OverlayAccess generator) {
            generator.registerOverlay(115);
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("block", version));
            if (version.getDataPackVersion() < 115) {
                JsonObject state = new JsonObject();
                state.addProperty("Name", generator.identifier(block, version));
                state.add("Properties", new JsonObject());
                object.add("result_state", state);
            } else
                object.addProperty("result_state", generator.identifier(block, version));
            return object;
        }
    }

    public record ConditionSurfaceRule(SurfaceCondition ifTrue, SurfaceRule thenRun) implements SurfaceRule {
        @Override
        public void registerOverlays(OverlayAccess generator) {
            ifTrue.registerOverlays(generator);
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("condition", version));
            object.add("if_true", ifTrue.getJson(generator, version));
            object.add("then_run", thenRun.getJson(generator, version));
            return object;
        }
    }

    public record SequenceSurfaceRule(SurfaceRule... surfaceRules) implements SurfaceRule {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("sequence", version));
            JsonArray sequence = new JsonArray();
            for (SurfaceRule surfaceRule : this.surfaceRules) {
                sequence.add(surfaceRule.getJson(generator, version));
            }
            object.add("sequence", sequence);
            return object;
        }
    }

    public interface SurfaceCondition {
        void registerOverlays(OverlayAccess generator);

        JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version);
    }

    public record StoneDepthSurfaceCondition(boolean floor, int offset, boolean addSurfaceDepth,
                                             int secondaryDepthRange) implements SurfaceCondition {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("stone_depth", version));
            object.addProperty("surface_type", floor ? "floor" : "ceiling");
            object.addProperty("offset", offset);
            object.addProperty("add_surface_depth", addSurfaceDepth);
            object.addProperty("secondary_depth_range", secondaryDepthRange);
            return object;
        }
    }

    public record WaterSurfaceCondition(int offset, int surfaceDepthMultiplier,
                                        boolean addStoneDepth) implements SurfaceCondition {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("water", version));
            object.addProperty("offset", offset);
            object.addProperty("surface_depth_multiplier", surfaceDepthMultiplier);
            object.addProperty("add_stone_depth", addStoneDepth);
            return object;
        }
    }

    public record VerticalGradientCondition(String randomName, Height trueAtAndBelow, Height falsAtAndAbove) implements SurfaceCondition {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(NoiseSettingsGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("vertical_gradient", version));
            object.addProperty("random_name", randomName);
            JsonObject trueAtAndBelow = new JsonObject();
            if (this.trueAtAndBelow instanceof Absolute(int absolute))
                trueAtAndBelow.addProperty("absolute", absolute);
            else if (this.trueAtAndBelow instanceof AboveBottom(int aboveBottom))
                trueAtAndBelow.addProperty("above_bottom", aboveBottom);
            else if (this.trueAtAndBelow instanceof BelowTop(int belowTop))
                trueAtAndBelow.addProperty("below_top", belowTop);
            object.add("true_at_and_below", trueAtAndBelow);
            JsonObject falsAtAndAbove = new JsonObject();
            if (this.falsAtAndAbove instanceof Absolute(int absolute))
                falsAtAndAbove.addProperty("absolute", absolute);
            else if (this.falsAtAndAbove instanceof AboveBottom(int aboveBottom))
                falsAtAndAbove.addProperty("above_bottom", aboveBottom);
            else if (this.falsAtAndAbove instanceof BelowTop(int belowTop))
                falsAtAndAbove.addProperty("below_top", belowTop);
            object.add("false_at_and_above", falsAtAndAbove);
            return object;
        }

        public interface Height {}

        public record Absolute(int absolute) implements Height {}

        public record AboveBottom(int aboveBottom) implements Height {}

        public record BelowTop(int belowTop) implements Height {}
    }
}