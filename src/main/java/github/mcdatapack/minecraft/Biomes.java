package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import java.util.OptionalInt;

public class Biomes {
    public static void generateBiomes(Generator generator) {
        generator.biome("timo", "rich")
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        0x78a7ff, 0xc0d8ff, 0x3f76e4, 0x50533, 0x67ff49, 0x67ff49,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "acacia_forest")
                .temperature(1.2)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        7907327, 12638463, 4159204, 329011, 10354571, 10354571,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/acacia")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "birch_forest")
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        7907327, 12638463, 2707096, 329011, 1741826, 1741826,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/birch")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "cherry_forest")
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        16761082, 16761082, 16761082, 329011, 16688636, 16688636,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/cherry")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "oak_forest")
                .temperature(.8)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        7907327, 12638463, 3367875, 329011, 1878272, 1878272,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/oak")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/fancy_oak")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/dark_oak")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
        generator.biome("timo", "spruce_forest")
                .temperature(.5)
                .downfall(.4)
                .hasPrecipitation(false)
                .effects(new Generator.BiomeGenerator.Effects(
                        7907327, 12638463, 1458582, 329011, 1919253, 1919253,
                        "minecraft:ambient.cave", OptionalInt.empty()
                ))
                .spawners(new Generator.BiomeGenerator.Spawners(
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "pig", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sniffer", 4, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "sheep", 5, 1, 25),
                                new Generator.BiomeGenerator.Spawner(_ -> "cow", 4, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "axolotl", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[]{
                                new Generator.BiomeGenerator.Spawner(_ -> "glow_squid", 5, 1, 25)
                        },
                        new Generator.BiomeGenerator.Spawner[0],
                        new Generator.BiomeGenerator.Spawner[0]))
                .feature(Generator.DecorationStep.LAKES, _ -> "lake_lava_underground")
                .feature(Generator.DecorationStep.LAKES, _ -> "spring_water")
                .feature(Generator.DecorationStep.LOCAL_MODIFICATIONS, _ -> "amethyst_geode")
                .feature(Generator.DecorationStep.UNDERGROUND_STRUCTURES, _ -> "monster_room")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_coal_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_upper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_middle")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_iron_small")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_gold_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_redstone_lower")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_large")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_diamond_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_lapis_buried")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_copper")
                .feature(Generator.DecorationStep.UNDERGROUND_ORES, _ -> "ore_emerald")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "patch_grass_plain")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:pitcher_plant_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:torchflower_patch")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/spruce")
                .feature(Generator.DecorationStep.VEGETAL_DECORATION, _ -> "timo:rich/mega_spruce")
                .feature(Generator.DecorationStep.TOP_LAYER_MODIFICATION, _ -> "freeze_top_layer");
    }
}
