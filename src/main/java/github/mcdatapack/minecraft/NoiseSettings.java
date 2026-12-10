package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Either;
import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Items.*;

public class NoiseSettings {
    public static void generateNoiseSettings(Generator generator) {
        generator.noiseSettings("timo", "rich", Generator.Range.to(121))
                .seaLevel(-550)
                .aquifersEnabled()
                .oreVeinsEnabled()
                .legacyRandomSource()
                .defaultBlock(STONE)
                .defaultFluid(WATER)
                .minY(-512)
                .height(1024)
                .sizeHorizontal(2)
                .sizeVertical(1)
                .surfaceRule(new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                        new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(-1, 0, false),
                                                new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                                new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(0, 0, false),
                                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(GRASS_BLOCK)
                                                        ),
                                                        new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                                )
                                        )
                                ),
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(-6, -1, true),
                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, true, 0),
                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                        )
                                ),
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(false, 0, false, 0),
                                                        new Generator.NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                                                ),
                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(GRAVEL)
                                        )
                                )
                        ),
                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                new Generator.NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:obsidian",
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-490),
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-450)
                                ),
                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(OBSIDIAN)
                        ),
                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                new Generator.NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:deepslate",
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(0),
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(10)
                                ),
                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DEEPSLATE)
                        )
                ))
                .configureNoiseRouter()
                .barrier(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelFloodedness(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelSpread(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .lava(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .temperature(new Generator.NoiseSettingsGenerator.NoiseRouter.ShiftedNoise(
                        _ -> "temperature", .25, 0, Either.right(_ -> "shift_x"), Either.left(0.0), Either.right(_ -> "shift_z")
                ))
                .vegetation(new Generator.NoiseSettingsGenerator.NoiseRouter.Noise(
                        _ -> "vegetation", .25, .25
                ))
                .continents(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .erosion(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .depth(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(2))
                .ridges(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .initialDensityWithoutJaggedness(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .finalDensity(new Generator.NoiseSettingsGenerator.NoiseRouter.Squeeze(
                        new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.64),
                                new Generator.NoiseSettingsGenerator.NoiseRouter.Interpolated(
                                        new Generator.NoiseSettingsGenerator.NoiseRouter.BlendDensity(
                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-.234375),
                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                        -512, -500, 0, 1
                                                                ),
                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.234375),
                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-23.4375),
                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                                                500, 800, 1, 0
                                                                                        ),
                                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(23.44),
                                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.OldBlendedNoise(
                                                                                                        .25, .25, 100, 200, 8
                                                                                                )
                                                                                        )
                                                                                )
                                                                        )
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                ))
                .veinToggle(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinRidged(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinGap(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0));
        generator.noiseSettings("timo", "rich", Generator.Range.from(122))
                .seaLevel(-550)
                .aquifersEnabled()
                .oreVeinsEnabled()
                .legacyRandomSource()
                .defaultBlock(STONE)
                .defaultFluid(WATER)
                .minY(-512)
                .height(1024)
                .sizeHorizontal(2)
                .sizeVertical(1)
                .surfaceRule(new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                        new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(-1, 0, false),
                                                new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                                new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(0, 0, false),
                                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(GRASS_BLOCK)
                                                        ),
                                                        new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                                )
                                        )
                                ),
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.WaterSurfaceCondition(-6, -1, true),
                                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, true, 0),
                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                        )
                                ),
                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new Generator.NoiseSettingsGenerator.SequenceSurfaceRule(
                                                new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                                        new Generator.NoiseSettingsGenerator.StoneDepthSurfaceCondition(false, 0, false, 0),
                                                        new Generator.NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                                                ),
                                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(GRAVEL)
                                        )
                                )
                        ),
                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                new Generator.NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:obsidian",
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-490),
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-450)
                                ),
                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(OBSIDIAN)
                        ),
                        new Generator.NoiseSettingsGenerator.ConditionSurfaceRule(
                                new Generator.NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:deepslate",
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(0),
                                        new Generator.NoiseSettingsGenerator.VerticalGradientCondition.Absolute(10)
                                ),
                                new Generator.NoiseSettingsGenerator.BlockSurfaceRule(DEEPSLATE)
                        ),
                        new Generator.NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                ))
                .configureNoiseRouter()
                .barrier(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelFloodedness(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelSpread(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .lava(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .temperature(new Generator.NoiseSettingsGenerator.NoiseRouter.ShiftedNoise(
                        _ -> "temperature", .25, 0, Either.right(_ -> "shift_x"), Either.left(0.0), Either.right(_ -> "shift_z")
                ))
                .vegetation(new Generator.NoiseSettingsGenerator.NoiseRouter.Noise(
                        _ -> "vegetation", .25, .25
                ))
                .continents(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .erosion(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .depth(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(2))
                .ridges(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .initialDensityWithoutJaggedness(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .finalDensity(new Generator.NoiseSettingsGenerator.NoiseRouter.Squeeze(
                        new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.64),
                                new Generator.NoiseSettingsGenerator.NoiseRouter.Interpolated(
                                        new Generator.NoiseSettingsGenerator.NoiseRouter.BlendDensity(
                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-.234375),
                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                        -512, -500, 0, 1
                                                                ),
                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.234375),
                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-23.4375),
                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                                                500, 800, 1, 0
                                                                                        ),
                                                                                        new Generator.NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(23.44),
                                                                                                new Generator.NoiseSettingsGenerator.NoiseRouter.OldBlendedNoise(
                                                                                                        .25, .25, 100, 200, 8
                                                                                                )
                                                                                        )
                                                                                )
                                                                        )
                                                                )
                                                        )
                                                )
                                        )
                                )
                        )
                ))
                .veinToggle(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinRidged(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinGap(new Generator.NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0));
    }
}
