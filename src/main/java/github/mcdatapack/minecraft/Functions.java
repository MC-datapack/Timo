package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.FunctionGenerator;
import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Pair;

import java.util.List;
import java.util.Map;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class Functions {
    public static void generateFunctions(Generator generator) {
        generator.function("timo", "information")
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@a",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("Thank you for downloading Timo.")
                ))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@a",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("Timo adds many new recipes, advancements, and structures, and Timo improves many vanilla Loot Tables.")
                ));
        generator.function("timo", "dimension_badlands", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/badlands\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/badlands\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/badlands",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_basalt_deltas", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/basalt_deltas\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/basalt_deltas\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/basalt_deltas",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_cherry_grove", Generator.Range.from(CHERRY))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/cherry_grove\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/cherry_grove\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/cherry_grove",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_deep_frozen_ocean", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/deep_frozen_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/deep_frozen_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/deep_frozen_ocean",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_deep_lukewarm_ocean", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/deep_lukewarm_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/deep_lukewarm_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/deep_lukewarm_ocean",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_flower_forest", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/flower_forest\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/flower_forest\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/flower_forest",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_mushroom_fields", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/mushroom_fields\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/mushroom_fields\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/mushroom_fields",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_rich", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:rich\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:rich\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:rich",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_soul_sand_valley", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/soul_sand_valley\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/soul_sand_valley\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/soul_sand_valley",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_swamp", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/swamp\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/swamp\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/swamp",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "dimension_warm_ocean", Generator.Range.from(DIMENSIONS))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "{Dimension:\"timo:single_biome/warm_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runner")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("nbt", "!{Dimension:\"timo:single_biome/warm_ocean\"}"),
                        new FunctionGenerator.TagCommand(true, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "timo:single_biome/warm_ocean",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runnerONE"),
                        new FunctionGenerator.TagCommand(false, "runnerONE")
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.ExecuteInCommand(
                                _ -> "overworld",
                                new FunctionGenerator.TeleportCommand("~", "~", "~")
                        )
                ))
                .addCommand(new FunctionGenerator.ExecuteIfPlayerCommand(
                        Pair.of("tag", "runner"),
                        new FunctionGenerator.TagCommand(false, "runner")
                ));
        generator.function("timo", "advancement_rewards/illegal_master")
                .addCommand(new FunctionGenerator.GiveCommand(BEDROCK, 2))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Illegal Master you obtained 2 Bedrock.")
                ));
        generator.function("timo", "advancement_rewards/inf20100227-1433", Generator.Range.to(NETHER.sub(1)))
                .addCommand(new FunctionGenerator.AdvancementGrantCommand(_ -> "patrick:overpowered"))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 64))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("For completing INF 20100227-1433 you obtained 64 Diamond Blocks,")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(ENCHANTED_GOLDEN_APPLE, 12))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("12 Enchanted Golden Apples and")
                ))
                .addCommand(new FunctionGenerator.ExperienceAddCommand(1000))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("1000 Levels.")
                ));
        generator.function("timo", "advancement_rewards/inf20100227-1433", Generator.Range.from(NETHER))
                .addCommand(new FunctionGenerator.AdvancementGrantCommand(_ -> "patrick:overpowered"))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 64))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("For completing INF 20100227-1433 you obtained 64 Diamond Blocks,")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(NETHERITE_BLOCK, 64))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("64 Netherite Blocks,")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(ENCHANTED_GOLDEN_APPLE, 12))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("12 Enchanted Golden Apples and")
                ))
                .addCommand(new FunctionGenerator.ExperienceAddCommand(1000))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("1000 Levels.")
                ));
        generator.function("timo", "advancement_rewards/inf20100611")
                .addCommand(new FunctionGenerator.AdvancementGrantCommand(_ -> "story/mine_diamond"))
                .addCommand(new FunctionGenerator.GiveCommand(ELYTRA, 1))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("For completing INF 20100611 you obtained an Elytra,")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND, 12))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("12 Diamonds,")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(EMERALD, 64))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("64 Emeralds and")
                ))
                .addCommand(new FunctionGenerator.ExperienceAddCommand(100))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .color("dark_purple")
                                .text("100 Levels.")
                ));
        generator.function("timo", "advancement_rewards/legacy_master", Generator.Range.to(NETHER.sub(1)))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 128))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Legacy Master you obtained 128 Diamond Blocks")
                ));
        generator.function("timo", "advancement_rewards/legacy_master", Generator.Range.from(NETHER))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 64))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Legacy Master you obtained 64 Diamond Blocks and")
                ))
                .addCommand(new FunctionGenerator.GiveCommand(NETHERITE_BLOCK, 16))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("16 Netherite Blocks.")
                ));
        generator.function("timo", "advancement_rewards/loot_master", Generator.Range.to(STRUCTURE.sub(1)))
                .addCommand(new FunctionGenerator.GiveCommand(DIAMOND_BLOCK, 32))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Loot Master you obtained 32 Diamond Blocks")
                ));
        generator.function("timo", "advancement_rewards/loot_master", Generator.Range.from(STRUCTURE))
                .addCommand(new FunctionGenerator.LootGiveCommand(_ -> "patrick:chests/redstone_chamber_secret"))
                .addCommand(new FunctionGenerator.TellrawCommand(
                        "@p",
                        new FunctionGenerator.TellrawCommand.Text()
                                .text("For completing Loot Master you obtained the loot of the Redstone Chamber secret")
                ));
        //TODO: for testing
        //List<String> mobHeads = List.copyOf(MOB_HEAD_TEXTURES.values());
        //FunctionGenerator placeMobHeads = generator.function("timo", "place_mob_heads");
        //for (int i = 0; i < mobHeads.size(); i++) {
        //    final int j = i;
        //    placeMobHeads.addCommand(new FunctionGenerator.SetBlockCommand(
        //            "~" + j, "~", "~", PLAYER_HEAD,
        //            Map.of(v -> v < 33 ? "SkullOwner" : "profile",
        //                    v -> v < 33 ? "{Properties:{textures:[{Value:\"" + mobHeads.get(j) + "\"}]}}" :
        //                            "{properties:[{name:\"textures\",value:\"" + mobHeads.get(j) + "\"}]}")
        //    ));
        //    placeMobHeads.addCommand(new FunctionGenerator.SetBlockCommand(
        //            "~" + j, "~1", "~", PLAYER_WALL_HEAD,
        //            Map.of(v -> v < 33 ? "SkullOwner" : "profile",
        //                    v -> v < 33 ? "{Properties:{textures:[{Value:\"" + mobHeads.get(j) + "\"}]}}" :
        //                            "{properties:[{name:\"textures\",value:\"" + mobHeads.get(j) + "\"}]}")
        //    ));
        //}
    }
}
