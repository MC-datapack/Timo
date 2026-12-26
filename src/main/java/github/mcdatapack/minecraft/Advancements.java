package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;
import static github.mcdatapack.minecraft.Main.BREEZE_ROD;
import static github.mcdatapack.minecraft.Main.SULFUR;

public class Advancements {
    public static void generateAdvancements(Generator generator) {
        generateOverpowered(generator);

        VersionId recipesRoot = _ -> "timo:tab_recipes/root";
        generator.advancement("timo", "tab_recipes/root", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CRAFTING_TABLE, false
                        ))
                        .title("Crafting")
                        .description("")
                        .background(v -> v < 64 ? "minecraft:textures/block/crafting_table_side.png" : "minecraft:block/crafting_table_side")
                        .showToast(false)
                        .announceToChat(false)
                        .hidden(false))
                .criterion("tick", new AdvancementGenerator.Tick());
        generateRecipeAdvancements(generator, recipesRoot);

        VersionId timoRoot = _ -> "timo:tab_timo/root";
        generator.advancement("timo", "tab_timo/root")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIRT, false
                        ))
                        .title("Timo")
                        .description("")
                        .background(v -> v < 64 ? "minecraft:textures/block/grass_block_top.png" : "minecraft:block/grass_block_top")
                        .showToast(false)
                        .announceToChat(false))
                .criterion("tick", new AdvancementGenerator.Tick())
                .rewardFunction(_ -> "timo:information");
        generateDamageAdvancements(generator, timoRoot);
        generateFallAdvancements(generator, timoRoot);
        generateIllegalAdvancements(generator, timoRoot);
        generateIllegalMaster(generator);
        generateLegacyAdvancements(generator, timoRoot);
        generateLegacyMaster(generator, timoRoot);
        generateLootAdvancements(generator, timoRoot);
        generateLootMaster(generator);
    }

    private static void generateOverpowered(Generator generator) {
        generator.advancement("patrick", "overpowered")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ENCHANTED_GOLDEN_APPLE, false
                        ))
                        .title("OVERPOWERED!")
                        .description("Obtain an Enchated Golden Apple")
                        .frame(AdvancementGenerator.Display.Frame.GOAL)
                )
                .parent(_ -> "minecraft:husbandry/plant_seed")
                .criterion("enchanted_golden_apple", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(ENCHANTED_GOLDEN_APPLE)
                                )
                        ), Optional.empty()
                ));
    }

    private static void generateDamageAdvancements(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/9_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                WOODEN_SWORD, false
                        ))
                        .title("Overkill")
                        .description("Deal 9 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(timoRoot)
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(18.0))
                )));
        generator.advancement("timo", "tab_timo/18_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                STONE_SWORD, false
                        ))
                        .title("Over-Overkill")
                        .description("Deal 18 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/9_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(36.0))
                )));
        generator.advancement("timo", "tab_timo/36_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                IRON_SWORD, false
                        ))
                        .title("Over-Over-Overkill")
                        .description("Deal 36 hearts of damage in a single hit")
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/18_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(72.0))
                )));
        generator.advancement("timo", "tab_timo/72_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GOLDEN_SWORD, false
                        ))
                        .title("Over-Over-Over-Overkill")
                        .description("Deal 72 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/36_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(144.0))
                )));
        generator.advancement("timo", "tab_timo/144_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND_SWORD, false
                        ))
                        .title("Over-Over-Over-Over-Overkill")
                        .description("Deal 144 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/72_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(288.0))
                )));
        generator.advancement("timo", "tab_timo/288_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHERITE_SWORD, false
                        ))
                        .title("Over-Over-Over-Over-Over-Overkill")
                        .description("Deal 288 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/144_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(576.0))
                )));
        generator.advancement("timo", "tab_timo/576_hearts", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHERITE_SWORD, true
                        ))
                        .title("Over-Over-Over-Over-Over-Over-Overkill")
                        .description("Deal 576 hearts of damage in a single hit")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/288_hearts")
                .criterion("damage", new AdvancementGenerator.PlayerHurtEntity(Optional.empty(), Optional.of(
                        new DamagePredicate()
                                .dealt(new ConstantNumber<>(1152.0))
                )));
    }

    private static void generateFallAdvancements(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/fall_1000_blocks", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                LEATHER_BOOTS, false
                        ))
                        .title("HOW?")
                        .description("Fall 1000 Blocks and don't die")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(timoRoot)
                .criterion("fall", new AdvancementGenerator.FallFromHeight(Optional.empty(), Optional.of(
                        new DistancePredicate(OptionalFloat.empty(), OptionalFloat.of(1000f), OptionalFloat.empty(),
                                OptionalFloat.empty(), OptionalFloat.empty())
                )));
        generator.advancement("timo", "tab_timo/fall_2000_blocks", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                IRON_BOOTS, false
                        ))
                        .title("WHY DOES THIS EXIST?")
                        .description("Fall 2000 Blocks and don't die")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/fall_1000_blocks")
                .criterion("fall", new AdvancementGenerator.FallFromHeight(Optional.empty(), Optional.of(
                        new DistancePredicate(OptionalFloat.empty(), OptionalFloat.of(2000f), OptionalFloat.empty(),
                                OptionalFloat.empty(), OptionalFloat.empty())
                )));
        generator.advancement("timo", "tab_timo/fall_3000_blocks", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GOLDEN_BOOTS, false
                        ))
                        .title("WHY DOES THIS ALSO EXIST?")
                        .description("Fall 3000 Blocks and don't die")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/fall_2000_blocks")
                .criterion("fall", new AdvancementGenerator.FallFromHeight(Optional.empty(), Optional.of(
                        new DistancePredicate(OptionalFloat.empty(), OptionalFloat.of(3000f), OptionalFloat.empty(),
                                OptionalFloat.empty(), OptionalFloat.empty())
                )));
        generator.advancement("timo", "tab_timo/fall_4000_blocks", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND_BOOTS, false
                        ))
                        .title("WHY DOES THIS EXIST TOO?")
                        .description("Fall 4000 Blocks and don't die")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/fall_3000_blocks")
                .criterion("fall", new AdvancementGenerator.FallFromHeight(Optional.empty(), Optional.of(
                        new DistancePredicate(OptionalFloat.empty(), OptionalFloat.of(4000f), OptionalFloat.empty(),
                                OptionalFloat.empty(), OptionalFloat.empty())
                )));
        generator.advancement("timo", "tab_timo/fall_5000_blocks", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHERITE_BOOTS, false
                        ))
                        .title("THIS SHOULDN'T EXIST, SHOULD IT?")
                        .description("Fall 5000 Blocks and don't die")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE)
                        .hidden(true))
                .parent(_ -> "timo:tab_timo/fall_4000_blocks")
                .criterion("fall", new AdvancementGenerator.FallFromHeight(Optional.empty(), Optional.of(
                        new DistancePredicate(OptionalFloat.empty(), OptionalFloat.of(5000f), OptionalFloat.empty(),
                                OptionalFloat.empty(), OptionalFloat.empty())
                )));
    }

    private static void generateRecipeAdvancements(Generator generator, VersionId recipesRoot) {
        generator.advancement("timo", "tab_recipes/concrete", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CONCRETE.lightBlue(), false
                        ))
                        .title("Concrete")
                        .description("Convert every color of Concrete Powder by putting it into any crafting slot"))
                .parent(recipesRoot)
                .criterion("black", new AdvancementGenerator.RecipeCrafted(_ -> "timo:black_concrete_powder", Optional.empty()))
                .criterion("blue", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blue_concrete_powder", Optional.empty()))
                .criterion("brown", new AdvancementGenerator.RecipeCrafted(_ -> "timo:brown_concrete_powder", Optional.empty()))
                .criterion("cyan", new AdvancementGenerator.RecipeCrafted(_ -> "timo:cyan_concrete_powder", Optional.empty()))
                .criterion("green", new AdvancementGenerator.RecipeCrafted(_ -> "timo:green_concrete_powder", Optional.empty()))
                .criterion("gray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:gray_concrete_powder", Optional.empty()))
                .criterion("light_blue", new AdvancementGenerator.RecipeCrafted(_ -> "timo:light_blue_concrete_powder", Optional.empty()))
                .criterion("light_gray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:light_gray_concrete_powder", Optional.empty()))
                .criterion("lime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:lime_concrete_powder", Optional.empty()))
                .criterion("magenta", new AdvancementGenerator.RecipeCrafted(_ -> "timo:magenta_concrete_powder", Optional.empty()))
                .criterion("orange", new AdvancementGenerator.RecipeCrafted(_ -> "timo:orange_concrete_powder", Optional.empty()))
                .criterion("pink", new AdvancementGenerator.RecipeCrafted(_ -> "timo:pink_concrete_powder", Optional.empty()))
                .criterion("purple", new AdvancementGenerator.RecipeCrafted(_ -> "timo:purple_concrete_powder", Optional.empty()))
                .criterion("red", new AdvancementGenerator.RecipeCrafted(_ -> "timo:red_concrete_powder", Optional.empty()))
                .criterion("white", new AdvancementGenerator.RecipeCrafted(_ -> "timo:white_concrete_powder", Optional.empty()))
                .criterion("yellow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:yellow_concrete_powder", Optional.empty()));
        generator.advancement("timo", "tab_recipes/heads", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SKELETON_SKULL, false
                        ))
                        .title("Heads")
                        .description("Use a smithing table to convert any Head/Skull to every Head/Skull"))
                .parent(recipesRoot)
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:creeper_head", Optional.empty()))
                .criterion("dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:dragon_head", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:piglin_head", Optional.empty()))
                .criterion("player", new AdvancementGenerator.RecipeCrafted(_ -> "timo:player_head", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:skeleton_skull", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:whiter_skeleton_skull", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:zombie_head", Optional.empty()));
        generator.advancement("timo", "tab_recipes/pottery_sherds", new Generator.Range(CAMEL, BREEZE_ROD.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ANGLER_POTTERY_SHERD, false
                        ))
                        .title("Pottery Sherds")
                        .description("Use a Brick in a Stonecutter to craft all Pottery Sherds"))
                .parent(recipesRoot)
                .criterion("archer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:archer_pottery_sherd", Optional.empty()))
                .criterion("angler", new AdvancementGenerator.RecipeCrafted(_ -> "timo:angler_pottery_sherd", Optional.empty()))
                .criterion("arms_up", new AdvancementGenerator.RecipeCrafted(_ -> "timo:arms_up_pottery_sherd", Optional.empty()))
                .criterion("blade", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blade_pottery_sherd", Optional.empty()))
                .criterion("brewer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:brewer_pottery_sherd", Optional.empty()))
                .criterion("burn", new AdvancementGenerator.RecipeCrafted(_ -> "timo:burn_pottery_sherd", Optional.empty()))
                .criterion("danger", new AdvancementGenerator.RecipeCrafted(_ -> "timo:danger_pottery_sherd", Optional.empty()))
                .criterion("explorer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:explorer_pottery_sherd", Optional.empty()))
                .criterion("friend", new AdvancementGenerator.RecipeCrafted(_ -> "timo:friend_pottery_sherd", Optional.empty()))
                .criterion("heart", new AdvancementGenerator.RecipeCrafted(_ -> "timo:heart_pottery_sherd", Optional.empty()))
                .criterion("heartbreak", new AdvancementGenerator.RecipeCrafted(_ -> "timo:heartbreak_pottery_sherd", Optional.empty()))
                .criterion("howl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:howl_pottery_sherd", Optional.empty()))
                .criterion("miner", new AdvancementGenerator.RecipeCrafted(_ -> "timo:miner_pottery_sherd", Optional.empty()))
                .criterion("mourner", new AdvancementGenerator.RecipeCrafted(_ -> "timo:mourner_pottery_sherd", Optional.empty()))
                .criterion("plenty", new AdvancementGenerator.RecipeCrafted(_ -> "timo:plenty_pottery_sherd", Optional.empty()))
                .criterion("prize", new AdvancementGenerator.RecipeCrafted(_ -> "timo:prize_pottery_sherd", Optional.empty()))
                .criterion("sheaf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:sheaf_pottery_sherd", Optional.empty()))
                .criterion("shelter", new AdvancementGenerator.RecipeCrafted(_ -> "timo:shelter_pottery_sherd", Optional.empty()))
                .criterion("skull", new AdvancementGenerator.RecipeCrafted(_ -> "timo:skull_pottery_sherd", Optional.empty()))
                .criterion("snort", new AdvancementGenerator.RecipeCrafted(_ -> "timo:snort_pottery_sherd", Optional.empty()));
        generator.advancement("timo", "tab_recipes/pottery_sherds", Generator.Range.from(BREEZE_ROD))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ANGLER_POTTERY_SHERD, false
                        ))
                        .title("Pottery Sherds")
                        .description("Use a Brick in a Stonecutter to craft all Pottery Sherds"))
                .parent(recipesRoot)
                .criterion("archer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:archer_pottery_sherd", Optional.empty()))
                .criterion("angler", new AdvancementGenerator.RecipeCrafted(_ -> "timo:angler_pottery_sherd", Optional.empty()))
                .criterion("arms_up", new AdvancementGenerator.RecipeCrafted(_ -> "timo:arms_up_pottery_sherd", Optional.empty()))
                .criterion("blade", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blade_pottery_sherd", Optional.empty()))
                .criterion("brewer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:brewer_pottery_sherd", Optional.empty()))
                .criterion("burn", new AdvancementGenerator.RecipeCrafted(_ -> "timo:burn_pottery_sherd", Optional.empty()))
                .criterion("danger", new AdvancementGenerator.RecipeCrafted(_ -> "timo:danger_pottery_sherd", Optional.empty()))
                .criterion("explorer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:explorer_pottery_sherd", Optional.empty()))
                .criterion("flow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:flow_pottery_sherd", Optional.empty()))
                .criterion("friend", new AdvancementGenerator.RecipeCrafted(_ -> "timo:friend_pottery_sherd", Optional.empty()))
                .criterion("guster", new AdvancementGenerator.RecipeCrafted(_ -> "timo:guster_pottery_sherd", Optional.empty()))
                .criterion("heart", new AdvancementGenerator.RecipeCrafted(_ -> "timo:heart_pottery_sherd", Optional.empty()))
                .criterion("heartbreak", new AdvancementGenerator.RecipeCrafted(_ -> "timo:heartbreak_pottery_sherd", Optional.empty()))
                .criterion("howl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:howl_pottery_sherd", Optional.empty()))
                .criterion("miner", new AdvancementGenerator.RecipeCrafted(_ -> "timo:miner_pottery_sherd", Optional.empty()))
                .criterion("mourner", new AdvancementGenerator.RecipeCrafted(_ -> "timo:mourner_pottery_sherd", Optional.empty()))
                .criterion("plenty", new AdvancementGenerator.RecipeCrafted(_ -> "timo:plenty_pottery_sherd", Optional.empty()))
                .criterion("prize", new AdvancementGenerator.RecipeCrafted(_ -> "timo:prize_pottery_sherd", Optional.empty()))
                .criterion("scrape", new AdvancementGenerator.RecipeCrafted(_ -> "timo:scrape_pottery_sherd", Optional.empty()))
                .criterion("sheaf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:sheaf_pottery_sherd", Optional.empty()))
                .criterion("shelter", new AdvancementGenerator.RecipeCrafted(_ -> "timo:shelter_pottery_sherd", Optional.empty()))
                .criterion("skull", new AdvancementGenerator.RecipeCrafted(_ -> "timo:skull_pottery_sherd", Optional.empty()))
                .criterion("snort", new AdvancementGenerator.RecipeCrafted(_ -> "timo:snort_pottery_sherd", Optional.empty()));
        generator.advancement("timo", "tab_recipes/raw_blocks", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                RAW_IRON_BLOCK, false
                        ))
                        .title("Raw Material Blocks")
                        .description("Smelt and blast all raw material blocks"))
                .parent(recipesRoot)
                .criterion("copper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:smelting_raw_copper", Optional.empty()))
                .criterion("copper_blasting", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blasting_raw_copper", Optional.empty()))
                .criterion("iron", new AdvancementGenerator.RecipeCrafted(_ -> "timo:smelting_raw_iron", Optional.empty()))
                .criterion("iron_blasting", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blasting_raw_iron", Optional.empty()))
                .criterion("gold", new AdvancementGenerator.RecipeCrafted(_ -> "timo:smelting_raw_gold", Optional.empty()))
                .criterion("gold_blasting", new AdvancementGenerator.RecipeCrafted(_ -> "timo:blasting_raw_gold", Optional.empty()));
        generator.advancement("timo", "tab_recipes/shapeless", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BREAD, false
                        ))
                        .title("Shapeless")
                        .description("Use all shapeless recipes (Bread, Chains, Paper and Shulker Boxes)"))
                .parent(recipesRoot)
                .criterion("bread", new AdvancementGenerator.RecipeCrafted(_ -> "timo:bread", Optional.empty()))
                .criterion("chain", new AdvancementGenerator.RecipeCrafted(_ -> "timo:chain", Optional.empty()))
                .criterion("paper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:paper", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:shulker", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(CAMEL, ARMADILLO.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(ARMADILLO, BOGGED.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(BOGGED, BREEZE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(BREEZE, PALE_OAK.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(PALE_OAK, HAPPY_GHAST.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(HAPPY_GHAST, SPEAR.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("happy_ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/happy_ghast", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(SPEAR, PARCHED.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/nautilus", Optional.empty()))
                .criterion("zombie_nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_nautilus", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(PARCHED, SHELF.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/nautilus", Optional.empty()))
                .criterion("zombie_nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_nautilus", Optional.empty()))
                .criterion("parched", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parched", Optional.empty()))
                .criterion("camel_husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel_husk", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(SHELF, SULFUR.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/nautilus", Optional.empty()))
                .criterion("zombie_nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_nautilus", Optional.empty()))
                .criterion("parched", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parched", Optional.empty()))
                .criterion("camel_husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel_husk", Optional.empty()))
                .criterion("copper_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/copper_golem", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", new Generator.Range(SULFUR, FROSTBITE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/nautilus", Optional.empty()))
                .criterion("zombie_nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_nautilus", Optional.empty()))
                .criterion("parched", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parched", Optional.empty()))
                .criterion("camel_husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel_husk", Optional.empty()))
                .criterion("copper_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/copper_golem", Optional.empty()))
                .criterion("sulfur_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sulfur_cube", Optional.empty()));
        generator.advancement("timo", "tab_recipes/spawn_eggs", Generator.Range.from(FROSTBITE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Spawn Eggs")
                        .description("Craft all Spawn Eggs")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(recipesRoot)
                .criterion("allay", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/allay", Optional.empty()))
                .criterion("axolotl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/axolotl", Optional.empty()))
                .criterion("bat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bat", Optional.empty()))
                .criterion("bee", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bee", Optional.empty()))
                .criterion("blaze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/blaze", Optional.empty()))
                .criterion("camel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel", Optional.empty()))
                .criterion("cat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cat", Optional.empty()))
                .criterion("cave_spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cave_spider", Optional.empty()))
                .criterion("chicken", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/chicken", Optional.empty()))
                .criterion("cod", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cod", Optional.empty()))
                .criterion("cow", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/cow", Optional.empty()))
                .criterion("creeper", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creeper", Optional.empty()))
                .criterion("dolphin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/dolphin", Optional.empty()))
                .criterion("donkey", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/donkey", Optional.empty()))
                .criterion("drowned", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/drowned", Optional.empty()))
                .criterion("elder_guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/elder_guardian", Optional.empty()))
                .criterion("ender_dragon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ender_dragon", Optional.empty()))
                .criterion("enderman", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/enderman", Optional.empty()))
                .criterion("endermite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/endermite", Optional.empty()))
                .criterion("evoker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/evoker", Optional.empty()))
                .criterion("fox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/fox", Optional.empty()))
                .criterion("frog", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frog", Optional.empty()))
                .criterion("ghast", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ghast", Optional.empty()))
                .criterion("glow_squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/glow_squid", Optional.empty()))
                .criterion("goat", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/goat", Optional.empty()))
                .criterion("guardian", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/guardian", Optional.empty()))
                .criterion("hoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/hoglin", Optional.empty()))
                .criterion("horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/horse", Optional.empty()))
                .criterion("husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/husk", Optional.empty()))
                .criterion("iron_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/iron_golem", Optional.empty()))
                .criterion("llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/llama", Optional.empty()))
                .criterion("magma_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/magma_cube", Optional.empty()))
                .criterion("mooshroom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mooshroom", Optional.empty()))
                .criterion("mule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/mule", Optional.empty()))
                .criterion("ocelot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ocelot", Optional.empty()))
                .criterion("panda", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/panda", Optional.empty()))
                .criterion("parrot", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parrot", Optional.empty()))
                .criterion("phantom", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/phantom", Optional.empty()))
                .criterion("pig", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pig", Optional.empty()))
                .criterion("piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin", Optional.empty()))
                .criterion("piglin_brute", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/piglin_brute", Optional.empty()))
                .criterion("pillager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pillager", Optional.empty()))
                .criterion("polar_bear", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/polar_bear", Optional.empty()))
                .criterion("pufferfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/pufferfish", Optional.empty()))
                .criterion("rabbit", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/rabbit", Optional.empty()))
                .criterion("ravager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/ravager", Optional.empty()))
                .criterion("salmon", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/salmon", Optional.empty()))
                .criterion("sheep", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sheep", Optional.empty()))
                .criterion("shulker", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/shulker", Optional.empty()))
                .criterion("silverfish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/silverfish", Optional.empty()))
                .criterion("skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton", Optional.empty()))
                .criterion("skeleton_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/skeleton_horse", Optional.empty()))
                .criterion("slime", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/slime", Optional.empty()))
                .criterion("sniffer", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sniffer", Optional.empty()))
                .criterion("snow_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/snow_golem", Optional.empty()))
                .criterion("spider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/spider", Optional.empty()))
                .criterion("squid", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/squid", Optional.empty()))
                .criterion("stray", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/stray", Optional.empty()))
                .criterion("strider", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/strider", Optional.empty()))
                .criterion("tadpole", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tadpole", Optional.empty()))
                .criterion("trader_llama", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/trader_llama", Optional.empty()))
                .criterion("tropical_fish", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/tropcial_fish", Optional.empty()))
                .criterion("turtle", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/turtle", Optional.empty()))
                .criterion("vex", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vex", Optional.empty()))
                .criterion("villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/villager", Optional.empty()))
                .criterion("vindicator", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/vindicator", Optional.empty()))
                .criterion("wandering_trader", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wandering_trader", Optional.empty()))
                .criterion("warden", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/warden", Optional.empty()))
                .criterion("witch", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/witch", Optional.empty()))
                .criterion("wither", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither", Optional.empty()))
                .criterion("wither_skeleton", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wither_skeleton", Optional.empty()))
                .criterion("wolf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/wolf", Optional.empty()))
                .criterion("zoglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zoglin", Optional.empty()))
                .criterion("zombie", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie", Optional.empty()))
                .criterion("zombie_horse", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_horse", Optional.empty()))
                .criterion("zombie_villager", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_villager", Optional.empty()))
                .criterion("zombified_piglin", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombified_piglin", Optional.empty()))
                .criterion("armadillo", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/armadillo", Optional.empty()))
                .criterion("bogged", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/bogged", Optional.empty()))
                .criterion("breeze", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/breeze", Optional.empty()))
                .criterion("creaking", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/creaking", Optional.empty()))
                .criterion("nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/nautilus", Optional.empty()))
                .criterion("zombie_nautilus", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/zombie_nautilus", Optional.empty()))
                .criterion("parched", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/parched", Optional.empty()))
                .criterion("camel_husk", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/camel_husk", Optional.empty()))
                .criterion("copper_golem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/copper_golem", Optional.empty()))
                .criterion("sulfur_cube", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/sulfur_cube", Optional.empty()))
                .criterion("frostbite", new AdvancementGenerator.RecipeCrafted(_ -> "timo:spawn_eggs/frostbite", Optional.empty()));
        generator.advancement("timo", "tab_recipes/woodcutter", new Generator.Range(CAMEL, PALE_OAK.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_PLANKS, false
                        ))
                        .title("Woodcutte")
                        .description("Use all Woodcutter recipes"))
                .parent(recipesRoot)
                .criterion("barrel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/barrel", Optional.empty()))
                .criterion("bees", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bees", Optional.empty()))
                .criterion("bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bookshelf", Optional.empty()))
                .criterion("bowl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bowl", Optional.empty()))
                .criterion("campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/campfire", Optional.empty()))
                .criterion("chest", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chest", Optional.empty()))
                .criterion("chiseled_bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chiseled_bookshelf", Optional.empty()))
                .criterion("crafting_table", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crafting_table", Optional.empty()))
                .criterion("jukebox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jukebox", Optional.empty()))
                .criterion("note_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/note_block", Optional.empty()))
                .criterion("soul_campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/soul_campfire", Optional.empty()))
                .criterion("stick", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/stick", Optional.empty()))
                .criterion("acacia_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_hanging_sign", Optional.empty()))
                .criterion("acacia_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sign", Optional.empty()))
                .criterion("acacia_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sapling", Optional.empty()))
                .criterion("acacia_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_door", Optional.empty()))
                .criterion("acacia_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence", Optional.empty()))
                .criterion("acacia_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence_gate", Optional.empty()))
                .criterion("acacia_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_log", Optional.empty()))
                .criterion("acacia_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_planks", Optional.empty()))
                .criterion("acacia_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_slab", Optional.empty()))
                .criterion("acacia_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_stairs", Optional.empty()))
                .criterion("acacia_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_trapdoor", Optional.empty()))
                .criterion("bamboo_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_hanging_sign", Optional.empty()))
                .criterion("bamboo_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_sign", Optional.empty()))
                .criterion("bamboo_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_door", Optional.empty()))
                .criterion("bamboo_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence", Optional.empty()))
                .criterion("bamboo_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence_gate", Optional.empty()))
                .criterion("bamboo_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_block", Optional.empty()))
                .criterion("bamboo_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_planks", Optional.empty()))
                .criterion("bamboo_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_slab", Optional.empty()))
                .criterion("bamboo_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_stairs", Optional.empty()))
                .criterion("bamboo_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_trapdoor", Optional.empty()))
                .criterion("birch_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_hanging_sign", Optional.empty()))
                .criterion("birch_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sign", Optional.empty()))
                .criterion("birch_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sapling", Optional.empty()))
                .criterion("birch_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_door", Optional.empty()))
                .criterion("birch_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence", Optional.empty()))
                .criterion("birch_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence_gate", Optional.empty()))
                .criterion("birch_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_log", Optional.empty()))
                .criterion("birch_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_planks", Optional.empty()))
                .criterion("birch_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_slab", Optional.empty()))
                .criterion("birch_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_stairs", Optional.empty()))
                .criterion("birch_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_trapdoor", Optional.empty()))
                .criterion("cherry_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_hanging_sign", Optional.empty()))
                .criterion("cherry_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sign", Optional.empty()))
                .criterion("cherry_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sapling", Optional.empty()))
                .criterion("cherry_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_door", Optional.empty()))
                .criterion("cherry_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence", Optional.empty()))
                .criterion("cherry_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence_gate", Optional.empty()))
                .criterion("cherry_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_log", Optional.empty()))
                .criterion("cherry_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_planks", Optional.empty()))
                .criterion("cherry_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_slab", Optional.empty()))
                .criterion("cherry_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_stairs", Optional.empty()))
                .criterion("cherry_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_trapdoor", Optional.empty()))
                .criterion("crimson_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_hanging_sign", Optional.empty()))
                .criterion("crimson_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_sign", Optional.empty()))
                .criterion("crimson_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_door", Optional.empty()))
                .criterion("crimson_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence", Optional.empty()))
                .criterion("crimson_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence_gate", Optional.empty()))
                .criterion("crimson_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stem", Optional.empty()))
                .criterion("crimson_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_planks", Optional.empty()))
                .criterion("crimson_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_slab", Optional.empty()))
                .criterion("crimson_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stairs", Optional.empty()))
                .criterion("crimson_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_trapdoor", Optional.empty()))
                .criterion("dark_oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_hanging_sign", Optional.empty()))
                .criterion("dark_oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sign", Optional.empty()))
                .criterion("dark_oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sapling", Optional.empty()))
                .criterion("dark_oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_door", Optional.empty()))
                .criterion("dark_oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence", Optional.empty()))
                .criterion("dark_oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence_gate", Optional.empty()))
                .criterion("dark_oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_log", Optional.empty()))
                .criterion("dark_oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_planks", Optional.empty()))
                .criterion("dark_oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_slab", Optional.empty()))
                .criterion("dark_oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_stairs", Optional.empty()))
                .criterion("dark_oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_trapdoor", Optional.empty()))
                .criterion("jungle_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_hanging_sign", Optional.empty()))
                .criterion("jungle_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sign", Optional.empty()))
                .criterion("jungle_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sapling", Optional.empty()))
                .criterion("jungle_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_door", Optional.empty()))
                .criterion("jungle_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence", Optional.empty()))
                .criterion("jungle_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence_gate", Optional.empty()))
                .criterion("jungle_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_log", Optional.empty()))
                .criterion("jungle_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_planks", Optional.empty()))
                .criterion("jungle_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_slab", Optional.empty()))
                .criterion("jungle_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_stairs", Optional.empty()))
                .criterion("jungle_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_trapdoor", Optional.empty()))
                .criterion("mangrove_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_hanging_sign", Optional.empty()))
                .criterion("mangrove_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_sign", Optional.empty()))
                .criterion("mangrove_propagule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_propagule", Optional.empty()))
                .criterion("mangrove_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_door", Optional.empty()))
                .criterion("mangrove_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence", Optional.empty()))
                .criterion("mangrove_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence_gate", Optional.empty()))
                .criterion("mangrove_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_log", Optional.empty()))
                .criterion("mangrove_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_planks", Optional.empty()))
                .criterion("mangrove_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_slab", Optional.empty()))
                .criterion("mangrove_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_stairs", Optional.empty()))
                .criterion("mangrove_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_trapdoor", Optional.empty()))
                .criterion("oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_hanging_sign", Optional.empty()))
                .criterion("oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sign", Optional.empty()))
                .criterion("oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sapling", Optional.empty()))
                .criterion("oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_door", Optional.empty()))
                .criterion("oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence", Optional.empty()))
                .criterion("oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence_gate", Optional.empty()))
                .criterion("oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_log", Optional.empty()))
                .criterion("oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_planks", Optional.empty()))
                .criterion("oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_slab", Optional.empty()))
                .criterion("oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_stairs", Optional.empty()))
                .criterion("oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_trapdoor", Optional.empty()))
                .criterion("spruce_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_hanging_sign", Optional.empty()))
                .criterion("spruce_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sign", Optional.empty()))
                .criterion("spruce_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sapling", Optional.empty()))
                .criterion("spruce_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_door", Optional.empty()))
                .criterion("spruce_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence", Optional.empty()))
                .criterion("spruce_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence_gate", Optional.empty()))
                .criterion("spruce_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_log", Optional.empty()))
                .criterion("spruce_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_planks", Optional.empty()))
                .criterion("spruce_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_slab", Optional.empty()))
                .criterion("spruce_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_stairs", Optional.empty()))
                .criterion("spruce_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_trapdoor", Optional.empty()))
                .criterion("warped_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_hanging_sign", Optional.empty()))
                .criterion("warped_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_sign", Optional.empty()))
                .criterion("warped_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_door", Optional.empty()))
                .criterion("warped_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence", Optional.empty()))
                .criterion("warped_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence_gate", Optional.empty()))
                .criterion("warped_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stem", Optional.empty()))
                .criterion("warped_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_planks", Optional.empty()))
                .criterion("warped_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_slab", Optional.empty()))
                .criterion("warped_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stairs", Optional.empty()))
                .criterion("warped_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_trapdoor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/woodcutter", new Generator.Range(PALE_OAK, POPLAR.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_PLANKS, false
                        ))
                        .title("Woodcutte")
                        .description("Use all Woodcutter recipes"))
                .parent(recipesRoot)
                .criterion("barrel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/barrel", Optional.empty()))
                .criterion("bees", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bees", Optional.empty()))
                .criterion("bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bookshelf", Optional.empty()))
                .criterion("bowl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bowl", Optional.empty()))
                .criterion("campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/campfire", Optional.empty()))
                .criterion("chest", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chest", Optional.empty()))
                .criterion("chiseled_bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chiseled_bookshelf", Optional.empty()))
                .criterion("crafting_table", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crafting_table", Optional.empty()))
                .criterion("jukebox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jukebox", Optional.empty()))
                .criterion("note_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/note_block", Optional.empty()))
                .criterion("soul_campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/soul_campfire", Optional.empty()))
                .criterion("stick", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/stick", Optional.empty()))
                .criterion("acacia_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_hanging_sign", Optional.empty()))
                .criterion("acacia_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sign", Optional.empty()))
                .criterion("acacia_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sapling", Optional.empty()))
                .criterion("acacia_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_door", Optional.empty()))
                .criterion("acacia_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence", Optional.empty()))
                .criterion("acacia_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence_gate", Optional.empty()))
                .criterion("acacia_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_log", Optional.empty()))
                .criterion("acacia_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_planks", Optional.empty()))
                .criterion("acacia_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_slab", Optional.empty()))
                .criterion("acacia_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_stairs", Optional.empty()))
                .criterion("acacia_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_trapdoor", Optional.empty()))
                .criterion("bamboo_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_hanging_sign", Optional.empty()))
                .criterion("bamboo_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_sign", Optional.empty()))
                .criterion("bamboo_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_door", Optional.empty()))
                .criterion("bamboo_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence", Optional.empty()))
                .criterion("bamboo_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence_gate", Optional.empty()))
                .criterion("bamboo_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_block", Optional.empty()))
                .criterion("bamboo_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_planks", Optional.empty()))
                .criterion("bamboo_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_slab", Optional.empty()))
                .criterion("bamboo_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_stairs", Optional.empty()))
                .criterion("bamboo_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_trapdoor", Optional.empty()))
                .criterion("birch_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_hanging_sign", Optional.empty()))
                .criterion("birch_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sign", Optional.empty()))
                .criterion("birch_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sapling", Optional.empty()))
                .criterion("birch_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_door", Optional.empty()))
                .criterion("birch_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence", Optional.empty()))
                .criterion("birch_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence_gate", Optional.empty()))
                .criterion("birch_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_log", Optional.empty()))
                .criterion("birch_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_planks", Optional.empty()))
                .criterion("birch_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_slab", Optional.empty()))
                .criterion("birch_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_stairs", Optional.empty()))
                .criterion("birch_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_trapdoor", Optional.empty()))
                .criterion("cherry_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_hanging_sign", Optional.empty()))
                .criterion("cherry_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sign", Optional.empty()))
                .criterion("cherry_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sapling", Optional.empty()))
                .criterion("cherry_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_door", Optional.empty()))
                .criterion("cherry_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence", Optional.empty()))
                .criterion("cherry_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence_gate", Optional.empty()))
                .criterion("cherry_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_log", Optional.empty()))
                .criterion("cherry_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_planks", Optional.empty()))
                .criterion("cherry_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_slab", Optional.empty()))
                .criterion("cherry_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_stairs", Optional.empty()))
                .criterion("cherry_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_trapdoor", Optional.empty()))
                .criterion("crimson_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_hanging_sign", Optional.empty()))
                .criterion("crimson_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_sign", Optional.empty()))
                .criterion("crimson_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_door", Optional.empty()))
                .criterion("crimson_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence", Optional.empty()))
                .criterion("crimson_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence_gate", Optional.empty()))
                .criterion("crimson_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stem", Optional.empty()))
                .criterion("crimson_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_planks", Optional.empty()))
                .criterion("crimson_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_slab", Optional.empty()))
                .criterion("crimson_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stairs", Optional.empty()))
                .criterion("crimson_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_trapdoor", Optional.empty()))
                .criterion("dark_oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_hanging_sign", Optional.empty()))
                .criterion("dark_oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sign", Optional.empty()))
                .criterion("dark_oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sapling", Optional.empty()))
                .criterion("dark_oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_door", Optional.empty()))
                .criterion("dark_oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence", Optional.empty()))
                .criterion("dark_oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence_gate", Optional.empty()))
                .criterion("dark_oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_log", Optional.empty()))
                .criterion("dark_oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_planks", Optional.empty()))
                .criterion("dark_oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_slab", Optional.empty()))
                .criterion("dark_oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_stairs", Optional.empty()))
                .criterion("dark_oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_trapdoor", Optional.empty()))
                .criterion("jungle_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_hanging_sign", Optional.empty()))
                .criterion("jungle_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sign", Optional.empty()))
                .criterion("jungle_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sapling", Optional.empty()))
                .criterion("jungle_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_door", Optional.empty()))
                .criterion("jungle_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence", Optional.empty()))
                .criterion("jungle_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence_gate", Optional.empty()))
                .criterion("jungle_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_log", Optional.empty()))
                .criterion("jungle_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_planks", Optional.empty()))
                .criterion("jungle_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_slab", Optional.empty()))
                .criterion("jungle_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_stairs", Optional.empty()))
                .criterion("jungle_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_trapdoor", Optional.empty()))
                .criterion("mangrove_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_hanging_sign", Optional.empty()))
                .criterion("mangrove_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_sign", Optional.empty()))
                .criterion("mangrove_propagule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_propagule", Optional.empty()))
                .criterion("mangrove_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_door", Optional.empty()))
                .criterion("mangrove_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence", Optional.empty()))
                .criterion("mangrove_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence_gate", Optional.empty()))
                .criterion("mangrove_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_log", Optional.empty()))
                .criterion("mangrove_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_planks", Optional.empty()))
                .criterion("mangrove_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_slab", Optional.empty()))
                .criterion("mangrove_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_stairs", Optional.empty()))
                .criterion("mangrove_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_trapdoor", Optional.empty()))
                .criterion("oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_hanging_sign", Optional.empty()))
                .criterion("oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sign", Optional.empty()))
                .criterion("oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sapling", Optional.empty()))
                .criterion("oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_door", Optional.empty()))
                .criterion("oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence", Optional.empty()))
                .criterion("oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence_gate", Optional.empty()))
                .criterion("oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_log", Optional.empty()))
                .criterion("oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_planks", Optional.empty()))
                .criterion("oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_slab", Optional.empty()))
                .criterion("oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_stairs", Optional.empty()))
                .criterion("oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_trapdoor", Optional.empty()))
                .criterion("spruce_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_hanging_sign", Optional.empty()))
                .criterion("spruce_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sign", Optional.empty()))
                .criterion("spruce_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sapling", Optional.empty()))
                .criterion("spruce_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_door", Optional.empty()))
                .criterion("spruce_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence", Optional.empty()))
                .criterion("spruce_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence_gate", Optional.empty()))
                .criterion("spruce_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_log", Optional.empty()))
                .criterion("spruce_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_planks", Optional.empty()))
                .criterion("spruce_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_slab", Optional.empty()))
                .criterion("spruce_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_stairs", Optional.empty()))
                .criterion("spruce_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_trapdoor", Optional.empty()))
                .criterion("warped_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_hanging_sign", Optional.empty()))
                .criterion("warped_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_sign", Optional.empty()))
                .criterion("warped_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_door", Optional.empty()))
                .criterion("warped_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence", Optional.empty()))
                .criterion("warped_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence_gate", Optional.empty()))
                .criterion("warped_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stem", Optional.empty()))
                .criterion("warped_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_planks", Optional.empty()))
                .criterion("warped_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_slab", Optional.empty()))
                .criterion("warped_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stairs", Optional.empty()))
                .criterion("warped_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_trapdoor", Optional.empty()))
                .criterion("pale_oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_hanging_sign", Optional.empty()))
                .criterion("pale_oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_sign", Optional.empty()))
                .criterion("pale_oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_sapling", Optional.empty()))
                .criterion("pale_oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_door", Optional.empty()))
                .criterion("pale_oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_fence", Optional.empty()))
                .criterion("pale_oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_fence_gate", Optional.empty()))
                .criterion("pale_oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_log", Optional.empty()))
                .criterion("pale_oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_planks", Optional.empty()))
                .criterion("pale_oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_slab", Optional.empty()))
                .criterion("pale_oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_stairs", Optional.empty()))
                .criterion("pale_oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_trapdoor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/woodcutter", Generator.Range.from(POPLAR))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_PLANKS, false
                        ))
                        .title("Woodcutte")
                        .description("Use all Woodcutter recipes"))
                .parent(recipesRoot)
                .criterion("barrel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/barrel", Optional.empty()))
                .criterion("bees", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bees", Optional.empty()))
                .criterion("bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bookshelf", Optional.empty()))
                .criterion("bowl", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bowl", Optional.empty()))
                .criterion("campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/campfire", Optional.empty()))
                .criterion("chest", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chest", Optional.empty()))
                .criterion("chiseled_bookshelf", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/chiseled_bookshelf", Optional.empty()))
                .criterion("crafting_table", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crafting_table", Optional.empty()))
                .criterion("jukebox", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jukebox", Optional.empty()))
                .criterion("note_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/note_block", Optional.empty()))
                .criterion("soul_campfire", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/soul_campfire", Optional.empty()))
                .criterion("stick", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/stick", Optional.empty()))
                .criterion("acacia_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_hanging_sign", Optional.empty()))
                .criterion("acacia_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sign", Optional.empty()))
                .criterion("acacia_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_sapling", Optional.empty()))
                .criterion("acacia_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_door", Optional.empty()))
                .criterion("acacia_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence", Optional.empty()))
                .criterion("acacia_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_fence_gate", Optional.empty()))
                .criterion("acacia_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_log", Optional.empty()))
                .criterion("acacia_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_planks", Optional.empty()))
                .criterion("acacia_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_slab", Optional.empty()))
                .criterion("acacia_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_stairs", Optional.empty()))
                .criterion("acacia_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/acacia_trapdoor", Optional.empty()))
                .criterion("bamboo_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_hanging_sign", Optional.empty()))
                .criterion("bamboo_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_sign", Optional.empty()))
                .criterion("bamboo_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_door", Optional.empty()))
                .criterion("bamboo_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence", Optional.empty()))
                .criterion("bamboo_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_fence_gate", Optional.empty()))
                .criterion("bamboo_block", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_block", Optional.empty()))
                .criterion("bamboo_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_planks", Optional.empty()))
                .criterion("bamboo_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_slab", Optional.empty()))
                .criterion("bamboo_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_stairs", Optional.empty()))
                .criterion("bamboo_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/bamboo_trapdoor", Optional.empty()))
                .criterion("birch_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_hanging_sign", Optional.empty()))
                .criterion("birch_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sign", Optional.empty()))
                .criterion("birch_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_sapling", Optional.empty()))
                .criterion("birch_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_door", Optional.empty()))
                .criterion("birch_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence", Optional.empty()))
                .criterion("birch_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_fence_gate", Optional.empty()))
                .criterion("birch_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_log", Optional.empty()))
                .criterion("birch_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_planks", Optional.empty()))
                .criterion("birch_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_slab", Optional.empty()))
                .criterion("birch_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_stairs", Optional.empty()))
                .criterion("birch_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/birch_trapdoor", Optional.empty()))
                .criterion("cherry_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_hanging_sign", Optional.empty()))
                .criterion("cherry_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sign", Optional.empty()))
                .criterion("cherry_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_sapling", Optional.empty()))
                .criterion("cherry_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_door", Optional.empty()))
                .criterion("cherry_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence", Optional.empty()))
                .criterion("cherry_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_fence_gate", Optional.empty()))
                .criterion("cherry_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_log", Optional.empty()))
                .criterion("cherry_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_planks", Optional.empty()))
                .criterion("cherry_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_slab", Optional.empty()))
                .criterion("cherry_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_stairs", Optional.empty()))
                .criterion("cherry_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/cherry_trapdoor", Optional.empty()))
                .criterion("crimson_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_hanging_sign", Optional.empty()))
                .criterion("crimson_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_sign", Optional.empty()))
                .criterion("crimson_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_door", Optional.empty()))
                .criterion("crimson_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence", Optional.empty()))
                .criterion("crimson_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_fence_gate", Optional.empty()))
                .criterion("crimson_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stem", Optional.empty()))
                .criterion("crimson_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_planks", Optional.empty()))
                .criterion("crimson_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_slab", Optional.empty()))
                .criterion("crimson_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_stairs", Optional.empty()))
                .criterion("crimson_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/crimson_trapdoor", Optional.empty()))
                .criterion("dark_oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_hanging_sign", Optional.empty()))
                .criterion("dark_oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sign", Optional.empty()))
                .criterion("dark_oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_sapling", Optional.empty()))
                .criterion("dark_oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_door", Optional.empty()))
                .criterion("dark_oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence", Optional.empty()))
                .criterion("dark_oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_fence_gate", Optional.empty()))
                .criterion("dark_oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_log", Optional.empty()))
                .criterion("dark_oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_planks", Optional.empty()))
                .criterion("dark_oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_slab", Optional.empty()))
                .criterion("dark_oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_stairs", Optional.empty()))
                .criterion("dark_oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/dark_oak_trapdoor", Optional.empty()))
                .criterion("jungle_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_hanging_sign", Optional.empty()))
                .criterion("jungle_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sign", Optional.empty()))
                .criterion("jungle_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_sapling", Optional.empty()))
                .criterion("jungle_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_door", Optional.empty()))
                .criterion("jungle_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence", Optional.empty()))
                .criterion("jungle_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_fence_gate", Optional.empty()))
                .criterion("jungle_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_log", Optional.empty()))
                .criterion("jungle_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_planks", Optional.empty()))
                .criterion("jungle_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_slab", Optional.empty()))
                .criterion("jungle_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_stairs", Optional.empty()))
                .criterion("jungle_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/jungle_trapdoor", Optional.empty()))
                .criterion("mangrove_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_hanging_sign", Optional.empty()))
                .criterion("mangrove_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_sign", Optional.empty()))
                .criterion("mangrove_propagule", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_propagule", Optional.empty()))
                .criterion("mangrove_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_door", Optional.empty()))
                .criterion("mangrove_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence", Optional.empty()))
                .criterion("mangrove_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_fence_gate", Optional.empty()))
                .criterion("mangrove_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_log", Optional.empty()))
                .criterion("mangrove_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_planks", Optional.empty()))
                .criterion("mangrove_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_slab", Optional.empty()))
                .criterion("mangrove_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_stairs", Optional.empty()))
                .criterion("mangrove_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/mangrove_trapdoor", Optional.empty()))
                .criterion("oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_hanging_sign", Optional.empty()))
                .criterion("oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sign", Optional.empty()))
                .criterion("oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_sapling", Optional.empty()))
                .criterion("oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_door", Optional.empty()))
                .criterion("oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence", Optional.empty()))
                .criterion("oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_fence_gate", Optional.empty()))
                .criterion("oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_log", Optional.empty()))
                .criterion("oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_planks", Optional.empty()))
                .criterion("oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_slab", Optional.empty()))
                .criterion("oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_stairs", Optional.empty()))
                .criterion("oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/oak_trapdoor", Optional.empty()))
                .criterion("spruce_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_hanging_sign", Optional.empty()))
                .criterion("spruce_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sign", Optional.empty()))
                .criterion("spruce_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_sapling", Optional.empty()))
                .criterion("spruce_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_door", Optional.empty()))
                .criterion("spruce_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence", Optional.empty()))
                .criterion("spruce_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_fence_gate", Optional.empty()))
                .criterion("spruce_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_log", Optional.empty()))
                .criterion("spruce_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_planks", Optional.empty()))
                .criterion("spruce_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_slab", Optional.empty()))
                .criterion("spruce_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_stairs", Optional.empty()))
                .criterion("spruce_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/spruce_trapdoor", Optional.empty()))
                .criterion("warped_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_hanging_sign", Optional.empty()))
                .criterion("warped_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_sign", Optional.empty()))
                .criterion("warped_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_door", Optional.empty()))
                .criterion("warped_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence", Optional.empty()))
                .criterion("warped_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_fence_gate", Optional.empty()))
                .criterion("warped_stem", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stem", Optional.empty()))
                .criterion("warped_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_planks", Optional.empty()))
                .criterion("warped_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_slab", Optional.empty()))
                .criterion("warped_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_stairs", Optional.empty()))
                .criterion("warped_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/warped_trapdoor", Optional.empty()))
                .criterion("pale_oak_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_hanging_sign", Optional.empty()))
                .criterion("pale_oak_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_sign", Optional.empty()))
                .criterion("pale_oak_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_sapling", Optional.empty()))
                .criterion("pale_oak_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_door", Optional.empty()))
                .criterion("pale_oak_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_fence", Optional.empty()))
                .criterion("pale_oak_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_fence_gate", Optional.empty()))
                .criterion("pale_oak_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_log", Optional.empty()))
                .criterion("pale_oak_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_planks", Optional.empty()))
                .criterion("pale_oak_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_slab", Optional.empty()))
                .criterion("pale_oak_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_stairs", Optional.empty()))
                .criterion("pale_oak_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/pale_oak_trapdoor", Optional.empty()))
                .criterion("poplar_hanging_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_hanging_sign", Optional.empty()))
                .criterion("poplar_sign", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_sign", Optional.empty()))
                .criterion("poplar_sapling", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_sapling", Optional.empty()))
                .criterion("poplar_door", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_door", Optional.empty()))
                .criterion("poplar_fence", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_fence", Optional.empty()))
                .criterion("poplar_fence_gate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_fence_gate", Optional.empty()))
                .criterion("poplar_log", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_log", Optional.empty()))
                .criterion("poplar_planks", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_planks", Optional.empty()))
                .criterion("poplar_slab", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_slab", Optional.empty()))
                .criterion("poplar_stairs", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_stairs", Optional.empty()))
                .criterion("poplar_trapdoor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:woodcutter/poplar_trapdoor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/amethyst", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                AMETHYST_SHARD, false
                        ))
                        .title("Amethyst")
                        .description("Use an Amethyst Block to craft 4 Amethyst Shards"))
                .parent(recipesRoot)
                .criterion("amethyst", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/amethyst", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/blue_ice", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PACKED_ICE, false
                        ))
                        .title("Blue Ice")
                        .description("Use Blue Ice to craft 9 Packed Ice"))
                .parent(_ -> "timo:tab_recipes/unpack/packed_ice")
                .criterion("blue_ice", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/blue_ice", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/dripstone", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                POINTED_DRIPSTONE, false
                        ))
                        .title("Dripstone")
                        .description("Use a Dripstone Block to craft 4 Pointed Dripstone"))
                .parent(_ -> "timo:tab_recipes/unpack/amethyst")
                .criterion("dripstone", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/dripstone", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/nether_wart", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHER_WART, false
                        ))
                        .title("Nether Wart")
                        .description("Use a Nether Wart Block to craft 9 Nether Warts"))
                .parent(_ -> "timo:tab_recipes/unpack/dripstone")
                .criterion("nether_wart", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/nether_wart", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/packed_ice", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ICE, false
                        ))
                        .title("Ice")
                        .description("Use Packed Ice to craft 9 Ice"))
                .parent(_ -> "timo:tab_recipes/unpack/wool")
                .criterion("packed_ice", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/packed_ice", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/quartz", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                QUARTZ, false
                        ))
                        .title("Nether Quartz")
                        .description("Use a Quartz Block to craft 9 Nether Quartz"))
                .parent(_ -> "timo:tab_recipes/unpack/nether_wart")
                .criterion("quartz", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/quartz", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/wool", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                TRIPWIRE, false
                        ))
                        .title("String")
                        .description("Use Wool to craft 4 Strings"))
                .parent(_ -> "timo:tab_recipes/unpack/quartz")
                .criterion("wool", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/wool", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/diamond", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND, false
                        ))
                        .title("Diamond")
                        .description("Convert all Diamond tools and armor pieces (including Horse Armor) back into Diamonds"))
                .parent(_ -> "timo:tab_recipes/unpack/gold")
                .criterion("sword", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_sword", Optional.empty()))
                .criterion("axe", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_axe", Optional.empty()))
                .criterion("shovel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_shovel", Optional.empty()))
                .criterion("helmet", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_helmet", Optional.empty()))
                .criterion("chestplate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_chestplate", Optional.empty()))
                .criterion("leggings", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_leggings", Optional.empty()))
                .criterion("boots", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_boots", Optional.empty()))
                .criterion("horse_armor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/diamond_horse_armor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/gold", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GOLD_INGOT, false
                        ))
                        .title("Gold")
                        .description("Convert all Gold tools and armor pieces (including Horse Armor) back into Gold Ingots"))
                .parent(_ -> "timo:tab_recipes/unpack/iron")
                .criterion("sword", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_sword", Optional.empty()))
                .criterion("axe", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_axe", Optional.empty()))
                .criterion("shovel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_shovel", Optional.empty()))
                .criterion("helmet", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_helmet", Optional.empty()))
                .criterion("chestplate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_chestplate", Optional.empty()))
                .criterion("leggings", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_leggings", Optional.empty()))
                .criterion("boots", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_boots", Optional.empty()))
                .criterion("horse_armor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/golden_horse_armor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/iron", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                IRON_INGOT, false
                        ))
                        .title("Iron")
                        .description("Convert all Iron tools and armor pieces (including Horse Armor) back into Iron Ingots"))
                .parent(_ -> "timo:tab_recipes/unpack/leather")
                .criterion("sword", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_sword", Optional.empty()))
                .criterion("axe", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_axe", Optional.empty()))
                .criterion("shovel", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_shovel", Optional.empty()))
                .criterion("helmet", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_helmet", Optional.empty()))
                .criterion("chestplate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_chestplate", Optional.empty()))
                .criterion("leggings", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_leggings", Optional.empty()))
                .criterion("boots", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_boots", Optional.empty()))
                .criterion("horse_armor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/iron_horse_armor", Optional.empty()));
        generator.advancement("timo", "tab_recipes/unpack/leather", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                LEATHER, false
                        ))
                        .title("Leather")
                        .description("Convert all Leather armor pieces (including Horse Armor) back into Leather"))
                .parent(recipesRoot)
                .criterion("helmet", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/leather_helmet", Optional.empty()))
                .criterion("chestplate", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/leather_chestplate", Optional.empty()))
                .criterion("leggings", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/leather_leggings", Optional.empty()))
                .criterion("boots", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/leather_boots", Optional.empty()))
                .criterion("horse_armor", new AdvancementGenerator.RecipeCrafted(_ -> "timo:unpack/leather_horse_armor", Optional.empty()));
    }

    private static void generateLegacyAdvancements(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/legacy")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy")
                        .description("")
                        .showToast(false)
                        .announceToChat(false))
                .parent(timoRoot)
                .criterion("legacy", new AdvancementGenerator.Tick());
        generator.advancement("timo", "tab_timo/legacy/rd132211")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("rd132211")
                        .description("Place a block"))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("requirement", new AdvancementGenerator.PlacedBlocks(
                        Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/rd161348")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_SAPLING, false
                        ))
                        .title("rd161348")
                        .description("Obtain Cobblestone, Stone, Dirt, Oak Planks and an Oak Sapling"))
                .parent(_ -> "timo:tab_timo/legacy/rd132211")
                .criterion("cobble", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COBBLESTONE)
                                )
                        ), Optional.empty()
                ))
                .criterion("stone", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(STONE)
                                )
                        ), Optional.empty()
                ))
                .criterion("dirt", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIRT)
                                )
                        ), Optional.empty()
                ))
                .criterion("planks", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_PLANKS)
                                )
                        ), Optional.empty()
                ))
                .criterion("sapling", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_SAPLING)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/c0.0.12a")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                WATER_BUCKET, false
                        ))
                        .title("c 0.0.12a")
                        .description("Obtain a Torch"))
                .parent(_ -> "timo:tab_timo/legacy/rd161348")
                .criterion("water", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .addBlock(WATER)
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/c0.0.14a")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GOLD_ORE, false
                        ))
                        .title("c 0.0.14a")
                        .description("Obtain Iron Ore, Gold Ore, Coal Ore, Gravel, Oak Leaves, Sand and a Oak Log"))
                .parent(_ -> "timo:tab_timo/legacy/c0.0.12a")
                .criterion("iron_ore", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(IRON_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("gold_ore", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GOLD_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("coal_ore", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COAL_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("gravel", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GRAVEL)
                                )
                        ), Optional.empty()
                ))
                .criterion("sand", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SAND)
                                )
                        ), Optional.empty()
                ))
                .criterion("oak_leaves", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_LEAVES)
                                )
                        ), Optional.empty()
                ))
                .criterion("oak_log", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_LOG)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/c0.0.24st")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GRASS_BLOCK, false
                        ))
                        .title("c 0.0.24st")
                        .description("Kill a Creeper"))
                .parent(_ -> "timo:tab_timo/legacy/c0.0.14a")
                .criterion("creeper", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "creeper")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "creeper")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/c0.0.26st")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                TNT, false
                        ))
                        .title("c 0.0.26st")
                        .description("Obtain TNT"))
                .parent(_ -> "timo:tab_timo/legacy/c0.0.24st")
                .criterion("tnt", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TNT)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/c0.0.27st")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                POTION, false
                        ))
                        .title("c 0.0.27st")
                        .description("Kill a Spider"))
                .parent(_ -> "timo:tab_timo/legacy/c0.0.26st")
                .criterion("spider", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "spider")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "spider")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20091223-2")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                TORCH, false
                        ))
                        .title("In20091223-2")
                        .description("Obtain a Torch"))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("torch", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TORCH)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20091231-2")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                APPLE, false
                        ))
                        .title("In20091231-2")
                        .description("Obtain an Apple"))
                .parent(_ -> "timo:tab_timo/legacy/in20091223-2")
                .criterion("apple", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(APPLE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100122")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BOW, false
                        ))
                        .title("In20100122")
                        .description("Obtain bow and arrow"))
                .parent(_ -> "timo:tab_timo/legacy/in20091231-2")
                .criterion("bow", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BOW)
                                )
                        ), Optional.empty()
                ))
                .criterion("arrow", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(ARROW)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100124-1")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CHEST, false
                        ))
                        .title("In20100124-1")
                        .description("Obtain a Chest"))
                .parent(_ -> "timo:tab_timo/legacy/in20100122")
                .criterion("chest", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CHEST)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100129")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CRAFTING_TABLE, false
                        ))
                        .title("In20100129")
                        .description("Obtain a Crafting Table, an \"Emerald\" and an \"Emerald Block\""))
                .parent(_ -> "timo:tab_timo/legacy/in20100124-1")
                .criterion("crafting_table", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CRAFTING_TABLE)
                                )
                        ), Optional.empty()
                ))
                .criterion("diamond", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND)
                                )
                        ), Optional.empty()
                ))
                .criterion("diamond_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_BLOCK)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100130")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                MUSHROOM_STEW, false
                        ))
                        .title("In20100130")
                        .description("Obtain a Mushroom Stew, \"Sulfur\", Strings and a Feather"))
                .parent(_ -> "timo:tab_timo/legacy/in20100129")
                .criterion("mushroom_stew", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(MUSHROOM_STEW)
                                )
                        ), Optional.empty()
                ))
                .criterion("gunpowder", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GUNPOWDER)
                                )
                        ), Optional.empty()
                ))
                .criterion("string", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TRIPWIRE)
                                )
                        ), Optional.empty()
                ))
                .criterion("feather", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(FEATHER)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100201-1")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GLASS, false
                        ))
                        .title("In20100201-1")
                        .description("Obtain Glass and White Wool"))
                .parent(_ -> "timo:tab_timo/legacy/in20100130")
                .criterion("glass", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GLASS)
                                )
                        ), Optional.empty()
                ))
                .criterion("wool", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(WOOL.white())
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100206")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                IRON_HOE, false
                        ))
                        .title("In20100206")
                        .description("Obtain Wheat Seeds, Wheat, Bread and an Iron Hoe"))
                .parent(_ -> "timo:tab_timo/legacy/in20100201-1")
                .criterion("iron_hoe", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(IRON_HOE)
                                )
                        ), Optional.empty()
                ))
                .criterion("bread", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BREAD)
                                )
                        ), Optional.empty()
                ))
                .criterion("wheat", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(WHEAT)
                                )
                        ), Optional.empty()
                ))
                .criterion("wheat_seeds", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(WHEAT_CROP)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100212-1")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND_CHESTPLATE, false
                        ))
                        .title("In20100212-1")
                        .description("Obtain a Diamond Chestplate"))
                .parent(_ -> "timo:tab_timo/legacy/in20100206")
                .criterion("diamond_chestplate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_CHESTPLATE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100219")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                FURNACE, false
                        ))
                        .title("In20100219")
                        .description("Obtain a Furnace, Porkchop and Cooked Porkchop"))
                .parent(_ -> "timo:tab_timo/legacy/in20100212-1")
                .criterion("porkchop", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PORKCHOP)
                                )
                        ), Optional.empty()
                ))
                .criterion("cooked_porkchop", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COOKED_PORKCHOP)
                                )
                        ), Optional.empty()
                ))
                .criterion("furnace", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(FURNACE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/in20100223")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PAINTING, false
                        ))
                        .title("In20100223")
                        .description("Obtain a Painting"))
                .parent(_ -> "timo:tab_timo/legacy/in20100219")
                .criterion("diamond_chestplate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PAINTING)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100227-1433")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GRASS_BLOCK, false
                        ))
                        .title("Inf20100227-1433")
                        .description("Reach the far lands")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("pos_x", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .x(new UniformNumber<>(
                                                Optional.of(12550821.0), Optional.empty()
                                        ))
                        )
                ))
                .criterion("neg_x", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .x(new UniformNumber<>(
                                                Optional.empty(), Optional.of(-12550821.0)
                                        ))
                        )
                ))
                .criterion("pos_z", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .z(new UniformNumber<>(
                                                Optional.of(12550821.0), Optional.empty()
                                        ))
                        )
                ))
                .criterion("neg_z", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .z(new UniformNumber<>(
                                                Optional.empty(), Optional.of(-12550821.0)
                                        ))
                        )
                ))
                .requirement("pos_x", "neg_x", "pos_z", "neg_z")
                .rewardFunction(_ -> "timo:advancement_rewards/inf20100227-1433");
        generator.advancement("timo", "tab_timo/legacy/inf20100313")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND, false
                        ))
                        .title("Inf20100313")
                        .description("Obtain all Diamond tools")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/inf20100227-1433")
                .criterion("hoe", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_HOE)
                                )
                        ), Optional.empty()
                ))
                .criterion("shovel", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_SHOVEL)
                                )
                        ), Optional.empty()
                ))
                .criterion("pickaxe", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_PICKAXE)
                                )
                        ), Optional.empty()
                ))
                .criterion("axe", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_AXE)
                                )
                        ), Optional.empty()
                ))
                .criterion("sword", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DIAMOND_SWORD)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100607")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_SIGN, false
                        ))
                        .title("Inf20100607")
                        .description("Obtain an Oak Sign, an Oak Door and a Ladder"))
                .parent(_ -> "timo:tab_timo/legacy/inf20100313")
                .criterion("sign", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_SIGN)
                                )
                        ), Optional.empty()
                ))
                .criterion("door", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_DOOR)
                                )
                        ), Optional.empty()
                ))
                .criterion("ladder", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LADDER)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100611")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("Inf20100611")
                        .description("Reach y=2032")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy/inf20100607")
                .criterion("requirement", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .y(new UniformNumber<>(
                                                Optional.of(2032.0), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/inf20100611");
        generator.advancement("timo", "tab_timo/legacy/inf20100615")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BUCKET, false
                        ))
                        .title("Inf20100615")
                        .description("Obtain a Bucket, a Water Bucket and a Lava Bucket"))
                .parent(_ -> "timo:tab_timo/legacy/inf20100611")
                .criterion("empty", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BUCKET)
                                )
                        ), Optional.empty()
                ))
                .criterion("water", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(WATER_BUCKET)
                                )
                        ), Optional.empty()
                ))
                .criterion("lava", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LAVA_BUCKET)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100618")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                MINECART, false
                        ))
                        .title("Inf20100618")
                        .description("Obtain a Minecart and a Rail"))
                .parent(_ -> "timo:tab_timo/legacy/inf20100615")
                .criterion("minecart", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(MINECART)
                                )
                        ), Optional.empty()
                ))
                .criterion("rail", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(RAIL)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100625-2")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SPAWNER, false
                        ))
                        .title("Inf20100625-2")
                        .description("Obtain a Spawner"))
                .parent(_ -> "timo:tab_timo/legacy/inf20100618")
                .criterion("spawner", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SPAWNER)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/inf20100629")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_STAIRS, false
                        ))
                        .title("Inf20100629")
                        .description("Obtain Oak Stairs and Cobblestone Stairs"))
                .parent(_ -> "timo:tab_timo/legacy/inf20100625-2")
                .criterion("oak", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_STAIRS)
                                )
                        ), Optional.empty()
                ))
                .criterion("cobble", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COBBLESTONE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.1")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                REDSTONE_ORE, false
                        ))
                        .title("a 1.0.1")
                        .description("Obtain a Redstone Dust, a Redstone ore, a Redstone Torch, a Stone Button, a Stone Pressure Plate, a Oak Pressure Plate, a Lever and an Iron Door")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("iron_door", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(IRON_DOOR)
                                )
                        ), Optional.empty()
                ))
                .criterion("lever", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LEVER)
                                )
                        ), Optional.empty()
                ))
                .criterion("oak_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_PRESSURE_PLATE)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_DUST)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone_ore", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone_torch", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_TORCH)
                                )
                        ), Optional.empty()
                ))
                .criterion("stone_button", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(STONE_BUTTON)
                                )
                        ), Optional.empty()
                ))
                .criterion("stone_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(STONE_PRESSURE_PLATE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.3", Generator.Range.to(CHERRY.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ZOMBIE_SPAWN_EGG, false
                        ))
                        .title("a 1.0.3")
                        .description("Kill a Zombie"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.1")
                .criterion("zombie", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "zombie")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "zombie")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.3", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ZOMBIE_SPAWN_EGG, false
                        ))
                        .title("a 1.0.3")
                        .description("Punch a Zombie"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.1")
                .criterion("zombie", new AdvancementGenerator.PlayerHurtEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "zombie")
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.4")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ICE, false
                        ))
                        .title("a 1.0.4")
                        .description("Obtain Ice"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.3")
                .criterion("ice", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(ICE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.5")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SNOW_BLOCK, false
                        ))
                        .title("a 1.0.5")
                        .description("Obtain a Snow Block and a Snow Ball"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.4")
                .criterion("block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SNOW_BLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("ball", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SNOWBALL)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.6")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CACTUS, false
                        ))
                        .title("a 1.0.6")
                        .description("Obtain a Cactus and an Oak Boat"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.5")
                .criterion("cactus", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CACTUS)
                                )
                        ), Optional.empty()
                ))
                .criterion("boat", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_BOAT)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.8")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COW_SPAWN_EGG, false
                        ))
                        .title("a 1.0.8")
                        .description("Kill a Cow"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.6")
                .criterion("cow", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "cow")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "cow")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.11")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BOOK, false
                        ))
                        .title("a 1.0.11")
                        .description("Obtain Paper, a Book, a Bookshelf, a Clay Ball, a Brick, Bricks, Clay and Sugar Cane"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.8")
                .criterion("paper", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PAPER)
                                )
                        ), Optional.empty()
                ))
                .criterion("book", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BOOK)
                                )
                        ), Optional.empty()
                ))
                .criterion("bookshelf", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BOOKSHELF)
                                )
                        ), Optional.empty()
                ))
                .criterion("sugar_cane", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SUGAR_CANE)
                                )
                        ), Optional.empty()
                ))
                .criterion("clay", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CLAY)
                                )
                        ), Optional.empty()
                ))
                .criterion("clay_ball", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CLAY_BALL)
                                )
                        ), Optional.empty()
                ))
                .criterion("brick", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BRICK)
                                )
                        ), Optional.empty()
                ))
                .criterion("bricks", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BRICKS)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.13", Generator.Range.to(CHERRY.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SLIME_SPAWN_EGG, false
                        ))
                        .title("a 1.0.13")
                        .description("Kill a Slime"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.11")
                .criterion("slime", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "slime")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "slime")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.13", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SLIME_SPAWN_EGG, false
                        ))
                        .title("a 1.0.13")
                        .description("Punch a Slime"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.11")
                .criterion("slime", new AdvancementGenerator.PlayerHurtEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "slime")
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.14")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                JUKEBOX, false
                        ))
                        .title("a 1.0.14")
                        .description("Obtain a Jukebox, Music Disc 13 and Cat, a Furnace Minecraft and a Chest Minecart"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.13")
                .criterion("jukebox", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(JUKEBOX)
                                )
                        ), Optional.empty()
                ))
                .criterion("music_disc_13", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(MUSIC_DISC_13)
                                )
                        ), Optional.empty()
                ))
                .criterion("music_disc_cat", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(MUSIC_DISC_CAT)
                                )
                        ), Optional.empty()
                ))
                .criterion("furnace_minecart", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(FURNACE_MINECART)
                                )
                        ), Optional.empty()
                ))
                .criterion("chest_minecart", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CHEST_MINECART)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.0.17")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_FENCE, false
                        ))
                        .title("a 1.0.17")
                        .description("Obtain an Oak Fence"))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.14")
                .criterion("fence", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_FENCE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.1.0")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COMPASS, false
                        ))
                        .title("a 1.1.0")
                        .description("Obtain a Compass")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/a1.0.17")
                .criterion("compass", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COMPASS)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.1.1")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                FISHING_ROD, false
                        ))
                        .title("a 1.1.1")
                        .description("Obtain a Fishing Rod"))
                .parent(_ -> "timo:tab_timo/legacy/a1.1.0")
                .criterion("fishing_rod", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(FISHING_ROD)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/a1.2.0")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHERRACK, false
                        ))
                        .title("a 1.2.0")
                        .description("Go into the nether and obtain Netherrack, Soul Sand, Glowstone, a Clock, Glowstone Dust, \"Raw Fish\" and \"Cooked Fish\""))
                .parent(_ -> "timo:tab_timo/legacy/a1.1.1")
                .criterion("nether", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .dimension(_ -> "the_nether")
                        )
                ))
                .criterion("netherrack", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(NETHERRACK)
                                )
                        ), Optional.empty()
                ))
                .criterion("soul_sand", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SOUL_SAND)
                                )
                        ), Optional.empty()
                ))
                .criterion("glowstone", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GLOWSTONE)
                                )
                        ), Optional.empty()
                ))
                .criterion("glowstone_dust", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GLOWSTONE_DUST)
                                )
                        ), Optional.empty()
                ))
                .criterion("clock", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("cod", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COD)
                                )
                        ), Optional.empty()
                ))
                .criterion("cooked_cod", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COOKED_COD)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.0")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                EGG, false
                        ))
                        .title("Finally Beta (b 1.0)")
                        .description("Obtain an Egg"))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("egg", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(EGG)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.2")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CAKE, false
                        ))
                        .title("b 1.2")
                        .description("Obtain a Cake, Lapis Lazuli, a Lapis Ore and a Note Block"))
                .parent(_ -> "timo:tab_timo/legacy/b1.0")
                .criterion("cake", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CAKE)
                                )
                        ), Optional.empty()
                ))
                .criterion("lapis_lazuli", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LAPIS_LAZULI)
                                )
                        ), Optional.empty()
                ))
                .criterion("lapis_ore", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LAPIS_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("note_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(NOTE_BLOCK)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.3")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BED.red(), false
                        ))
                        .title("b 1.3")
                        .description("Obtain a Bed and a Repeater"))
                .parent(_ -> "timo:tab_timo/legacy/b1.2")
                .criterion("bed", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(BED.list().toArray(VersionId[]::new))
                                )
                        ), Optional.empty()
                ))
                .criterion("repeater", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REPEATER)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.4")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COOKIE, false
                        ))
                        .title("b 1.4")
                        .description("Obtain Cocoa Beans and a Cookie"))
                .parent(_ -> "timo:tab_timo/legacy/b1.3")
                .criterion("cocoa_beans", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(COCOA_CROP)
                                )
                        ), Optional.empty()
                ))
                .criterion("cookie", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COOKIE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.5")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SPRUCE_SAPLING, false
                        ))
                        .title("b 1.5")
                        .description("Obtain a Spruce Sapling and a Birch Sapling"))
                .parent(_ -> "timo:tab_timo/legacy/b1.4")
                .criterion("spruce", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(SPRUCE_SAPLING)
                                )
                        ), Optional.empty()
                ))
                .criterion("birch", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BIRCH_SAPLING)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.6")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                FILLED_MAP, false
                        ))
                        .title("b 1.6")
                        .description("Obtain a Map"))
                .parent(_ -> "timo:tab_timo/legacy/b1.5")
                .criterion("map", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(MAP)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.7")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PISTON, false
                        ))
                        .title("b 1.7")
                        .description("Obtain a Piston, a Sticky Piston and Shears"))
                .parent(_ -> "timo:tab_timo/legacy/b1.6")
                .criterion("piston", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(PISTON)
                                )
                        ), Optional.empty()
                ))
                .criterion("sticky_piston", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(STICKY_PISTON)
                                )
                        ), Optional.empty()
                ))
                .criterion("shears", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SHEARS)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.8")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_STAIRS, false
                        ))
                        .title("b 1.8")
                        .description("Kill a Silverfish and an Enderman, go into a plains village and obtain Mossy Stone Bricks, an Iron Bar, a Glass Pane, a Mushroom Block and an Oak Fence Gate")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy/b1.7")
                .criterion("silverfish", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "silverfish")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "silverfish")
                        ), Optional.empty()
                ))
                .criterion("enderman", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "enderman")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "enderman")
                        ), Optional.empty()
                ))
                .criterion("village", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .structure(_ -> "village_plains")
                        )
                ))
                .criterion("mossy_stone_bricks", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(MOSSY_STONE_BRICKS)
                                )
                        ), Optional.empty()
                ))
                .criterion("iron_bars", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(IRON_BARS)
                                )
                        ), Optional.empty()
                ))
                .criterion("glass_pane", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(GLASS_PANE)
                                )
                        ), Optional.empty()
                ))
                .criterion("mushroom_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(BROWN_MUSHROOM_BLOCK, RED_MUSHROOM_BLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("oak_fence_gate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OAK_FENCE_GATE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                MYCELIUM, false
                        ))
                        .title("b 1.9pre")
                        .description("Visit a Mushroom Island"))
                .parent(_ -> "timo:tab_timo/legacy/b1.8")
                .criterion("location", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "mushroom_fields")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre2")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                POTION, false
                        ))
                        .title("b 1.9pre2")
                        .description("Obtain a Glass Bottle, Magma Cream, Blaze Powder, a Spider Eye and a Fermented Spider Eye"))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre")
                .criterion("glass_bottle", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(GLASS_BOTTLE)
                                )
                        ), Optional.empty()
                ))
                .criterion("magma_cream", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(MAGMA_CREAM)
                                )
                        ), Optional.empty()
                ))
                .criterion("blaze_powder", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BLAZE_POWDER)
                                )
                        ), Optional.empty()
                ))
                .criterion("spider_eye", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SPIDER_EYE)
                                )
                        ), Optional.empty()
                ))
                .criterion("fermented_spider_eye", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(FERMENTED_SPIDER_EYE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre3")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                POTION, false
                        ))
                        .title("b 1.9pre3")
                        .description("Obtain a Potion"))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre2")
                .criterion("potion", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(POTION)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre4")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                END_STONE, false
                        ))
                        .title("b 1.9pre4")
                        .description("Go into the End")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre3")
                .criterion("end", new AdvancementGenerator.ChangedDimension(
                        Optional.empty(), Optional.of(_ -> "the_end")
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre5", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DRAGON_HEAD, false
                        ))
                        .title("b 1.9pre5")
                        .description("Hurt the Ender Dragon")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre4")
                .criterion("ender_dragon", new AdvancementGenerator.PlayerHurtEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "ender_dragon")
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre6", Generator.Range.to(CHERRY.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DRAGON_EGG, false
                        ))
                        .title("b 1.9pre4")
                        .description("Kill the Ender Dragon")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre4")
                .criterion("ender_dragon", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "ender_dragon")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "ender_dragon")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/b1.9pre6", Generator.Range.from(CHERRY))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DRAGON_EGG, false
                        ))
                        .title("b 1.9pre5")
                        .description("Kill the Ender Dragon")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(_ -> "timo:tab_timo/legacy/b1.9pre5")
                .criterion("ender_dragon", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "ender_dragon")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "ender_Drragon")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.0")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DRAGON_EGG, false
                        ))
                        .title("1.0")
                        .description("Obtain a Dragon Egg"))
                .parent(_ -> "timo:tab_timo/legacy")
                .criterion("dragon_egg", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(DRAGON_EGG)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.1", Generator.Range.to(NETHER.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CHEST, false
                        ))
                        .title("1.1")
                        .description("Loot a Weaponsmith"))
                .parent(_ -> "timo:tab_timo/legacy/1.0")
                .criterion("weaponsmith", new AdvancementGenerator.Tick());
        generator.advancement("timo", "tab_timo/legacy/1.1", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CHEST, false
                        ))
                        .title("1.1")
                        .description("Loot a Weaponsmith"))
                .parent(_ -> "timo:tab_timo/legacy/1.0")
                .criterion("weaponsmith", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/village/village_weaponsmith")
                ));
        generator.advancement("timo", "tab_timo/legacy/1.2", Generator.Range.to(DIMENSIONS.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                JUNGLE_LOG, false
                        ))
                        .title("1.2")
                        .description("Discover every Jungle Biome"))
                .parent(_ -> "timo:tab_timo/legacy/1.1")
                .criterion("jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "jungle")
                        )
                ))
                .criterion("sparse_jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "jungle_edge")
                        )
                ))
                .criterion("bamboo_jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "bamboo_jungle")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.2", Generator.Range.from(DIMENSIONS))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                JUNGLE_LOG, false
                        ))
                        .title("1.2")
                        .description("Discover every Jungle Biome"))
                .parent(_ -> "timo:tab_timo/legacy/1.1")
                .criterion("jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "jungle")
                        )
                ))
                .criterion("sparse_jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "sparse_jungle")
                        )
                ))
                .criterion("bamboo_jungle", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "bamboo_jungle")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.3")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                EMERALD, false
                        ))
                        .title("1.3")
                        .description("Successfully trade with a Villager and discover a Desert Pyramid and a Jungle Pyramid"))
                .parent(_ -> "timo:tab_timo/legacy/1.2")
                .criterion("trade", new AdvancementGenerator.VillagerTrade(
                        Optional.empty(), Optional.empty()
                ))
                .criterion("jungle_pyramid", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .structure(_ -> "jungle_pyramid")
                        )
                ))
                .criterion("desert_pyramid", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .structure(_ -> "desert_pyramid")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.4")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                NETHER_STAR, false
                        ))
                        .title("1.4")
                        .description("Kill a Wither and craft a Beacon"))
                .parent(_ -> "timo:tab_timo/legacy/1.3")
                .criterion("beacon", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(BEACON)
                                )
                        ), Optional.empty()
                ))
                .criterion("wither", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "wither")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "wither")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.5")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                REDSTONE_DUST, false
                        ))
                        .title("1.5")
                        .description("Obtain all Redstone Items"))
                .parent(_ -> "timo:tab_timo/legacy/1.4")
                .criterion("redstone_dust", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_DUST)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone_torch", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_TORCH)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_BLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("repeater", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REPEATER)
                                )
                        ), Optional.empty()
                ))
                .criterion("comparator", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(COMPARATOR)
                                )
                        ), Optional.empty()
                ))
                .criterion("lever", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LEVER)
                                )
                        ), Optional.empty()
                ))
                .criterion("wooden_button", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .tag(_ -> "wooden_buttons")
                                )
                        ), Optional.empty()
                ))
                .criterion("stone_button", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .tag(_ -> "stone_buttons")
                                )
                        ), Optional.empty()
                ))
                .criterion("wooden_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .tag(_ -> "wooden_pressure_plates")
                                )
                        ), Optional.empty()
                ))
                .criterion("stone_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(STONE_PRESSURE_PLATE, POLISHED_BLACKSTONE_PRESSURE_PLATE)
                                )
                        ), Optional.empty()
                ))
                .criterion("light_weighted_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(LIGHT_WEIGHTED_PRESSURE_PLATE)
                                )
                        ), Optional.empty()
                ))
                .criterion("heavy_weighted_pressure_plate", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HEAVY_WEIGHTED_PRESSURE_PLATE)
                                )
                        ), Optional.empty()
                ))
                .criterion("daylight_detecor", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DAYLIGHT_DETECTOR)
                                )
                        ), Optional.empty()
                ))
                .criterion("piston", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PISTON)
                                )
                        ), Optional.empty()
                ))
                .criterion("sticky_piston", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(STICKY_PISTON)
                                )
                        ), Optional.empty()
                ))
                .criterion("dropper", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DROPPER)
                                )
                        ), Optional.empty()
                ))
                .criterion("dispenser", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DISPENSER)
                                )
                        ), Optional.empty()
                ))
                .criterion("hopper", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HOPPER)
                                )
                        ), Optional.empty()
                ))
                .criterion("trapped_chest", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TRAPPED_CHEST)
                                )
                        ), Optional.empty()
                ))
                .criterion("observer", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(OBSERVER)
                                )
                        ), Optional.empty()
                ))
                .criterion("rail", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(RAIL)
                                )
                        ), Optional.empty()
                ))
                .criterion("powered_rail", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(POWERED_RAIL)
                                )
                        ), Optional.empty()
                ))
                .criterion("detector_rail", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DETECTOR_RAIL)
                                )
                        ), Optional.empty()
                ))
                .criterion("activator_rail", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(ACTIVATOR_RAIL)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone_lamp", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(REDSTONE_LAMP)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.6")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND_HORSE_ARMOR, false
                        ))
                        .title("1.6")
                        .description("Tame a Horse"))
                .parent(_ -> "timo:tab_timo/legacy/1.5")
                .criterion("horse",new AdvancementGenerator.TameAnimal(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "horse")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "horse")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.7")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ELYTRA, false
                        ))
                        .title("1.7")
                        .description("Discover a Savanna and a Dark Forest"))
                .parent(_ -> "timo:tab_timo/legacy/1.6")
                .criterion("savanna", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "savanna")
                        )
                ))
                .criterion("dark_forest", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "dark_forest")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.8")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                RABBIT_FOOT, false
                        ))
                        .title("1.8")
                        .description("Kill a Rabbit"))
                .parent(_ -> "timo:tab_timo/legacy/1.7")
                .criterion("rabbit", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "rabbit")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "rabbit")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.9")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ELYTRA, false
                        ))
                        .title("1.9")
                        .description("Respawn the Ender Dragon and obtain an Elytra"))
                .parent(_ -> "timo:tab_timo/legacy/1.8")
                .criterion("ender_dragon", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(
                                                new EntityPredicate.Player(
                                                        Optional.of(
                                                                Map.of(_ -> "end/respawn_dragon", true)
                                                        ),
                                                        Optional.empty(), Optional.empty(), Optional.empty(),
                                                        Optional.empty()
                                                )
                                        )
                        )
                ))
                .criterion("elytra", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(ELYTRA)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.10")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                TIPPED_ARROW, false
                        ))
                        .title("1.10")
                        .description("Kill a Husk and Stray"))
                .parent(_ -> "timo:tab_timo/legacy/1.9")
                .criterion("husk", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "husk")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "husk")
                        ), Optional.empty()
                ))
                .criterion("stray", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "stray")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "stray")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.11")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                TOTEM_OF_UNDYING, false
                        ))
                        .title("1.11")
                        .description("Obtain a Totem of Undying and kill an Evoker and a Vindicator"))
                .parent(_ -> "timo:tab_timo/legacy/1.10")
                .criterion("totem", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TOTEM_OF_UNDYING)
                                )
                        ), Optional.empty()
                ))
                .criterion("evoker", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "evoker")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "evoker")
                        ), Optional.empty()
                ))
                .criterion("vindicator", new AdvancementGenerator.PlayerKilledEntity(
                        Optional.of(
                                new AdvancementGenerator.EntityProperties(
                                        Entity.THIS,
                                        new EntityPredicate()
                                                .entityType(_ -> "vindicator")
                                )
                        ), Optional.of(
                                new EntityPredicate()
                                        .entityType(_ -> "vindicator")
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.12")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GLAZED_TERRACOTTA.red(), false
                        ))
                        .title("1.12")
                        .description("Obtain Glazed Terracotta, Concrete Powder and Concrete"))
                .parent(_ -> "timo:tab_timo/legacy/1.11")
                .criterion("glazed_terracotta", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(GLAZED_TERRACOTTA.list().toArray(VersionId[]::new))
                                )
                        ), Optional.empty()
                ))
                .criterion("concrete_powder", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(CONCRETE_POWDER.list().toArray(VersionId[]::new))
                                )
                        ), Optional.empty()
                ))
                .criterion("concrete", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .items(CONCRETE.list().toArray(VersionId[]::new))
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.13")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                HEART_OF_THE_SEA, false
                        ))
                        .title("1.13")
                        .description("Obtain a Heart of the Sea"))
                .parent(_ -> "timo:tab_timo/legacy/1.12")
                .criterion("heart_of_the_sea", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HEART_OF_THE_SEA)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.14", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CROSSBOW, false
                        ))
                        .title("1.14")
                        .description("Complete a Raid"))
                .parent(_ -> "timo:tab_timo/legacy/1.13")
                .criterion("raid", new AdvancementGenerator.HeroOfTheVillage());
        generator.advancement("timo", "tab_timo/legacy/1.15", Generator.Range.from(BEES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                HONEY_BOTTLE, false
                        ))
                        .title("1.15")
                        .description("Obtain all Honey related items"))
                .parent(_ -> "timo:tab_timo/legacy/1.14")
                .criterion("honey_bottle", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HONEY_BOTTLE)
                                )
                        ), Optional.empty()
                ))
                .criterion("honey_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HONEY_BLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("honeycomb", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HONEYCOMB)
                                )
                        ), Optional.empty()
                ))
                .criterion("honeycomb_block", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(HONEYCOMB_BLOCK)
                                )
                        ), Optional.empty()
                ))
                .criterion("bee_nest", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BEE_NEST)
                                )
                        ), Optional.empty()
                ))
                .criterion("beehive", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BEEHIVE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.16", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CRIMSON_NYLIUM, false
                        ))
                        .title("1.16")
                        .description("Discover a Warped Forest and Crimson Forest and destroy a tree in both biomes"))
                .parent(_ -> "timo:tab_timo/legacy/1.15")
                .criterion("warped_forest", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "warped_forest")
                        )
                ))
                .criterion("crimson_forest", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "crimson_forest")
                        )
                ))
                .criterion("warped_stem", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(WARPED_STEM)
                                )
                        ), Optional.empty()
                ))
                .criterion("crimson_stem", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(CRIMSON_STEM)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.17", Generator.Range.from(Main.DEEPSLATE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DEEPSLATE_EMERALD_ORE, false
                        ))
                        .title("1.17")
                        .description("Obtain all Deepslate Ores"))
                .parent(_ -> "timo:tab_timo/legacy/1.16")
                .criterion("coal", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_COAL_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("copper", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_COPPER_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("iron", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_IRON_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("gold", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_GOLD_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("lapis", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_LAPIS_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("emerald", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_EMERALD_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("redstone", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_REDSTONE_ORE)
                                )
                        ), Optional.empty()
                ))
                .criterion("diamond", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(DEEPSLATE_DIAMOND_ORE)
                                )
                        ), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/legacy/1.18", Generator.Range.from(FEATURES))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                POWDER_SNOW, false
                        ))
                        .title("1.18")
                        .description("Discover a Stony Peaks Biome"))
                .parent(_ -> "timo:tab_timo/legacy/1.17")
                .criterion("stony_peaks", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .biome(_ -> "stony_peaks")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.19", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SCULK, false
                        ))
                        .title("1.19")
                        .description("Discover an Ancient City"))
                .parent(_ -> "timo:tab_timo/legacy/1.18")
                .criterion("ancient_city", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .structure(_ -> "ancient_city")
                        )
                ));
        generator.advancement("timo", "tab_timo/legacy/1.20", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SNIFFER_EGG, false
                        ))
                        .title("1.20")
                        .description("Obtain a Sniffer Egg, Torchflower Seeds, a Torchflower, a Pitcher Pod and a Pitcher Plant"))
                .parent(_ -> "timo:tab_timo/legacy/1.19")
                .criterion("sniffer_egg", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SNIFFER_EGG)
                                )
                        ), Optional.empty()
                ))
                .criterion("torchflower_seeds", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TORCHFLOWER_CROP)
                                )
                        ), Optional.empty()
                ))
                .criterion("torchflower", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(TORCHFLOWER)
                                )
                        ), Optional.empty()
                ))
                .criterion("pitcher_pod", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PITCHER_CROP)
                                )
                        ), Optional.empty()
                ))
                .criterion("pitcher_plant", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(PITCHER_PLANT)
                                )
                        ), Optional.empty()
                ));
    }

    private static void generateIllegalAdvancements(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/illegal")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("Illegal")
                        .description("Obtain an illegal item")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("illegal", new AdvancementGenerator.InventoryChanged(
                        Optional.of(List.of(
                                new ItemPredicate()
                                        .tag(_ -> "timo:illegal")
                        )), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/illegal/bedrock")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("The unbreakable block")
                        .description("Obtain Bedrock")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal")
                .criterion("item", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BEDROCK)
                                )), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/illegal/budding_amethyst", Generator.Range.from(Main.DEEPSLATE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BUDDING_AMETHYST, false
                        ))
                        .title("Growing Amethysts")
                        .description("Obtain a Budding Amethyst")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal")
                .criterion("item", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BUDDING_AMETHYST)
                                )), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/illegal/reinforced_deepslate", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                REINFORCED_DEEPSLATE, false
                        ))
                        .title("Why does this take so long?")
                        .description("Obtain Reinforced Deplate")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal")
                .criterion("item", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(BEDROCK)
                                )), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/illegal/spawn_egg")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                PIG_SPAWN_EGG, false
                        ))
                        .title("Finally a Spawn Egg")
                        .description("Obtain a Spawn Egg")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal/spawner")
                .criterion("item", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .tag(_ -> "timo:spawn_eggs")
                                )), Optional.empty()
                ));
        generator.advancement("timo", "tab_timo/illegal/spawner")
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SPAWNER, false
                        ))
                        .title("I need a Spawn Egg")
                        .description("Obtain a Spawner")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal")
                .criterion("item", new AdvancementGenerator.InventoryChanged(
                        Optional.of(
                                List.of(
                                        new ItemPredicate()
                                                .item(SPAWNER)
                                )), Optional.empty()
                ));
    }

    private static void generateLootAdvancements(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/loot", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CHEST, false
                        ))
                        .title("Improved Loot")
                        .description("Loot a Dungeon")
                        .frame(AdvancementGenerator.Display.Frame.GOAL))
                .parent(timoRoot)
                .criterion("dungeon", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/simple_dungeon")
                ));
        generator.advancement("timo", "tab_timo/loot/bastion/hoglin", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COOKED_PORKCHOP, false
                        ))
                        .title("Oh no Hoglins")
                        .description("Loot a Hoglin Stable Bastion"))
                .parent(_ -> "timo:tab_timo/loot/bastion")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/bastion_hoglin_stable")
                ));
        generator.advancement("timo", "tab_timo/loot/bastion/other", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                GILDED_BLACKSTONE, false
                        ))
                        .title("Why no Netherite Scraps")
                        .description("Loot other Bastion Chests"))
                .parent(_ -> "timo:tab_timo/loot/bastion")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/bastion_other")
                ));
        generator.advancement("timo", "tab_timo/loot/shipwreck/buried_treasure", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                IRON_SHOVEL, false
                        ))
                        .title("I found the Chest")
                        .description("Loot a Buried Treasure"))
                .parent(_ -> "timo:tab_timo/loot/shipwreck/map")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/buried_treasure")
                ));
        generator.advancement("timo", "tab_timo/loot/shipwreck/map", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                FILLED_MAP, false
                        ))
                        .title("I need the Buried Treasure Map")
                        .description("Loot the Map Chest in a Shipwreck"))
                .parent(_ -> "timo:tab_timo/loot/shipwreck/treasure")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/shipwreck_map")
                ));
        generator.advancement("timo", "tab_timo/loot/shipwreck/supply", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CARROT_CROP, false
                        ))
                        .title("Hopefully good supply")
                        .description("Loot the Supply Chest in a Shipwreck"))
                .parent(_ -> "timo:tab_timo/loot/shipwreck/map")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/shipwreck_supply")
                ));
        generator.advancement("timo", "tab_timo/loot/shipwreck/treasure", new Generator.Range(NETHER, SNIFFER.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CHEST, false
                        ))
                        .title("I need Iron")
                        .description("Loot a Treasure Chest in a Shipwreck"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/shipwreck_treasure")
                ));
        generator.advancement("timo", "tab_timo/loot/shipwreck/treasure", Generator.Range.from(SNIFFER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COAST_ARMOR_TRIM_SMITHING_TEMPLATE, false
                        ))
                        .title("I need Iron")
                        .description("Loot a Treasure Chest in a Shipwreck"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/shipwreck_treasure")
                ));
        generator.advancement("timo", "tab_timo/loot/village/desert_house", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SANDSTONE, false
                        ))
                        .title("Desert")
                        .description("Loot a Desert Village House"))
                .parent(_ -> "timo:tab_timo/loot/village/savanna_house")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/village/village_desert_house")
                ));
        generator.advancement("timo", "tab_timo/loot/village/plains_house", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                OAK_LOG, false
                        ))
                        .title("Plains")
                        .description("Loot a Plains Village House"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/village/village_plains_house")
                ));
        generator.advancement("timo", "tab_timo/loot/village/savanna_house", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ACACIA_LOG, false
                        ))
                        .title("Savanna")
                        .description("Loot a Savanna Village House"))
                .parent(_ -> "timo:tab_timo/loot/village/taiga_house")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/village/village_savanna_house")
                ));
        generator.advancement("timo", "tab_timo/loot/village/taiga_house", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SPRUCE_LOG, false
                        ))
                        .title("Taiga")
                        .description("Loot a Taiga Village House"))
                .parent(_ -> "timo:tab_timo/loot/village/plains_house")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/village/village_taiga_house")
                ));
        generator.advancement("timo", "tab_timo/loot/bastion", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BLACKSTONE, false
                        ))
                        .title("Oh no a Piglin Brute")
                        .description("Go into a Bastion"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.Location(
                        new AdvancementGenerator.LocationCheck(
                                OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                new LocationPredicate()
                                        .structure(_ -> "bastion_remnant")
                        )
                ));
        generator.advancement("timo", "tab_timo/loot/desert_temple", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SANDSTONE, false
                        ))
                        .title("Why is there a secret?")
                        .description("Loot a Desert Pyramid"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/desert_pyramid")
                ));
        generator.advancement("timo", "tab_timo/loot/end_city", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                SHULKER_BOX, false
                        ))
                        .title("Oh no Levitation")
                        .description("Loot an End City"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/end_city_treasure")
                ));
        generator.advancement("timo", "tab_timo/loot/jungle_temple_dispenser", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                FIRE_CHARGE, false
                        ))
                        .title("Danger")
                        .description("Loot a Dispenser in a Jungle Temple"))
                .parent(_ -> "timo:tab_timo/loot/jungle_temple")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/jungle_temple_dispenser")
                ));
        generator.advancement("timo", "tab_timo/loot/jungle_temple", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                MOSSY_COBBLESTONE, false
                        ))
                        .title("Wildness")
                        .description("Loot a Chest in a Jungle Temple"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/jungle_temple")
                ));
        generator.advancement("timo", "tab_timo/loot/redstone_chamber_secret", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                DIAMOND, false
                        ))
                        .title("Where is the real secret?")
                        .description("Loot a hidden Chest in a Redstone Chamber"))
                .parent(_ -> "timo:tab_timo/loot/redstone_chamber")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "patrick:chests/redstone_chamber_secret")
                ));
        generator.advancement("timo", "tab_timo/loot/redstone_chamber", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                MUD_BRICKS, false
                        ))
                        .title("How does this work?")
                        .description("Loot a Redstone Chamber"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "patrick:chests/redstone_chamber")
                ));
        generator.advancement("timo", "tab_timo/loot/ruined_portal", Generator.Range.from(NETHER))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                CRYING_OBSIDIAN, false
                        ))
                        .title("I need more Obsidian")
                        .description("Loot a Ruined Portal"))
                .parent(_ -> "timo:tab_timo/loot")
                .criterion("loot", new AdvancementGenerator.PlayerGeneratesContainerLoot(
                        Optional.of(_ -> "chests/ruined_portal")
                ));
    }

    private static void generateIllegalMaster(Generator generator) {
        generator.advancement("timo", "tab_timo/illegal_master", Generator.Range.to(Main.DEEPSLATE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("Illegal Master")
                        .description("Complete all Illegal Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy_master")
                .criterion("bedrock", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/bedrock", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawner", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawner", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawn_egg", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawn_egg", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/illegal_master");
        generator.advancement("timo", "tab_timo/illegal_master", new Generator.Range(Main.DEEPSLATE, STRUCTURE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("Illegal Master")
                        .description("Complete all Illegal Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy_master")
                .criterion("budding_amethyst", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/budding_amethyst", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bedrock", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/bedrock", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawner", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawner", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawn_egg", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawn_egg", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/illegal_master");
        generator.advancement("timo", "tab_timo/illegal_master", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                BEDROCK, false
                        ))
                        .title("Illegal Master")
                        .description("Complete all Illegal Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/legacy_master")
                .criterion("budding_amethyst", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/budding_amethyst", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bedrock", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/bedrock", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("reinforced_deepslate", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/reinforced_deepslate", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawner", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawner", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("spawn_egg", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/illegal/spawn_egg", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/illegal_master");
    }

    private static void generateLootMaster(Generator generator) {
        generator.advancement("timo", "tab_timo/loot_master", new Generator.Range(NETHER, STRUCTURE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ENDER_CHEST, false
                        ))
                        .title("Loot Master")
                        .description("Complete all Loot Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal_master")
                .criterion("bastion", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/bridge", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/bridge", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/hoglin", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/hoglin", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/other", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/other", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("desert_temple", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/desert_temple", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("end_city", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/end_city", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("fortress", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/fortress", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("jungle_temple", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/jungle_temple", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("jungle_temple_dispenser", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/jungle_temple_dispenser", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("ruined_portal", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/ruined_portal", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/buried_treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/buried_treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/map", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/map", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/supply", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/supply", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/desert_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/desert_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/plains_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/plains_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/savanna_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/savanna_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/taiga_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/taiga_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/loot_master");
        generator.advancement("timo", "tab_timo/loot_master", Generator.Range.from(STRUCTURE))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                ENDER_CHEST, false
                        ))
                        .title("Loot Master")
                        .description("Complete all Loot Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(_ -> "timo:tab_timo/illegal_master")
                .criterion("bastion", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/bridge", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/bridge", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/hoglin", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/hoglin", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/other", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/other", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("bastion/treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/bastion/treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("desert_temple", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/desert_temple", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("end_city", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/end_city", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("fortress", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/fortress", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("jungle_temple", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/jungle_temple", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("jungle_temple_dispenser", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/jungle_temple_dispenser", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("redstone_chamber", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/redstone_chamber", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("redstone_chamber_secret", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/redstone_chamber_secret", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("ruined_portal", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/ruined_portal", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/buried_treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/buried_treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/map", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/map", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/supply", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/supply", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("shipwreck/treasure", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/shipwreck/treasure", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/desert_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/desert_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/plains_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/plains_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/savanna_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/savanna_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("village/taiga_house", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/loot/vilage/taiga_house", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/loot_master");
    }

    private static void generateLegacyMaster(Generator generator, VersionId timoRoot) {
        generator.advancement("timo", "tab_timo/legacy_master", Generator.Range.to(VILLAGE_AND_PILLAGE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(VILLAGE_AND_PILLAGE, BEES.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(BEES, NETHER.sub(1)))
            .display(new AdvancementGenerator.Display()
                    .icon(new AdvancementGenerator.Display.Icon(
                            COBBLESTONE, false
                    ))
                    .title("Legacy Master")
                    .description("Complete all Legacy Advancements")
                    .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
            .parent(timoRoot)
            .criterion("rd132211", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("rd161348", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20091223-2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20091231-2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100122", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100124-1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100129", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100130", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100201-1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100206", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100212-1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100219", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("in20100223", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100313", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100607", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100611", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100615", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100618", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("inf20100629", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.3", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.4", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.5", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.6", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.8", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.11", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.13", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.14", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.0.17", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.1.0", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.1.1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("a1.2.0", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.0", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.3", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.4", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.5", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.6", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.7", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.8", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.9pre", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.0", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.1", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.2", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.3", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.4", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.5", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.6", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.7", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.8", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.9", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.10", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.11", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.12", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.13", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.14", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .criterion("1.15", new AdvancementGenerator.Tick(
                    new AdvancementGenerator.EntityProperties(
                            Entity.THIS,
                            new EntityPredicate()
                                    .typeSpecific(new EntityPredicate.Player(
                                            Optional.of(
                                                    Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                            ),
                                            Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                    ))
                    )
            ))
            .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(NETHER, Main.DEEPSLATE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(Main.DEEPSLATE, FEATURES.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(FEATURES, STRUCTURE.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.18", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.18", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(STRUCTURE, CHERRY.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.18", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.18", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.19", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.19", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", new Generator.Range(CHERRY, CAMEL.sub(1)))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.18", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.18", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.19", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.19", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
        generator.advancement("timo", "tab_timo/legacy_master", Generator.Range.from(CAMEL))
                .display(new AdvancementGenerator.Display()
                        .icon(new AdvancementGenerator.Display.Icon(
                                COBBLESTONE, false
                        ))
                        .title("Legacy Master")
                        .description("Complete all Legacy Advancements")
                        .frame(AdvancementGenerator.Display.Frame.CHALLENGE))
                .parent(timoRoot)
                .criterion("rd132211", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd132211", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("rd161348", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/rd161348", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.12a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.12a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.14a", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.14a", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.24st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.24st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.26st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.26st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("c0.0.27st", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/c0.0.27st", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091223-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091223-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20091231-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20091231-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100122", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100122", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100124-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100124-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100129", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100129", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100130", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100130", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100201-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100201-1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100206", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100212-1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100206", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100219", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100219", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("in20100223", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/in20100223", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100227-1433", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100227-1433", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100313", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100313", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100607", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100607", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100611", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100611", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100615", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100615", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100618", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100618", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100625-2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100625-2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("inf20100629", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/inf20100629", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.0.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.0.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("a1.2.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/a1.2.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("b1.9pre6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/b1.9pre6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.0", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.0", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.1", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.1", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.2", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.2", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.3", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.3", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.4", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.4", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.5", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.5", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.6", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.6", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.7", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.7", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.8", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.8", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.9", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.9", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.10", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.10", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.11", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.11", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.12", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.12", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.13", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.13", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.14", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.14", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.15", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.15", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.16", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.16", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.17", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.17", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.18", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.18", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.19", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.19", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .criterion("1.20", new AdvancementGenerator.Tick(
                        new AdvancementGenerator.EntityProperties(
                                Entity.THIS,
                                new EntityPredicate()
                                        .typeSpecific(new EntityPredicate.Player(
                                                Optional.of(
                                                        Map.of(_ -> "timo:tab_timo/legacy/1.20", true)
                                                ),
                                                Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()
                                        ))
                        )
                ))
                .rewardFunction(_ -> "timo:advancement_rewards/legacy_master");
    }
}
