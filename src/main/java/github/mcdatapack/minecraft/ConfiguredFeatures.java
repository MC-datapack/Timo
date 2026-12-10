package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import java.util.Map;
import java.util.OptionalInt;
import java.util.List;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class ConfiguredFeatures {
    public static void generateConfiguredFeatures(Generator generator) {
        generator.configuredFeature("timo", "pitcher_plant_patch", Generator.Range.to(FLOWER_FEATURE_REMOVED - 1))
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.FlowerConfiguredFeature(
                        12, 10, 10, _ -> "timo:pitcher_plant"
                ));
        generator.configuredFeature("timo", "pitcher_plant_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.SimpleBlockFeature(
                        PITCHER_PLANT, Map.of("half", "lower")
                ));
        generator.configuredFeature("timo", "pitcher_plant")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.SimpleBlockFeature(
                        PITCHER_PLANT, Map.of("half", "lower")
                ));
        generator.configuredFeature("timo", "torchflower_patch", Generator.Range.to(FLOWER_FEATURE_REMOVED - 1))
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.FlowerConfiguredFeature(
                        12, 10, 10, _ -> "timo:torchflower"
                ));
        generator.configuredFeature("timo", "torchflower_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.SimpleBlockFeature(
                        TORCHFLOWER, Map.of()
                ));
        generator.configuredFeature("timo", "torchflower")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.SimpleBlockFeature(
                        TORCHFLOWER, Map.of()
                ));

        generator.configuredFeature("timo", "rich/acacia")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.ForkingTrunkPlacer(5, 2, 2),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.AcaciaFoliagePlacer(2, 0)
                ));
        generator.configuredFeature("timo", "rich/birch")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(1)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(5, 2, 0),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.BlobFoliagePlacer(3, 0, 2)
                ));
        generator.configuredFeature("timo", "rich/cherry")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer(7, 1, 0,
                                List.of(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(1, 1),
                                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(2, 1),
                                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.WeightedListEntry(3, 1)),
                                new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(2, 2),
                                new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(-4, -3),
                                new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryTrunkPlacer.Uniform(-1, 0)),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.CherryFoliagePlacer(4, 0, 5,
                                0.25f, 0.25f, 0.16666667f, 0.33333334f)
                ));
        generator.configuredFeature("timo", "rich/dark_oak")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.ThreeLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.of(1), OptionalInt.of(1), OptionalInt.of(2)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.DarkOakTrunkPlacer(6, 2, 1),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.DarkOakFoliagePlacer(0, 0)
                ));
        generator.configuredFeature("timo", "rich/fancy_oak")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(0), OptionalInt.of(0), OptionalInt.of(4), OptionalInt.of(0)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.FancyTrunkPlacer(3, 11, 0),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.FancyFoliagePlacer(4, 4, 2)
                ));
        generator.configuredFeature("timo", "rich/mega_spruce")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(1), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.GiantTrunkPlacer(13, 2, 14),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.MegaPineFoliagePlacer(0, 0,
                                new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.MegaPineFoliagePlacer.Uniform(13, 17)),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.AlterGroundDecorator(GOLD_BLOCK)
                ));
        generator.configuredFeature("timo", "rich/oak")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(1), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(1)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(4, 2, 0),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.BlobFoliagePlacer(3, 0, 2)
                ));
        generator.configuredFeature("timo", "rich/spruce")
                .configuredFeature(new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature(
                        true, NETHERITE_BLOCK, DIAMOND_BLOCK,
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.TwoLayersFeatureSize(
                                OptionalInt.of(2), OptionalInt.of(0), OptionalInt.empty(), OptionalInt.of(2)
                        ),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.StraightTrunkPlacer(5, 2, 1),
                        new Generator.ConfiguredFeatureGenerator.TreeConfiguredFeature.SpruceFoliagePlacer(3, 1, 1)
                ));
    }
}
