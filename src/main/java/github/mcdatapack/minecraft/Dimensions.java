package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.DimensionGenerator;
import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Pair;

import static github.mcdatapack.minecraft.Main.*;

public class Dimensions {
    public static void generateDimensions(Generator generator) {
        generator.dimension("timo", "rich", new Generator.Range(DIMENSIONS, CHERRY.sub(1)))
                .dimensionType(_ -> "timo:rich")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "timo:rich",
                        new DimensionGenerator.NoiseBiomeSource(
                                Pair.of(_ -> "timo:rich", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, .685, .405, 0, 0, 1, .7)),
                                Pair.of(_ -> "timo:oak_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.5, .2, 0, 0, 1, .8)),
                                Pair.of(_ -> "timo:spruce_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .5, -.3, -.2, 0, 0, 1.2, .8)),
                                Pair.of(_ -> "timo:acacia_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        1.2, .2, .1, 0, 0, 1.01, .1)),
                                Pair.of(_ -> "timo:birch_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.4, -.2, .1, .1, 1, .5))
                        )
                ));
        generator.dimension("timo", "rich", Generator.Range.from(CHERRY.sub(1)))
                .dimensionType(_ -> "timo:rich")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "timo:rich",
                        new DimensionGenerator.NoiseBiomeSource(
                                Pair.of(_ -> "timo:rich", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, .685, .405, 0, 0, 1, .7)),
                                Pair.of(_ -> "timo:cherry_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, .8, .505, 0, 0, 1.01, .7)),
                                Pair.of(_ -> "timo:oak_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.5, .2, 0, 0, 1, .8)),
                                Pair.of(_ -> "timo:spruce_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .5, -.3, -.2, 0, 0, 1.2, .8)),
                                Pair.of(_ -> "timo:acacia_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        1.2, .2, .1, 0, 0, 1.01, .1)),
                                Pair.of(_ -> "timo:birch_forest", new DimensionGenerator.NoiseBiomeSource.NoiseConfig(
                                        .8, -.4, -.2, .1, .1, 1, .5))
                        )
                ));
        generator.dimension("timo", "single_biome/badlands", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "badlands")
                ));
        generator.dimension("timo", "single_biome/basalt_deltas", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "basalt_deltas")
                ));
        generator.dimension("timo", "single_biome/cherry_grove", Generator.Range.from(CHERRY))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "cherry_grove")
                ));
        generator.dimension("timo", "single_biome/deep_frozen_ocean", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "deep_frozen_ocean")
                ));
        generator.dimension("timo", "single_biome/deep_lukewarm_ocean", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "deep_lukewarm_ocean")
                ));
        generator.dimension("timo", "single_biome/flower_forest", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "flower_forest")
                ));
        generator.dimension("timo", "single_biome/mushroom_fields", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "mushroom_fields")
                ));
        generator.dimension("timo", "single_biome/swamp", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "swamp")
                ));
        generator.dimension("timo", "single_biome/warm_ocean", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:overworld",
                        new DimensionGenerator.FixedBiomeSource(_ -> "warm_ocean")
                ));
        generator.dimension("timo", "single_biome/soul_sand_valley", Generator.Range.from(DIMENSIONS))
                .dimensionType(_ -> "overworld")
                .generator(new DimensionGenerator.DimensionGen(
                        _ -> "minecraft:noise",
                        _ -> "minecraft:nether",
                        new DimensionGenerator.FixedBiomeSource(_ -> "soul_sand_valley")
                ));
    }
}
