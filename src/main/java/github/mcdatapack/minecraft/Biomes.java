package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.BiomeGenerator;
import github.mcdatapack.minecraft.api.DecorationStep;
import github.mcdatapack.minecraft.api.Generator;

import java.util.OptionalInt;

import static github.mcdatapack.minecraft.Main.*;

public class Biomes {
    public static void generateBiomes(Generator generator) {
            generator.biome("minecraft", "cherry_grove", new Generator.Range(CHERRY, CAMEL.sub(1)))
                .effects(new BiomeGenerator.Effects(-1, -1, -1, -1, -1, -1, "", OptionalInt.empty()))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]
                ));

        generator.biome("timo", "rich", Generator.Range.from(DIMENSIONS))
                .category(BiomeGenerator.Category.PLAINS)
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        0x78a7ff, 0xc0d8ff, 0x3f76e4, 0x50533, 0x67ff49, 0x67ff49,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "acacia_forest", Generator.Range.from(DIMENSIONS))
                .category(BiomeGenerator.Category.SAVANNA)
                .temperature(1.2)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        7907327, 12638463, 4159204, 329011, 10354571, 10354571,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/acacia")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "birch_forest", Generator.Range.from(DIMENSIONS))
                .category(BiomeGenerator.Category.FOREST)
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        7907327, 12638463, 2707096, 329011, 1741826, 1741826,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/birch")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "cherry_forest", Generator.Range.from(CHERRY))
                .category(BiomeGenerator.Category.FOREST)
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        16761082, 16761082, 16761082, 329011, 16688636, 16688636,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/cherry")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "oak_forest", Generator.Range.from(DIMENSIONS))
                .category(BiomeGenerator.Category.FOREST)
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        7907327, 12638463, 3367875, 329011, 1878272, 1878272,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/oak")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/fancy_oak")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/dark_oak")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "spruce_forest", Generator.Range.from(DIMENSIONS))
                .category(BiomeGenerator.Category.FOREST)
                .temperature(.5)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new BiomeGenerator.Effects(
                        7907327, 12638463, 1458582, 329011, 1919253, 1919253,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new BiomeGenerator.Spawners(
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[]{
                                new BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new BiomeGenerator.Spawner[0],
                        new BiomeGenerator.Spawner[0]))
                .feature(DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(DecorationStep.LAKES, _ -> "spring_water")
                .feature(DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/spruce")
                .feature(DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/mega_spruce")
                .feature(DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
    }
}
