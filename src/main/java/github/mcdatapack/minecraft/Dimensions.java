package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Pair;

public class Dimensions {
    public static void generateDimensions(Generator generator) {
        generator.dimension("timo", "rich")
                .dimensionType(_ -> "timo:rich")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "timo:rich",
                        new Generator.DimensionGenerator.NoiseBiomeSource(
                                Pair.of(_ -> "timo:rich", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, .685, .405, 0, 0, 1, .7)),
                                Pair.of(_ -> "timo:cherry_forest", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, .8, .505, 0, 0, 1.01, .7)),
                                Pair.of(_ -> "timo:oak_forest", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.5, .2, 0, 0, 1, .8)),
                                Pair.of(_ -> "timo:spruce_forest", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .5, -.3, -.2, 0, 0, 1.2, .8)),
                                Pair.of(_ -> "timo:acacia_forest", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        1.2, .2, .1, 0, 0, 1.01, .1)),
                                Pair.of(_ -> "timo:birch_forest", new Generator.DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.4, -.2, .1, .1, 1, .5))
                        )
                ));
        generator.dimension("timo", "single_biome/badlands")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "badlands")
                ));
        generator.dimension("timo", "single_biome/basalt_deltas")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "basalt_deltas")
                ));
        generator.dimension("timo", "single_biome/cherry_grove")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "cherry_grove")
                ));
        generator.dimension("timo", "single_biome/deep_frozen_ocean")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "deep_frozen_ocean")
                ));
        generator.dimension("timo", "single_biome/deep_lukewarm_ocean")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "deep_lukewarm_ocean")
                ));
        generator.dimension("timo", "single_biome/flower_forest")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "flower_forest")
                ));
        generator.dimension("timo", "single_biome/mushroom_fields")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "mushroom_fields")
                ));
        generator.dimension("timo", "single_biome/swamp")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "swamp")
                ));
        generator.dimension("timo", "single_biome/warm_ocean")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "warm_ocean")
                ));
        generator.dimension("timo", "single_biome/soul_sand_valley")
                .dimensionType(_ -> "overworld")
                .generator(new Generator.DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:nether",
                        new Generator.DimensionGenerator.FixedBiomeSource(_ -> "soul_sand_valley")
                ));
    }
}
