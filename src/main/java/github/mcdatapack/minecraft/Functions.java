package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Pair;

import java.util.List;
import java.util.Map;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class Functions {
    public static void generateFunctions(Generator generator) {
        generator.function("timo", "information")
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@a",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("Thank you for downloading Timo.")
                ))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@a",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("Timo adds many new recipes, advancements, and structures, and Timo improves many vanilla Loot Tables.")
                ));
        generator.function("timo", "dimension_badlands")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/badlands\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/badlands\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/badlands",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_basalt_deltas")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/basalt_deltas\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/basalt_deltas\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/basalt_deltas",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_cherry_grove")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/cherry_grove\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/cherry_grove\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/cherry_grove",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_deep_frozen_ocean")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/deep_frozen_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/deep_frozen_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/deep_frozen_ocean",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_deep_lukewarm_ocean")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/deep_lukewarm_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/deep_lukewarm_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/deep_lukewarm_ocean",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_flower_forest")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/flower_forest\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/flower_forest\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/flower_forest",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_mushroom_fields")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/mushroom_fields\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/mushroom_fields\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/mushroom_fields",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_rich")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:rich\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:rich\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:rich",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_soul_sand_valley")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/soul_sand_valley\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/soul_sand_valley\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/soul_sand_valley",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_swamp")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/swamp\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/swamp\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/swamp",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_warm_ocean")
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/warm_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/warm_ocean\"}"),
                        new Generator.FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/warm_ocean",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new Generator.FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new Generator.FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new Generator.FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new Generator.FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "advancement_rewards/illegal_master")
                .addCommand(new Generator.FunctionGenerator.GiveCommand(BEDROCK, 2))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Illegal Master you obtained 2 Bedrock.")
                ));
        generator.function("timo", "advancement_rewards/inf20100227-1433")
                .addCommand(new Generator.FunctionGenerator.AdvancementGrantCommand(_ -> "patrick:overpowered"))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 64))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("For completing INF 20100227-1433 you obtained 64 Diamond Blocks,")
                ))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(NETHERITE_BLOCK, 64))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("64 Netherite Blocks,")
                ))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(ENCHANTED_GOLDEN_APPLE, 12))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("12 Enchanted Golden Apples and")
                ))
                .addCommand(new Generator.FunctionGenerator.ExperienceAddCommand(1000))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("1000 Levels.")
                ));
        generator.function("timo", "advancement_rewards/inf20100611")
                .addCommand(new Generator.FunctionGenerator.AdvancementGrantCommand(_ -> "story/mine_diamond"))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(ELYTRA, 1))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("For completing INF 20100611 you obtained an Elytra,")
                ))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(DIAMOND, 12))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("12 Diamonds,")
                ))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(EMERALD, 64))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("64 Emeralds and")
                ))
                .addCommand(new Generator.FunctionGenerator.ExperienceAddCommand(100))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("100 Levels.")
                ));
        generator.function("timo", "advancement_rewards/legacy_master")
                .addCommand(new Generator.FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 64))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Legacy Master you obtained 64 Diamond Blocks and")
                ))
                .addCommand(new Generator.FunctionGenerator.GiveCommand(NETHERITE_BLOCK, 16))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("16 Netherite Blocks.")
                ));
        generator.function("timo", "advancement_rewards/loot_master")
                .addCommand(new Generator.FunctionGenerator.LootGiveCommand(_ -> "patrick:chests/redstone_chamber_secret"))
                .addCommand(new Generator.FunctionGenerator.TellrawCommand(
                        "@p",
                        new Generator.FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Loot Master you obtained the loot of the Redstone Chamber secret")
                ));
        List<String> mobHeads = List.copyOf(MOB_HEAD_TEXTURES.values());
        Generator.FunctionGenerator placeMobHeads = generator.function("timo", "place_mob_heads");
        for (int i = 0; i < mobHeads.size(); i++) {
            final int j = i;
            placeMobHeads.addCommand(new Generator.FunctionGenerator.SetBlockCommand(
                    "~" + j, "~", "~", PLAYER_HEAD,
                    Map.of(v -> v < 33 ? "SkullOwner" : "profile",
                            v -> v < 33 ? "{Properties:{textures:[{Value:\"" + mobHeads.get(j) + "\"}]}}" :
                                    "{properties:[{name:\"textures\",value:\"" + mobHeads.get(j) + "\"}]}")
            ));
            placeMobHeads.addCommand(new Generator.FunctionGenerator.SetBlockCommand(
                    "~" + j, "~1", "~", PLAYER_WALL_HEAD,
                    Map.of(v -> v < 33 ? "SkullOwner" : "profile",
                            v -> v < 33 ? "{Properties:{textures:[{Value:\"" + mobHeads.get(j) + "\"}]}}" :
                                    "{properties:[{name:\"textures\",value:\"" + mobHeads.get(j) + "\"}]}")
            ));
        }
    }
}
