package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class PlacedFeatures {
    public static void generatePlacedFeatures(Generator generator) {
        generator.placedFeature("timo", "pitcher_plant_patch", Generator.Range.to(FLOWER_FEATURE_REMOVED - 1))
                .configuredFeature(_ -> "timo:pitcher_plant_patch")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier());
        generator.placedFeature("timo", "pitcher_plant_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(_ -> "timo:pitcher_plant")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.CountPlacementModifier(96))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier(
                        new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-7, 7, 0),
                        new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-3, 3, 0)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.AirPlacementModifier());
        generator.placedFeature("timo", "pitcher_plant")
                .configuredFeature(_ -> "timo:pitcher_plant")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.ReplaceablePlacementModifier());
        generator.placedFeature("timo", "torchflower_patch", Generator.Range.to(FLOWER_FEATURE_REMOVED - 1))
                .configuredFeature(_ -> "timo:torchflower_patch")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier());
        generator.placedFeature("timo", "torchflower_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(_ -> "timo:torchflower")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.CountPlacementModifier(96))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier(
                        new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-7, 7, 0),
                        new Generator.PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-3, 3, 0)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.AirPlacementModifier());
        generator.placedFeature("timo", "torchflower")
                .configuredFeature(_ -> "timo:torchflower")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.ReplaceablePlacementModifier());
        generator.placedFeature("timo", "rich/acacia")
                .configuredFeature(_ -> "timo:rich/acacia")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(ACACIA_SAPLING));
        generator.placedFeature("timo", "rich/birch")
                .configuredFeature(_ -> "timo:rich/birch")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(BIRCH_SAPLING));
        generator.placedFeature("timo", "rich/cherry")
                .configuredFeature(_ -> "timo:rich/cherry")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(CHERRY_SAPLING));
        generator.placedFeature("timo", "rich/dark_oak")
                .configuredFeature(_ -> "timo:rich/dark_oak")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(DARK_OAK_SAPLING));
        generator.placedFeature("timo", "rich/fancy_oak")
                .configuredFeature(_ -> "timo:rich/fancy_oak")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(OAK_SAPLING));
        generator.placedFeature("timo", "rich/mega_spruce")
                .configuredFeature(_ -> "timo:rich/mega_spruce")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(SPRUCE_SAPLING));
        generator.placedFeature("timo", "rich/oak")
                .configuredFeature(_ -> "timo:rich/oak")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(OAK_SAPLING));
        generator.placedFeature("timo", "rich/spruce")
                .configuredFeature(_ -> "timo:rich/spruce")
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new Generator.PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.HeightmapPlacementModifier(Generator.Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new Generator.PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(SPRUCE_SAPLING));
    }
}
