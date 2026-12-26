package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

public class ConfiguredFeatureGenerator extends Generator.TypedGenerator {
    private ConfiguredFeature feature;

    protected ConfiguredFeatureGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(108);
    }

    public ConfiguredFeatureGenerator configuredFeature(ConfiguredFeature feature) {
        this.feature = feature;
        feature.registerRequiredOverlayVersions(generator);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return version.getDataPackVersion() < 108 ? "worldgen/configured_feature" : "worldgen/feature";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 6)
            throw new IllegalArgumentException("Configured features require 1.16.2");
        return feature.getJson(this, version);
    }

    public interface ConfiguredFeature {
        void registerRequiredOverlayVersions(OverlayAccess generator);

        JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version);
    }

    public record SimpleBlockFeature(Items.VersionId block,
                                     Map<String, String> properties) implements ConfiguredFeature {
        @Override
        public void registerRequiredOverlayVersions(OverlayAccess generator) {
            generator.registerOverlay(108);
            generator.registerOverlay(115);
            generator.registerOverlay(119);
        }

        @Override
        public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("simple_block", version));
            JsonObject toPlace = new JsonObject();
            if (version.getDataPackVersion() < 115) {
                toPlace.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject state = new JsonObject();
                state.addProperty("Name", generator.identifier(block, version));
                JsonObject properties = new JsonObject();
                for (Map.Entry<String, String> entry : this.properties.entrySet()) {
                    properties.addProperty(entry.getKey(), entry.getValue());
                }
                state.add("Properties", properties);
                toPlace.add("state", state);
            } else if (version.getDataPackVersion() < 119) {
                toPlace.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject state = new JsonObject();
                state.addProperty("id", generator.identifier(block, version));
                JsonObject properties = new JsonObject();
                for (Map.Entry<String, String> entry : this.properties.entrySet()) {
                    properties.addProperty(entry.getKey(), entry.getValue());
                }
                state.add("properties", properties);
                toPlace.add("state", state);
            } else {
                toPlace.addProperty("type", generator.identifier("simple", version));
                toPlace.addProperty("state", generator.identifier(block, version));
            }
            if (version.getDataPackVersion() < 108) {
                JsonObject config = new JsonObject();
                config.add("to_place", toPlace);
                object.add("config", config);
            } else {
                object.add("to_place", toPlace);
            }
            return object;
        }
    }

    public record FlowerConfiguredFeature(int tries, int xzSpread, int ySpread,
                                          Items.VersionId feature) implements ConfiguredFeature {
        @Override
        public void registerRequiredOverlayVersions(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() >= 101)
                throw new UnsupportedOperationException("Flower Feature Type does not exist in " + version);
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("flower", version));
            JsonObject config = new JsonObject();
            config.addProperty("tries", tries);
            config.addProperty("xz_spread", xzSpread);
            config.addProperty("y_spread", ySpread);
            config.addProperty("feature", generator.identifier(feature, version));
            object.add("config", config);
            return object;
        }
    }

    public record TreeConfiguredFeature(boolean ignoreVines, Items.VersionId trunkBlock,
                                        Items.VersionId foliageBlock,
                                        MinimumSize minimumSize, TrunkPlacer trunkPlacer,
                                        FoliagePlacer foliagePlacer,
                                        Decorator... decorators) implements ConfiguredFeature {
        @Override
        public void registerRequiredOverlayVersions(OverlayAccess generator) {
            generator.registerOverlay(100);
            generator.registerOverlay(108);
            generator.registerOverlay(119);
            trunkPlacer.registerRequiredOverlayVersions(generator);
            foliagePlacer.registerRequiredOverlayVersions(generator);
        }

        @Override
        public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("tree", version));
            if (version.getDataPackVersion() < 108) {
                JsonObject config = new JsonObject();
                addData(config, generator, version);
                object.add("config", config);
            } else {
                addData(object, generator, version);
            }
            return object;
        }

        private void addData(JsonObject config, ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
            JsonArray decorators = new JsonArray();
            for (Decorator decorator : this.decorators) {
                decorators.add(decorator.getJson(generator, version));
            }
            config.add("decorators", decorators);
            config.addProperty("ignore_vines", ignoreVines);
            config.add("minimum_size", minimumSize.getJson(generator, version));
            config.add("trunk_placer", trunkPlacer.getJson(generator, version));
            config.add("foliage_placer", foliagePlacer.getJson(generator, version));
            if (version.getDataPackVersion() < 100) {
                JsonObject dirtProvider = new JsonObject();
                dirtProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject state = new JsonObject();
                state.addProperty("Name", generator.identifier(Items.DIRT, version));
                dirtProvider.add("state", state);
                config.add("dirt_provider", dirtProvider);
                config.addProperty("force_dirt", false);
                JsonObject trunkProvider = new JsonObject();
                trunkProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject trunkState = new JsonObject();
                trunkState.addProperty("Name", generator.identifier(trunkBlock, version));
                trunkProvider.add("state", trunkState);
                config.add("trunk_provider", trunkProvider);
                JsonObject foliageProvider = new JsonObject();
                foliageProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject foliageState = new JsonObject();
                foliageState.addProperty("Name", generator.identifier(foliageBlock, version));
                foliageProvider.add("state", foliageState);
                config.add("foliage_provider", foliageProvider);
            } else if (version.getDataPackVersion() < 115) {
                JsonObject belowTrunkProvider = new JsonObject();
                belowTrunkProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject state = new JsonObject();
                state.addProperty("Name", generator.identifier(Items.DIRT, version));
                belowTrunkProvider.add("state", state);
                config.add("below_trunk_provider", belowTrunkProvider);
                JsonObject trunkProvider = new JsonObject();
                trunkProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject trunkState = new JsonObject();
                trunkState.addProperty("Name", generator.identifier(trunkBlock, version));
                trunkProvider.add("state", trunkState);
                config.add("trunk_provider", trunkProvider);
                JsonObject foliageProvider = new JsonObject();
                foliageProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                JsonObject foliageState = new JsonObject();
                foliageState.addProperty("Name", generator.identifier(foliageBlock, version));
                foliageProvider.add("state", foliageState);
                config.add("foliage_provider", foliageProvider);
            } else if (version.getDataPackVersion() < 119) {
                JsonObject belowTrunkProvider = new JsonObject();
                belowTrunkProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                belowTrunkProvider.addProperty("state", generator.identifier(Items.DIRT, version));
                config.add("below_trunk_provider", belowTrunkProvider);
                JsonObject trunkProvider = new JsonObject();
                trunkProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                trunkProvider.addProperty("state", generator.identifier(trunkBlock, version));
                config.add("trunk_provider", trunkProvider);
                JsonObject foliageProvider = new JsonObject();
                foliageProvider.addProperty("type", generator.identifier("simple_state_provider", version));
                foliageProvider.addProperty("state", generator.identifier(foliageBlock, version));
                config.add("foliage_provider", foliageProvider);
            } else {
                config.addProperty("below_trunk_provider", generator.identifier("soil_beneath_tree", version));
                JsonObject trunkProvider = new JsonObject();
                trunkProvider.addProperty("type", generator.identifier("simple", version));
                trunkProvider.addProperty("state", generator.identifier(trunkBlock, version));
                config.add("trunk_provider", trunkProvider);
                JsonObject foliageProvider = new JsonObject();
                foliageProvider.addProperty("type", generator.identifier("simple", version));
                foliageProvider.addProperty("state", generator.identifier(foliageBlock, version));
                config.add("foliage_provider", foliageProvider);
            }
        }

        public interface Decorator {
            void registerRequiredOverlayVersions(OverlayAccess generator);

            JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version);
        }

        public record AlterGroundDecorator(Items.VersionId block) implements Decorator {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
                generator.registerOverlay(115);
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("alter_ground", version));
                if (version.getDataPackVersion() < 115) {
                    JsonObject provider = new JsonObject();
                    provider.addProperty("type", generator.identifier("simple_state_provider", version));
                    JsonObject state = new JsonObject();
                    state.addProperty("Name", generator.identifier(block, version));
                    provider.add("state", state);
                    object.add("provider", provider);
                } else {
                    JsonObject provider = new JsonObject();
                    provider.addProperty("type", generator.identifier("simple", version));
                    provider.addProperty("state", generator.identifier(block, version));
                    object.add("provider", provider);
                }
                return object;
            }
        }

        public interface TrunkPlacer {
            void registerRequiredOverlayVersions(OverlayAccess generator);

            JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version);

            int baseHeight();

            int heightRandA();

            int heightRandB();

            default void addBaseObjectDetails(JsonObject object) {
                object.addProperty("base_height", baseHeight());
                object.addProperty("height_rand_a", heightRandA());
                object.addProperty("height_rand_b", heightRandB());
            }
        }

        public record StraightTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("straight_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record ForkingTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("forking_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record GiantTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("giant_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record MegaJungleTrunkPlacer(int baseHeight, int heightRandA,
                                            int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("mega_jungle_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record DarkOakTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("dark_oak_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record FancyTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("fancy_trunk_placer", version));
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record BendingTrunkPlacer(int baseHeight, int heightRandA, int heightRandB, int bendLength) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("bending_trunk_placer", version));
                addBaseObjectDetails(object);
                object.addProperty("bend_length", bendLength);
                return object;
            }
        }

        public record UpwardsBranchingTrunkPlacer(int baseHeight, int heightRandA, int heightRandB,
                                                  int extraBranchSteps, int extraBranchLength,
                                                  float placeBranchPerLogProbability,
                                                  Items.VersionId... canGrowThrough) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
                generator.registerOverlay(37);
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("upwards_branching_trunk_placer", version));
                addBaseObjectDetails(object);
                object.addProperty("extra_branch_steps", extraBranchSteps);
                object.addProperty("extra_branch_length", extraBranchLength);
                object.addProperty("place_branch_per_log_probability", placeBranchPerLogProbability);
                JsonArray canGrowThrough = new JsonArray();
                for (Items.VersionId block : this.canGrowThrough) {
                    canGrowThrough.add(generator.identifier(block, version));
                }
                object.add("can_grow_through", canGrowThrough);
                return object;
            }
        }

        public record CherryTrunkPlacer(int baseHeight, int heightRandA, int heightRandB,
                                        List<WeightedListEntry> branchCount, Uniform branchHorizontalLength,
                                        Uniform branchStartOffsetFromTop,
                                        Uniform branchEndOffsetFromTop) implements TrunkPlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                if (version.getDataPackVersion() < 12)
                    throw new IllegalArgumentException("Cherry requires 1.19.4");
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier("forking_trunk_placer", version));
                addBaseObjectDetails(object);
                JsonObject branchCount = new JsonObject();
                branchCount.addProperty("type", generator.identifier("weighted_list", version));
                JsonArray branchCountDistribution = new JsonArray();
                for (WeightedListEntry listEntry : this.branchCount) {
                    JsonObject entry = new JsonObject();
                    entry.addProperty("data", listEntry.data);
                    entry.addProperty("weight", listEntry.weight);
                    branchCountDistribution.add(entry);
                }
                branchCount.add("distribution", branchCountDistribution);
                object.add("branch_count", branchCount);
                JsonObject branchHorizontalLength = new JsonObject();
                branchHorizontalLength.addProperty("type", generator.identifier("uniform", version));
                if (version.getDataPackVersion() < 37) {
                    JsonObject value = new JsonObject();
                    value.addProperty("min_inclusive", this.branchHorizontalLength.min);
                    value.addProperty("max_inclusive", this.branchHorizontalLength.max);
                    branchHorizontalLength.add("value", value);
                } else {
                    branchHorizontalLength.addProperty("min_inclusive", this.branchHorizontalLength.min);
                    branchHorizontalLength.addProperty("max_inclusive", this.branchHorizontalLength.max);
                }
                object.add("branch_horizontal_length", branchHorizontalLength);
                JsonObject branchStartOffsetFromTop = new JsonObject();
                branchStartOffsetFromTop.addProperty("type", generator.identifier("uniform", version));
                if (version.getDataPackVersion() < 37) {
                    JsonObject value = new JsonObject();
                    value.addProperty("min_inclusive", this.branchStartOffsetFromTop.min);
                    value.addProperty("max_inclusive", this.branchStartOffsetFromTop.max);
                    branchStartOffsetFromTop.add("value", value);
                } else {
                    branchStartOffsetFromTop.addProperty("min_inclusive", this.branchStartOffsetFromTop.min);
                    branchStartOffsetFromTop.addProperty("max_inclusive", this.branchStartOffsetFromTop.max);
                }
                object.add("branch_start_offset_from_top", branchStartOffsetFromTop);
                JsonObject branchEndOffsetFromTop = new JsonObject();
                branchEndOffsetFromTop.addProperty("type", generator.identifier("uniform", version));
                if (version.getDataPackVersion() < 37) {
                    JsonObject value = new JsonObject();
                    value.addProperty("min_inclusive", this.branchEndOffsetFromTop.min);
                    value.addProperty("max_inclusive", this.branchEndOffsetFromTop.max);
                    branchEndOffsetFromTop.add("value", value);
                } else {
                    branchEndOffsetFromTop.addProperty("min_inclusive", this.branchEndOffsetFromTop.min);
                    branchEndOffsetFromTop.addProperty("max_inclusive", this.branchEndOffsetFromTop.max);
                }
                object.add("branch_end_offset_from_top", branchEndOffsetFromTop);
                return object;
            }

            public record WeightedListEntry(int data, int weight) {
            }

            public record Uniform(int min, int max) {
            }
        }

        public interface FoliagePlacer {
            void registerRequiredOverlayVersions(OverlayAccess generator);

            JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version);

            int radius();

            int offset();

            default void addBaseObjectDetails(JsonObject object) {
                object.addProperty("radius", radius());
                object.addProperty("offset", offset());
            }
        }

        public record BlobFoliagePlacer(int radius, int offset, int height) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "blob_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                return object;
            }
        }

        public record BushFoliagePlacer(int radius, int offset, int height) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "bush_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                return object;
            }
        }

        public record FancyFoliagePlacer(int radius, int offset, int height) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "fancy_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                return object;
            }
        }

        public record JungleFoliagePlacer(int radius, int offset, int height) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "jungle_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                return object;
            }
        }

        public record SpruceFoliagePlacer(int radius, int offset, int trunkHeight) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "spruce_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("trunk_height", trunkHeight);
                return object;
            }
        }

        public record PineFoliagePlacer(int radius, int offset, int height) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "pine_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                return object;
            }
        }

        public record MegaPineFoliagePlacer(int radius, int offset, Uniform crownHeight) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
                generator.registerOverlay(37);
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "mega_pine_foliage_placer");
                addBaseObjectDetails(object);
                if (version.getDataPackVersion() < 37) {
                    JsonObject crownHeight = new JsonObject();
                    crownHeight.addProperty("type", "uniform");
                    JsonObject values = new JsonObject();
                    values.addProperty("min_inclusive", this.crownHeight.min);
                    values.addProperty("max_inclusive", this.crownHeight.max);
                    crownHeight.add("value", values);
                    object.add("crown_height", crownHeight);
                } else {
                    JsonObject crownHeight = new JsonObject();
                    crownHeight.addProperty("type", "uniform");
                    crownHeight.addProperty("min_inclusive", this.crownHeight.min);
                    crownHeight.addProperty("max_inclusive", this.crownHeight.max);
                    object.add("crown_height", crownHeight);
                }
                return object;
            }

            public record Uniform(int min, int max) {}
        }

        public record RandomSpreadFoliagePlacer(int radius, int offset, int foliageHeight, int leafPlacementAttempts) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "random_spread_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("foliage_height", foliageHeight);
                object.addProperty("leaf_placement_attempts", leafPlacementAttempts);
                return object;
            }
        }

        public record CherryFoliagePlacer(int radius, int offset, int height, float wideBottomLayerHoleChance,
                                          float cornerHoleChance, float hangingLeavesChance,
                                          float hangingLeavesExtensionChance) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                if (version.getDataPackVersion() < 12)
                    throw new IllegalArgumentException("Cherry requires 1.19.4");
                JsonObject object = new JsonObject();
                object.addProperty("type", "cherry_foliage_placer");
                addBaseObjectDetails(object);
                object.addProperty("height", height);
                object.addProperty("wide_bottom_layer_hole_chance", wideBottomLayerHoleChance);
                object.addProperty("corner_hole_chance", cornerHoleChance);
                object.addProperty("hanging_leaves_chance", hangingLeavesChance);
                object.addProperty("hanging_leaves_extension_chance", hangingLeavesExtensionChance);
                return object;
            }
        }

        public record AcaciaFoliagePlacer(int radius, int offset) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "acacia_foliage_placer");
                addBaseObjectDetails(object);
                return object;
            }
        }

        public record DarkOakFoliagePlacer(int radius, int offset) implements FoliagePlacer {
            @Override
            public void registerRequiredOverlayVersions(OverlayAccess generator) {
            }

            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "dark_oak_foliage_placer");
                addBaseObjectDetails(object);
                return object;
            }
        }

        public interface MinimumSize {
            JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version);
        }

        public record TwoLayersFeatureSize(OptionalInt limit, OptionalInt lowerSize, OptionalInt minClippedHeight,
                                           OptionalInt upperSize) implements MinimumSize {
            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "two_layers_feature_size");
                if (limit.isPresent())
                    object.addProperty("limit", limit.getAsInt());
                if (lowerSize.isPresent())
                    object.addProperty("lower_size", lowerSize.getAsInt());
                if (minClippedHeight.isPresent())
                    object.addProperty("min_clipped_height", minClippedHeight.getAsInt());
                if (upperSize.isPresent())
                    object.addProperty("upper_size", upperSize.getAsInt());
                return object;
            }
        }

        public record ThreeLayersFeatureSize(OptionalInt limit, OptionalInt lowerSize, OptionalInt middleSize,
                                             OptionalInt upperLimit, OptionalInt upperSize) implements MinimumSize {
            @Override
            public JsonObject getJson(ConfiguredFeatureGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", "three_layers_feature_size");
                if (limit.isPresent())
                    object.addProperty("limit", limit.getAsInt());
                if (lowerSize.isPresent())
                    object.addProperty("lower_size", lowerSize.getAsInt());
                if (middleSize.isPresent())
                    object.addProperty("middle_size", middleSize.getAsInt());
                if (upperLimit.isPresent())
                    object.addProperty("upper_limit", upperLimit.getAsInt());
                if (upperSize.isPresent())
                    object.addProperty("upper_size", upperSize.getAsInt());
                return object;
            }
        }
    }
}