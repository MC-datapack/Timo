package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Either;
import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.NoiseSettingsGenerator;
import github.mcdatapack.minecraft.api.OverlayAccess;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Items.DEEPSLATE;
import static github.mcdatapack.minecraft.Main.*;

public class NoiseSettings {
    public static void generateNoiseSettings(Generator generator) {
        generator.noiseSettings("timo", "rich", new Generator.Range(DIMENSIONS, OverlayAccess.Overlay.byIndex(121)))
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
                .surfaceRule(new NoiseSettingsGenerator.SequenceSurfaceRule(
                        new NoiseSettingsGenerator.SequenceSurfaceRule(
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new NoiseSettingsGenerator.WaterSurfaceCondition(-1, 0, false),
                                                new NoiseSettingsGenerator.SequenceSurfaceRule(
                                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                                new NoiseSettingsGenerator.WaterSurfaceCondition(0, 0, false),
                                                                new NoiseSettingsGenerator.BlockSurfaceRule(GRASS_BLOCK)
                                                        ),
                                                        new NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                                )
                                        )
                                ),
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.WaterSurfaceCondition(-6, -1, true),
                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, true, 0),
                                                new NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                        )
                                ),
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new NoiseSettingsGenerator.SequenceSurfaceRule(
                                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(false, 0, false, 0),
                                                        new NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                                                ),
                                                new NoiseSettingsGenerator.BlockSurfaceRule(GRAVEL)
                                        )
                                )
                        ),
                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                new NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:obsidian",
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-490),
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-450)
                                ),
                                new NoiseSettingsGenerator.BlockSurfaceRule(OBSIDIAN)
                        ),
                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                new NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:deepslate",
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(0),
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(10)
                                ),
                                new NoiseSettingsGenerator.BlockSurfaceRule(DEEPSLATE)
                        )
                ))
                .configureNoiseRouter()
                .barrier(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelFloodedness(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelSpread(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .lava(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .temperature(new NoiseSettingsGenerator.NoiseRouter.ShiftedNoise(
                        _ -> "temperature", .25, 0, Either.right(_ -> "shift_x"), Either.left(0.0), Either.right(_ -> "shift_z")
                ))
                .vegetation(new NoiseSettingsGenerator.NoiseRouter.Noise(
                        _ -> "vegetation", .25, .25
                ))
                .continents(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .erosion(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .depth(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(2))
                .ridges(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .initialDensityWithoutJaggedness(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .finalDensity(new NoiseSettingsGenerator.NoiseRouter.Squeeze(
                        new NoiseSettingsGenerator.NoiseRouter.Mul(
                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.64),
                                new NoiseSettingsGenerator.NoiseRouter.Interpolated(
                                        new NoiseSettingsGenerator.NoiseRouter.BlendDensity(
                                                new NoiseSettingsGenerator.NoiseRouter.Add(
                                                        new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-.234375),
                                                        new NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                new NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                        -512, -500, 0, 1
                                                                ),
                                                                new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                        new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.234375),
                                                                        new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-23.4375),
                                                                                new NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                                        new NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                                                500, 800, 1, 0
                                                                                        ),
                                                                                        new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(23.44),
                                                                                                new NoiseSettingsGenerator.NoiseRouter.OldBlendedNoise(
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
                .veinToggle(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinRidged(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinGap(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0));
        generator.noiseSettings("timo", "rich", Generator.Range.from(OverlayAccess.Overlay.byIndex(122)))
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
                .surfaceRule(new NoiseSettingsGenerator.SequenceSurfaceRule(
                        new NoiseSettingsGenerator.SequenceSurfaceRule(
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new NoiseSettingsGenerator.WaterSurfaceCondition(-1, 0, false),
                                                new NoiseSettingsGenerator.SequenceSurfaceRule(
                                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                                new NoiseSettingsGenerator.WaterSurfaceCondition(0, 0, false),
                                                                new NoiseSettingsGenerator.BlockSurfaceRule(GRASS_BLOCK)
                                                        ),
                                                        new NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                                )
                                        )
                                ),
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.WaterSurfaceCondition(-6, -1, true),
                                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, true, 0),
                                                new NoiseSettingsGenerator.BlockSurfaceRule(DIRT)
                                        )
                                ),
                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(true, 0, false, 0),
                                        new NoiseSettingsGenerator.SequenceSurfaceRule(
                                                new NoiseSettingsGenerator.ConditionSurfaceRule(
                                                        new NoiseSettingsGenerator.StoneDepthSurfaceCondition(false, 0, false, 0),
                                                        new NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                                                ),
                                                new NoiseSettingsGenerator.BlockSurfaceRule(GRAVEL)
                                        )
                                )
                        ),
                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                new NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:obsidian",
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-490),
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(-450)
                                ),
                                new NoiseSettingsGenerator.BlockSurfaceRule(OBSIDIAN)
                        ),
                        new NoiseSettingsGenerator.ConditionSurfaceRule(
                                new NoiseSettingsGenerator.VerticalGradientCondition(
                                        "minecraft:deepslate",
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(0),
                                        new NoiseSettingsGenerator.VerticalGradientCondition.Absolute(10)
                                ),
                                new NoiseSettingsGenerator.BlockSurfaceRule(DEEPSLATE)
                        ),
                        new NoiseSettingsGenerator.BlockSurfaceRule(STONE)
                ))
                .configureNoiseRouter()
                .barrier(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelFloodedness(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .fluidLevelSpread(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .lava(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .temperature(new NoiseSettingsGenerator.NoiseRouter.ShiftedNoise(
                        _ -> "temperature", .25, 0, Either.right(_ -> "shift_x"), Either.left(0.0), Either.right(_ -> "shift_z")
                ))
                .vegetation(new NoiseSettingsGenerator.NoiseRouter.Noise(
                        _ -> "vegetation", .25, .25
                ))
                .continents(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .erosion(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .depth(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(2))
                .ridges(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(1))
                .initialDensityWithoutJaggedness(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .finalDensity(new NoiseSettingsGenerator.NoiseRouter.Squeeze(
                        new NoiseSettingsGenerator.NoiseRouter.Mul(
                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.64),
                                new NoiseSettingsGenerator.NoiseRouter.Interpolated(
                                        new NoiseSettingsGenerator.NoiseRouter.BlendDensity(
                                                new NoiseSettingsGenerator.NoiseRouter.Add(
                                                        new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-.234375),
                                                        new NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                new NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                        -512, -500, 0, 1
                                                                ),
                                                                new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                        new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(.234375),
                                                                        new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(-23.4375),
                                                                                new NoiseSettingsGenerator.NoiseRouter.Mul(
                                                                                        new NoiseSettingsGenerator.NoiseRouter.YClampedGradient(
                                                                                                500, 800, 1, 0
                                                                                        ),
                                                                                        new NoiseSettingsGenerator.NoiseRouter.Add(
                                                                                                new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(23.44),
                                                                                                new NoiseSettingsGenerator.NoiseRouter.OldBlendedNoise(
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
                .veinToggle(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinRidged(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0))
                .veinGap(new NoiseSettingsGenerator.NoiseRouter.ConstantValueDensityFunction(0));
    }
}
