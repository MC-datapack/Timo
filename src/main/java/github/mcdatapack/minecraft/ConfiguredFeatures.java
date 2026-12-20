package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.ConfiguredFeatureGenerator;
import github.mcdatapack.minecraft.api.Generator;

import java.util.Map;
import java.util.OptionalInt;
import java.util.List;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class ConfiguredFeatures {
    public static void generateConfiguredFeatures(Generator generator) {
        generator.configuredFeature("timo", "pitcher_plant_patch", new Generator.Range(FEATURES, FLOWER_FEATURE_REMOVED.sub(1)))
                .configuredFeature(new ConfiguredFeatureGenerator.FlowerConfiguredFeature(
                        12, 10, 10, _ -> "timo:pitcher_plant"
                ));
        generator.configuredFeature("timo", "pitcher_plant_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(new ConfiguredFeatureGenerator.SimpleBlockFeature(
                        PITCHER_PLANT, Map.of("half", "lower")
                ));
        generator.configuredFeature("timo", "pitcher_plant", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.SimpleBlockFeature(
                        PITCHER_PLANT, Map.of("half", "lower")
                ));
        generator.configuredFeature("timo", "torchflower_patch", new Generator.Range(FEATURES, FLOWER_FEATURE_REMOVED.sub(1)))
                .configuredFeature(new ConfiguredFeatureGenerator.FlowerConfiguredFeature(
                        12, 10, 10, _ -> "timo:torchflower"
                ));
        generator.configuredFeature("timo", "torchflower_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(new ConfiguredFeatureGenerator.SimpleBlockFeature(
                        TORCHFLOWER, Map.of()
                ));
        generator.configuredFeature("timo", "torchflower", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.SimpleBlockFeature(
                        TORCHFLOWER, Map.of()
                ));

        generator.configuredFeature("timo", "rich/acacia", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.ForkingTrunkPlacer(5, 2, 2),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.AcaciaFoliagePlacer(2, 0)
                ));
        generator.configuredFeature("timo", "rich/birch", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(1)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(5, 2, 0),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.BlobFoliagePlacer(3, 0, 2)
                ));
        generator.configuredFeature("timo", "rich/cherry", Generator.Range.from(CHERRY))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer(7, 1, 0,
                                List.of(new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(1, 1),
                                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(2, 1),
                                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(3, 1)),
                                new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(2, 2),
                                new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(-4, -3),
                                new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(-1, 0)),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryFoliagePlacer(4, 0, 5,
                                0.25f, 0.25f, 0.16666667f, 0.33333334f)
                ));
        generator.configuredFeature("timo", "rich/dark_oak", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.ThreeLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.of(1), OptionalInt.of(1), OptionalInt.of(2)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.DarkOakTrunkPlacer(6, 2, 1),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.DarkOakFoliagePlacer(0, 0)
                ));
        generator.configuredFeature("timo", "rich/fancy_oak", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(0), OptionalInt.of(0), OptionalInt.of(4), OptionalInt.of(0)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.FancyTrunkPlacer(3, 11, 0),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.FancyFoliagePlacer(4, 4, 2)
                ));
        generator.configuredFeature("timo", "rich/mega_spruce", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(1), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.GiantTrunkPlacer(13, 2, 14),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.MegaPineFoliagePlacer(0, 0,
                                new ConfiguredFeatureGenerator.TreeConfiguredFeature.MegaPineFoliagePlacer.Uniform(13, 17)),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.AlterGroundDecorator(GOLD_BLOCK)
                ));
        generator.configuredFeature("timo", "rich/oak", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(1)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(4, 2, 0),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.BlobFoliagePlacer(3, 0, 2)
                ));
        generator.configuredFeature("timo", "rich/spruce", Generator.Range.from(FEATURES))
                .configuredFeature(new ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(2), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(5, 2, 1),
                        new ConfiguredFeatureGenerator.TreeConfiguredFeature.SpruceFoliagePlacer(3, 1, 1)
                ));
    }
}
