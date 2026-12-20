package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Heightmap;
import github.mcdatapack.minecraft.api.PlacedFeatureGenerator;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class PlacedFeatures {
    public static void generatePlacedFeatures(Generator generator) {
        generator.placedFeature("timo", "pitcher_plant_patch", new Generator.Range(FEATURES, FLOWER_FEATURE_REMOVED.sub(1)))
                .configuredFeature(_ -> "timo:pitcher_plant_patch")
                .addPlacementModifier(new PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier());
        generator.placedFeature("timo", "pitcher_plant_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(_ -> "timo:pitcher_plant")
                .addPlacementModifier(new PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.CountPlacementModifier(96))
                .addPlacementModifier(new PlacedFeatureGenerator.RandomOffsetPlacementModifier(
                        new PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-7, 7, 0),
                        new PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-3, 3, 0)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.AirPlacementModifier());
        generator.placedFeature("timo", "pitcher_plant", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:pitcher_plant")
                .addPlacementModifier(new PlacedFeatureGenerator.ReplaceablePlacementModifier());
        generator.placedFeature("timo", "torchflower_patch", new Generator.Range(FEATURES, FLOWER_FEATURE_REMOVED.sub(1)))
                .configuredFeature(_ -> "timo:torchflower_patch")
                .addPlacementModifier(new PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier());
        generator.placedFeature("timo", "torchflower_patch", Generator.Range.from(FLOWER_FEATURE_REMOVED))
                .configuredFeature(_ -> "timo:torchflower")
                .addPlacementModifier(new PlacedFeatureGenerator.RaritiyFilterPlacementModifier(12))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.MOTION_BLOCKING))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.CountPlacementModifier(96))
                .addPlacementModifier(new PlacedFeatureGenerator.RandomOffsetPlacementModifier(
                        new PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-7, 7, 0),
                        new PlacedFeatureGenerator.RandomOffsetPlacementModifier.Trapezoid(-3, 3, 0)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.AirPlacementModifier());
        generator.placedFeature("timo", "torchflower", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:torchflower")
                .addPlacementModifier(new PlacedFeatureGenerator.ReplaceablePlacementModifier());
        generator.placedFeature("timo", "rich/acacia", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/acacia")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(ACACIA_SAPLING));
        generator.placedFeature("timo", "rich/birch", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/birch")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(BIRCH_SAPLING));
        generator.placedFeature("timo", "rich/cherry", Generator.Range.from(CHERRY))
                .configuredFeature(_ -> "timo:rich/cherry")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(CHERRY_SAPLING));
        generator.placedFeature("timo", "rich/dark_oak", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/dark_oak")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(DARK_OAK_SAPLING));
        generator.placedFeature("timo", "rich/fancy_oak", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/fancy_oak")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(OAK_SAPLING));
        generator.placedFeature("timo", "rich/mega_spruce", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/mega_spruce")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(SPRUCE_SAPLING));
        generator.placedFeature("timo", "rich/oak", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/oak")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(OAK_SAPLING));
        generator.placedFeature("timo", "rich/spruce", Generator.Range.from(FEATURES))
                .configuredFeature(_ -> "timo:rich/spruce")
                .addPlacementModifier(new PlacedFeatureGenerator.WeightedCountPlacementModifier(
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(0, 9),
                        new PlacedFeatureGenerator.WeightedCountPlacementModifier.WeightedListEntry(1, 1)
                ))
                .addPlacementModifier(new PlacedFeatureGenerator.InSquarePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SurfaceWaterDepthFilterPlacementModifier(0))
                .addPlacementModifier(new PlacedFeatureGenerator.HeightmapPlacementModifier(Heightmap.OCEAN_FLOOR))
                .addPlacementModifier(new PlacedFeatureGenerator.BiomePlacementModifier())
                .addPlacementModifier(new PlacedFeatureGenerator.SaplingWouldSurvivePlacementModifier(SPRUCE_SAPLING));
    }
}
