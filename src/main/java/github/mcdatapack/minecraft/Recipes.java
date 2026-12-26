package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.RecipeGenerator;

import javax.annotation.Nullable;

import static github.mcdatapack.minecraft.Items.DEEPSLATE;
import static github.mcdatapack.minecraft.Main.*;
import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.BREEZE_ROD;
import static github.mcdatapack.minecraft.Main.SULFUR;

public class Recipes {
    public static void generateRecipes(Generator generator) {
        generator.stonecutting("timo", "archer_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(ARCHER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "angler_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(ANGLER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "arms_up_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(ARMS_UP_POTTERY_SHERD, 4);
        generator.shaped("timo", "bedrock", Generator.Range.to(NETHER.sub(1)))
                .key('a', OBSIDIAN)
                .pattern("aaa")
                .pattern("aaa")
                .pattern("aaa")
                .result(BEDROCK);
        generator.shaped("timo", "bedrock", Generator.Range.from(NETHER))
                .key('a', OBSIDIAN)
                .key('b', NETHERITE_BLOCK)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .result(BEDROCK);
        generator.shapeless("timo", "black_concrete_powder")
                .ingredient(CONCRETE_POWDER.black())
                .result(CONCRETE.black());
        generator.shapeless("timo", "blackstone", new Generator.Range(NETHER, Main.DEEPSLATE.sub(1)))
                .ingredient(COAL, CHARCOAL)
                .ingredient(COBBLESTONE, BASALT, NETHERRACK)
                .result(BLACKSTONE, 2);
        generator.shapeless("timo", "blackstone", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(COAL, CHARCOAL)
                .ingredient(COBBLESTONE, COBBLED_DEEPSLATE, BASALT, NETHERRACK, TUFF)
                .result(BLACKSTONE, 2);
        generator.stonecutting("timo", "blade_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(BLADE_POTTERY_SHERD, 4);
        generator.blasting("timo", "blasting_raw_copper", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_COPPER_BLOCK)
                .result(COPPER_BLOCK.weathering().unaffected())
                .expereience(6.3f)
                .cookingTime(200);
        generator.blasting("timo", "blasting_raw_gold", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_GOLD_BLOCK)
                .result(GOLD_BLOCK)
                .expereience(6.3f)
                .cookingTime(200);
        generator.blasting("timo", "blasting_raw_iron", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_IRON_BLOCK)
                .result(IRON_BLOCK)
                .expereience(6.3f)
                .cookingTime(200);
        generator.shapeless("timo", "blaze_rods")
                .ingredient(BLAZE_POWDER)
                .ingredient(BLAZE_POWDER)
                .result(BLAZE_ROD);
        generator.shapeless("timo", "blue_concrete_powder")
                .ingredient(CONCRETE_POWDER.blue())
                .result(CONCRETE.blue());
        generator.shapeless("timo", "bone")
                .ingredient(BONE_MEAL)
                .ingredient(BONE_MEAL)
                .ingredient(BONE_MEAL)
                .result(BONE);
        generator.shapeless("timo", "bread")
                .ingredient(WHEAT)
                .ingredient(WHEAT)
                .ingredient(WHEAT)
                .result(BREAD);
        generator.stonecutting("timo", "brewer_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(BREWER_POTTERY_SHERD, 4);
        generator.shapeless("timo", "brown_concrete_powder")
                .ingredient(CONCRETE_POWDER.brown())
                .result(CONCRETE.brown());
        generator.shapeless("timo", "brown_dye")
                .ingredient(DYE.red())
                .ingredient(DYE.green())
                .result(DYE.brown(), 2);
        generator.shaped("timo", "budding_amethyst", Generator.Range.from(Main.DEEPSLATE))
                .key('a', AMETHYST_SHARD)
                .key('b', AMETHYST_CLUSTER)
                .key('c', AMETHYST_BLOCK)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .result(BUDDING_AMETHYST);
        generator.stonecutting("timo", "burn_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(BURN_POTTERY_SHERD, 4);
        generator.shapeless("timo", "cactus")
                .ingredient(CACTUS)
                .result(DYE.green());
        generator.shapeless("timo", "chain", Generator.Range.from(NETHER))
                .ingredient(IRON_INGOT)
                .ingredient(IRON_NUGGET)
                .ingredient(IRON_NUGGET)
                .result(IRON_CHAIN);
        generator.stonecutting("timo", "cobble", new Generator.Range(VILLAGE_AND_PILLAGE, NETHER.sub(1)))
                .ingredient(STONE, GRANITE, DIORITE, ANDESITE, END_STONE)
                .result(COBBLESTONE);
        generator.stonecutting("timo", "cobble", new Generator.Range(NETHER, Main.DEEPSLATE.sub(1)))
                .ingredient(STONE, GRANITE, DIORITE, ANDESITE, NETHERRACK, BASALT, BLACKSTONE, END_STONE)
                .result(COBBLESTONE);
        generator.stonecutting("timo", "cobble", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(STONE, GRANITE, DIORITE, ANDESITE, DEEPSLATE, TUFF, COBBLED_DEEPSLATE, NETHERRACK, BASALT, BLACKSTONE, END_STONE)
                .result(COBBLESTONE);
        generator.smithingTransform("timo", "creeper_head", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(GUNPOWDER)
                .result(CREEPER_HEAD);
        generator.smelting("timo", "crying_obsidian", Generator.Range.from(NETHER))
                .ingredient(OBSIDIAN)
                .result(CRYING_OBSIDIAN)
                .expereience(2)
                .cookingTime(100);
        generator.shapeless("timo", "cyan_concrete_powder")
                .ingredient(CONCRETE_POWDER.cyan())
                .result(CONCRETE.cyan());
        generator.stonecutting("timo", "danger_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(DANGER_POTTERY_SHERD, 4);
        generator.smithingTransform("timo", "dragon_head", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(END_STONE)
                .result(DRAGON_HEAD);
        generator.smelting("timo", "dye")
                .ingredient(list -> list.addAll(DYE.list()))
                .result(GUNPOWDER)
                .expereience(17)
                .cookingTime(20);
        generator.stonecutting("timo", "explorer_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(EXPLORER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "flow_pottery_sherd", Generator.Range.from(BREEZE_ROD))
                .ingredient(BRICK)
                .result(FLOW_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "friend_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(FRIEND_POTTERY_SHERD, 4);
        generator.smelting("timo", "glow_ink_sac", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(INK_SAC)
                .result(GLOW_INK_SAC)
                .expereience(.1f)
                .cookingTime(1);
        generator.shapeless("timo", "green_concrete_powder")
                .ingredient(CONCRETE_POWDER.green())
                .result(CONCRETE.green());
        generator.shapeless("timo", "green_dye")
                .ingredient(DYE.yellow())
                .ingredient(DYE.blue())
                .result(DYE.green(), 2);
        generator.shapeless("timo", "gray_concrete_powder")
                .ingredient(CONCRETE_POWDER.gray())
                .result(CONCRETE.gray());
        generator.stonecutting("timo", "guster_pottery_sherd", Generator.Range.from(BREEZE_ROD))
                .ingredient(BRICK)
                .result(GUSTER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "heart_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(HEART_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "heartbreak_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(HEARTBREAK_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "howl_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(HOWL_POTTERY_SHERD, 4);
        generator.smelting("timo", "ice_smelting")
                .ingredient(ICE)
                .result(WATER_BUCKET);
        generator.shapeless("timo", "ice")
                .ingredient(WATER_BUCKET)
                .ingredient(SNOW_BLOCK)
                .result(ICE);
        generator.shapeless("timo", "light_blue_concrete_powder")
                .ingredient(CONCRETE_POWDER.lightBlue())
                .result(CONCRETE.lightBlue());
        generator.shapeless("timo", "light_gray_concrete_powder")
                .ingredient(CONCRETE_POWDER.lightGray())
                .result(CONCRETE.lightGray());
        generator.shapeless("timo", "lime_concrete_powder")
                .ingredient(CONCRETE_POWDER.lime())
                .result(CONCRETE.lime());
        generator.shapeless("timo", "magenta_concrete_powder")
                .ingredient(CONCRETE_POWDER.magenta())
                .result(CONCRETE.magenta());
        generator.stonecutting("timo", "miner_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(MINER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "mourner_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(MOURNER_POTTERY_SHERD, 4);
        generator.smelting("timo", "enchanted_golden_apple")
                .ingredient(GOLDEN_APPLE)
                .result(ENCHANTED_GOLDEN_APPLE)
                .expereience(2477)
                .cookingTime(12000);
        generator.smoking("timo", "enchanted_golden_apple_smoking", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(GOLDEN_APPLE)
                .result(ENCHANTED_GOLDEN_APPLE)
                .expereience(2477)
                .cookingTime(1000);
        generator.shapeless("timo", "orange_concrete_powder")
                .ingredient(CONCRETE_POWDER.orange())
                .result(CONCRETE.orange());
        generator.shapeless("timo", "paper")
                .ingredient(SUGAR_CANE)
                .ingredient(SUGAR_CANE)
                .ingredient(SUGAR_CANE)
                .result(PAPER, 3);
        generator.smithingTransform("timo", "piglin_head", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(GOLD_INGOT)
                .result(PIGLIN_HEAD);
        generator.shapeless("timo", "pink_concrete_powder")
                .ingredient(CONCRETE_POWDER.pink())
                .result(CONCRETE.pink());
        generator.shaped("timo", "piston", Generator.Range.to(STRUCTURE.sub(1)))
                .key('a', STICKY_PISTON)
                .key('b', WATER_BUCKET, ICE, OAK_SAPLING, BIRCH_SAPLING, SPRUCE_SAPLING, JUNGLE_SAPLING, ACACIA_SAPLING, DARK_OAK_SAPLING)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PISTON, 8);
        generator.shaped("timo", "piston", new Generator.Range(STRUCTURE, CHERRY.sub(1)))
                .key('a', STICKY_PISTON)
                .key('b', WATER_BUCKET, ICE, OAK_SAPLING, BIRCH_SAPLING, SPRUCE_SAPLING, JUNGLE_SAPLING, ACACIA_SAPLING, DARK_OAK_SAPLING,
                        MANGROVE_PROPAGULE)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PISTON, 8);
        generator.shaped("timo", "piston", new Generator.Range(CHERRY, PALE_OAK.sub(1)))
                .key('a', STICKY_PISTON)
                .key('b', WATER_BUCKET, ICE, OAK_SAPLING, BIRCH_SAPLING, SPRUCE_SAPLING, JUNGLE_SAPLING, ACACIA_SAPLING, DARK_OAK_SAPLING,
                        MANGROVE_PROPAGULE, CHERRY_SAPLING)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PISTON, 8);
        generator.shaped("timo", "piston", new Generator.Range(PALE_OAK, POPLAR.sub(1)))
                .key('a', STICKY_PISTON)
                .key('b', WATER_BUCKET, ICE, OAK_SAPLING, BIRCH_SAPLING, SPRUCE_SAPLING, JUNGLE_SAPLING, ACACIA_SAPLING, DARK_OAK_SAPLING,
                        MANGROVE_PROPAGULE, CHERRY_SAPLING, PALE_OAK_SAPLING)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PISTON, 8);
        generator.shaped("timo", "piston", Generator.Range.from(POPLAR))
                .key('a', STICKY_PISTON)
                .key('b', WATER_BUCKET, ICE, OAK_SAPLING, BIRCH_SAPLING, SPRUCE_SAPLING, JUNGLE_SAPLING, ACACIA_SAPLING, DARK_OAK_SAPLING,
                        MANGROVE_PROPAGULE, CHERRY_SAPLING, PALE_OAK_SAPLING, POPLAR_SAPLING)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PISTON, 8);
        generator.smithingTransform("timo", "player_head", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(COCOA_CROP)
                .result(PLAYER_HEAD);
        generator.stonecutting("timo", "plenty_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(PLENTY_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "prize_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(PRIZE_POTTERY_SHERD, 4);
        generator.shapeless("timo", "purple_concrete_powder", Generator.Range.from(SNIFFER))
                .ingredient(CONCRETE_POWDER.purple())
                .result(CONCRETE.purple());
        generator.shapeless("timo", "red_concrete_powder")
                .ingredient(CONCRETE_POWDER.red())
                .result(CONCRETE.red());
        generator.stonecutting("timo", "scrape_pottery_sherd", Generator.Range.from(BREEZE_ROD))
                .ingredient(BRICK)
                .result(SCRAPE_POTTERY_SHERD, 4);
        generator.shapeless("timo", "sea_pickle")
                .ingredient(SEA_PICKLE)
                .result(DYE.lime());
        generator.stonecutting("timo", "sheaf_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(SHEAF_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "shelter_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(SHELTER_POTTERY_SHERD, 4);
        generator.stonecutting("timo", "snort_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(SNORT_POTTERY_SHERD, 4);
        generator.shapeless("timo", "shulker")
                .ingredient(SHULKER_SHELL)
                .ingredient(SHULKER_SHELL)
                .ingredient(CHEST)
                .result(SHULKER_BOX);
        generator.smithingTransform("timo", "skeleton_skull", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(BONE)
                .result(SKELETON_SKULL);
        generator.stonecutting("timo", "skull_pottery_sherd", Generator.Range.from(SNIFFER))
                .ingredient(BRICK)
                .result(SKULL_POTTERY_SHERD, 4);
        generator.smelting("timo", "smelting_raw_copper", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_COPPER_BLOCK)
                .result(COPPER_BLOCK.weathering().unaffected())
                .expereience(6.3f)
                .cookingTime(400);
        generator.smelting("timo", "smelting_raw_gold", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_GOLD_BLOCK)
                .result(GOLD_BLOCK)
                .expereience(6.3f)
                .cookingTime(400);
        generator.smelting("timo", "smelting_raw_iron", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(RAW_IRON)
                .result(IRON_BLOCK)
                .expereience(6.3f)
                .cookingTime(400);
        generator.shaped("timo", "terracotta")
                .key('a', RecipeGenerator.IngredientType.TAG, _ -> "saplings")
                .key('b', RecipeGenerator.IngredientType.TAG, _ -> "terracotta")
                .pattern("bbb")
                .pattern("bab")
                .pattern("bbb")
                .result(TERRACOTTA);
        generator.shapeless("timo", "water_bucket")
                .ingredient(ICE)
                .ingredient(BUCKET)
                .result(WATER_BUCKET);
        generator.shapeless("timo", "white_concrete_powder")
                .ingredient(CONCRETE_POWDER.white())
                .result(CONCRETE.white());
        generator.smithingTransform("timo", "whiter_skeleton_skull", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(COAL)
                .result(WITHER_SKELETON_SKULL);
        generator.shapeless("timo", "yellow_concrete_powder")
                .ingredient(CONCRETE_POWDER.yellow())
                .result(CONCRETE.yellow());
        generator.smithingTransform("timo", "zombie_head", Generator.Range.from(SNIFFER))
                .template(SKULL_POTTERY_SHERD)
                .base(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .addition(EMERALD)
                .result(ZOMBIE_HEAD);

        generator.stonecutting("timo", "woodcutter/barrel", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(BARREL);
        generator.stonecutting("timo", "woodcutter/bees", Generator.Range.from(BEES))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(BEEHIVE);
        generator.stonecutting("timo", "woodcutter/bookshelf", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(BOOKSHELF);
        generator.stonecutting("timo", "woodcutter/bowl", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(BOWL);
        generator.stonecutting("timo", "woodcutter/campfire", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(CAMPFIRE);
        generator.stonecutting("timo", "woodcutter/chest", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(CHEST);
        generator.stonecutting("timo", "woodcutter/crafting_table", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(CRAFTING_TABLE);
        generator.stonecutting("timo", "woodcutter/chiseled_bookshelf", Generator.Range.from(SNIFFER))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(CHISELED_BOOKSHELF);
        generator.stonecutting("timo", "woodcutter/jukebox", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(JUKEBOX);
        generator.stonecutting("timo", "woodcutter/note_block", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(NOTE_BLOCK);
        generator.stonecutting("timo", "woodcutter/soul_campfire", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(SOUL_CAMPFIRE);
        generator.stonecutting("timo", "woodcutter/stick", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(STICK);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), ACACIA_PLANKS, ACACIA_SAPLING, ACACIA_LOG, ACACIA_HANGING_SIGN, ACACIA_SIGN,
                ACACIA_DOOR, ACACIA_FENCE, ACACIA_FENCE_GATE, ACACIA_SLAB, ACACIA_STAIRS, ACACIA_TRAPDOOR, ACACIA_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(CHERRY), BAMBOO_PLANKS, null, BAMBOO_BLOCK, BAMBOO_HANGING_SIGN, BAMBOO_SIGN,
                BAMBOO_DOOR, BAMBOO_FENCE, BAMBOO_FENCE_GATE, BAMBOO_SLAB, BAMBOO_STAIRS, BAMBOO_TRAPDOOR, BAMBOO_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), BIRCH_PLANKS, BIRCH_SAPLING, BIRCH_LOG, BIRCH_HANGING_SIGN, BIRCH_SIGN,
                BIRCH_DOOR, BIRCH_FENCE, BIRCH_FENCE_GATE, BIRCH_SLAB, BIRCH_STAIRS, BIRCH_TRAPDOOR, BIRCH_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(CHERRY), CHERRY_PLANKS, CHERRY_SAPLING, CHERRY_LOG, CHERRY_HANGING_SIGN, CHERRY_SIGN,
                CHERRY_DOOR, CHERRY_FENCE, CHERRY_FENCE_GATE, CHERRY_SLAB, CHERRY_STAIRS, CHERRY_TRAPDOOR, CHERRY_TRAPDOOR);
        generateWoodcutterWoodType(generator, Generator.Range.from(NETHER), CRIMSON_PLANKS, null, CRIMSON_STEM, CRIMSON_HANGING_SIGN, CRIMSON_SIGN,
                CRIMSON_DOOR, CRIMSON_FENCE, CRIMSON_FENCE_GATE, CRIMSON_SLAB, CRIMSON_STAIRS, CRIMSON_TRAPDOOR, CRIMSON_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), DARK_OAK_PLANKS, DARK_OAK_SAPLING, DARK_OAK_LOG, DARK_OAK_HANGING_SIGN, DARK_OAK_SIGN,
                DARK_OAK_DOOR, DARK_OAK_FENCE, DARK_OAK_FENCE_GATE, DARK_OAK_SLAB, DARK_OAK_STAIRS, DARK_OAK_TRAPDOOR, DARK_OAK_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), JUNGLE_PLANKS, JUNGLE_SAPLING, JUNGLE_LOG, JUNGLE_HANGING_SIGN, JUNGLE_SIGN,
                JUNGLE_DOOR, JUNGLE_FENCE, JUNGLE_FENCE_GATE, JUNGLE_SLAB, JUNGLE_STAIRS, JUNGLE_TRAPDOOR, JUNGLE_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(STRUCTURE), MANGROVE_PLANKS, MANGROVE_PROPAGULE, MANGROVE_LOG, MANGROVE_HANGING_SIGN, MANGROVE_SIGN,
                MANGROVE_DOOR, MANGROVE_FENCE, MANGROVE_FENCE_GATE, MANGROVE_SLAB, MANGROVE_STAIRS, MANGROVE_TRAPDOOR, MANGROVE_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), OAK_PLANKS, OAK_SAPLING, OAK_LOG, OAK_HANGING_SIGN, OAK_SIGN,
                OAK_DOOR, OAK_FENCE, OAK_FENCE_GATE, OAK_SLAB, OAK_STAIRS, OAK_TRAPDOOR, OAK_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(VILLAGE_AND_PILLAGE), SPRUCE_PLANKS, SPRUCE_SAPLING, SPRUCE_LOG, SPRUCE_HANGING_SIGN, SPRUCE_SIGN,
                SPRUCE_DOOR, SPRUCE_FENCE, SPRUCE_FENCE_GATE, SPRUCE_SLAB, SPRUCE_STAIRS, SPRUCE_TRAPDOOR, SPRUCE_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(NETHER), WARPED_PLANKS, null, WARPED_STEM, WARPED_HANGING_SIGN, WARPED_SIGN,
                WARPED_DOOR, WARPED_FENCE, WARPED_FENCE_GATE, WARPED_SLAB, WARPED_STAIRS, WARPED_TRAPDOOR, WARPED_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(PALE_OAK), PALE_OAK_PLANKS, PALE_OAK_SAPLING, PALE_OAK_LOG, PALE_OAK_HANGING_SIGN,
                PALE_OAK_SIGN, PALE_OAK_DOOR, PALE_OAK_FENCE, PALE_OAK_FENCE_GATE, PALE_OAK_SLAB, PALE_OAK_STAIRS, PALE_OAK_TRAPDOOR, PALE_OAK_SHELF);
        generateWoodcutterWoodType(generator, Generator.Range.from(POPLAR), POPLAR_PLANKS, POPLAR_SAPLING, POPLAR_LOG, POPLAR_HANGING_SIGN,
                POPLAR_SIGN, POPLAR_DOOR, POPLAR_FENCE, POPLAR_FENCE_GATE, POPLAR_SLAB, POPLAR_STAIRS, POPLAR_TRAPDOOR, POPLAR_SHELF);

        generator.shapeless("timo", "unpack/amethyst", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(AMETHYST_BLOCK)
                .result(AMETHYST_SHARD, 4);
        generator.shapeless("timo", "unpack/blue_ice")
                .ingredient(BLUE_ICE)
                .result(PACKED_ICE, 9);
        generator.shapeless("timo", "unpack/dripstone", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(DRIPSTONE_BLOCK)
                .result(POINTED_DRIPSTONE, 4);
        generator.shapeless("timo", "unpack/nether_wart")
                .ingredient(NETHER_WART_BLOCK)
                .result(NETHER_WART, 9);
        generator.shapeless("timo", "unpack/packed_ice")
                .ingredient(PACKED_ICE)
                .result(ICE, 9);
        generator.shapeless("timo", "unpack/quartz")
                .ingredient(QUARTZ_BLOCK)
                .result(QUARTZ, 4);
        generator.shapeless("timo","unpack/wool")
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "wool")
                .result(TRIPWIRE, 4);
        generateMaterialUnpack(generator, DIAMOND, DIAMOND_HELMET, DIAMOND_CHESTPLATE, DIAMOND_LEGGINGS, DIAMOND_BOOTS, DIAMOND_SWORD, DIAMOND_AXE,
                DIAMOND_PICKAXE, DIAMOND_SHOVEL, DIAMOND_HOE, DIAMOND_SPEAR, DIAMOND_HORSE_ARMOR);
        generateMaterialUnpack(generator, GOLD_INGOT, GOLDEN_HELMET, GOLDEN_CHESTPLATE, GOLDEN_LEGGINGS, GOLDEN_BOOTS, GOLDEN_SWORD, GOLDEN_AXE,
                GOLDEN_PICKAXE, GOLDEN_SHOVEL, GOLDEN_HOE, GOLDEN_SPEAR, GOLDEN_HORSE_ARMOR);
        generateMaterialUnpack(generator, IRON_INGOT, IRON_HELMET, IRON_CHESTPLATE, IRON_LEGGINGS, IRON_BOOTS, IRON_SWORD, IRON_AXE,
                IRON_PICKAXE, IRON_SHOVEL, IRON_HOE, IRON_SPEAR, IRON_HORSE_ARMOR);
        generateMaterialUnpack(generator, LEATHER, LEATHER_HELMET, LEATHER_CHESTPLATE,
                LEATHER_LEGGINGS, LEATHER_BOOTS, null, null, null, null, null, null, null);
        generator.shapeless("timo", "unpack/leather_horse_armor", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(LEATHER_HORSE_ARMOR)
                .result(LEATHER, 6);

        generator.shaped("timo", "spawn_eggs/allay", Generator.Range.from(STRUCTURE))
                .key('a', AMETHYST_SHARD)
                .key('b', BUDDING_AMETHYST)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(ALLAY_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/axolotl", Generator.Range.from(Main.DEEPSLATE))
                .key('a', MOSS_BLOCK)
                .key('b', TROPICAL_FISH_BUCKET)
                .key('c', TROPICAL_FISH)
                .key('d', CLAY)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("ddd")
                .result(AXOLOTL_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/bat", Generator.Range.to(Main.DEEPSLATE.sub(1)))
                .key('a', CONCRETE.black())
                .key('b', STONE)
                .pattern("ab")
                .pattern("ba")
                .result(BAT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/bat", Generator.Range.from(Main.DEEPSLATE))
                .key('a', CONCRETE.black())
                .key('b', DEEPSLATE)
                .pattern("ab")
                .pattern("ba")
                .result(BAT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/bee", Generator.Range.from(BEES))
                .key('a', HONEY_BOTTLE)
                .key('b', HONEYCOMB)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(BEE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/blaze")
                .key('a', BLAZE_ROD)
                .key('b', NETHER_BRICKS)
                .key('c', FIRE_CHARGE)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("aaa")
                .result(BLAZE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/camel", Generator.Range.from(CAMEL))
                .key('a', CACTUS)
                .key('b', SADDLE)
                .key('c', SAND)
                .pattern("cac")
                .pattern("aba")
                .pattern("cac")
                .result(CAMEL_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/cat", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .key('a', TRIPWIRE)
                .key('b', RecipeGenerator.IngredientType.TAG, _ -> "fishes")
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(CAT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/cave_spider")
                .key('a', COBWEB)
                .key('b', POTION)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(CAVE_SPIDER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/chicken")
                .key('a', FEATHER)
                .key('b', EGG)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(CHICKEN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/cod")
                .key('a', COD)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(COD_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/cow")
                .key('a', LEATHER)
                .key('b', BEEF)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(COW_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/creeper")
                .key('a', GUNPOWDER)
                .key('b', TNT)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(CREEPER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/dolphin")
                .key('a', COOKED_COD)
                .key('b', WATER_BUCKET)
                .key('c', COD)
                .pattern("cac")
                .pattern("aba")
                .pattern("cac")
                .result(DOLPHIN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/donkey")
                .key('a', LEATHER)
                .key('b', CHEST)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(DONKEY_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/drowned", Generator.Range.to(Main.DEEPSLATE.sub(1)))
                .key('a', GOLD_INGOT)
                .key('b', NAUTILUS_SHELL)
                .key('c', FISHING_ROD, TRIDENT)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("aaa")
                .result(DROWNED_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/drowned", Generator.Range.from(Main.DEEPSLATE))
                .key('a', COPPER_INGOT)
                .key('b', NAUTILUS_SHELL)
                .key('c', FISHING_ROD, TRIDENT)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("aaa")
                .result(DROWNED_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/elder_guardian")
                .key('a', SPONGE)
                .key('b', RecipeGenerator.IngredientType.TAG, _ ->  "fishes")
                .key('c', PRISMARINE_SHARD, PRISMARINE_CRYSTALS)
                .pattern("aba")
                .pattern("aca")
                .pattern("aba")
                .result(ELDER_GUARDIAN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/ender_dragon", Generator.Range.from(ARMOR_TRIM))
                .key('a', BEDROCK)
                .key('b', OBSIDIAN)
                .key('c', END_STONE)
                .pattern("bbb")
                .pattern("bcb")
                .pattern("aaa")
                .result(ENDER_DRAGON_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/enderman")
                .key('a', ENDER_PEARL)
                .key('b', CHORUS_FRUIT)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(ENDERMAN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/endermite")
                .key('a', ENDER_PEARL)
                .key('b', LAVA_BUCKET, MAGMA_BLOCK)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(ENDERMITE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/evoker")
                .key('a', TOTEM_OF_UNDYING)
                .key('b', EMERALD)
                .key('c', EMERALD_BLOCK)
                .pattern("cbc")
                .pattern("bab")
                .pattern("cbc")
                .result(EVOKER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/fox", new Generator.Range(VILLAGE_AND_PILLAGE, Main.DEEPSLATE.sub(1)))
                .key('a', SWEET_BERRY_CROP)
                .key('b', EMERALD)
                .key('c', FEATHER)
                .pattern("aaa")
                .pattern("cbc")
                .pattern("aaa")
                .result(FOX_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/fox", Generator.Range.from(Main.DEEPSLATE))
                .key('a', SWEET_BERRY_CROP, GLOW_BERRY_CROP)
                .key('b', EMERALD)
                .key('c', FEATHER)
                .pattern("aaa")
                .pattern("cbc")
                .pattern("aaa")
                .result(FOX_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/frog", Generator.Range.from(STRUCTURE))
                .key('a', OCHRE_FROGLIGHT, PEARLESCENT_FROGLIGHT, VERDANT_FROGLIGHT)
                .key('b', SLIME_BALL)
                .pattern("bbb")
                .pattern("aaa")
                .pattern("bbb")
                .result(FROG_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/ghast")
                .key('a', GHAST_TEAR)
                .key('b', GUNPOWDER)
                .key('c', FIRE_CHARGE)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .result(GHAST_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/glow_squid", Generator.Range.from(Main.DEEPSLATE))
                .key('a', GLOW_INK_SAC)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(GLOW_SQUID_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/goat", new Generator.Range(Main.DEEPSLATE, STRUCTURE.sub(1)))
                .key('b', MILK_BUCKET)
                .key('c', WHEAT)
                .pattern(" c ")
                .pattern("bbb")
                .pattern(" c ")
                .result(GOAT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/goat", Generator.Range.from(STRUCTURE))
                .key('a', GOAT_HORN)
                .key('b', MILK_BUCKET)
                .key('c', WHEAT)
                .pattern("aca")
                .pattern("aba")
                .pattern("aca")
                .result(GOAT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/guardian")
                .key('a', PRISMARINE_CRYSTALS)
                .key('b', PRISMARINE_SHARD)
                .key('c', WATER_BUCKET)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .result(GUARDIAN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/hoglin", Generator.Range.from(NETHER))
                .key('a', LEATHER)
                .key('b', PORKCHOP)
                .pattern("aba")
                .pattern("bab")
                .pattern("aba")
                .result(HOGLIN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/horse")
                .key('a', LEATHER)
                .key('b', SADDLE)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(HORSE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/husk")
                .key('a', ROTTEN_FLESH)
                .key('b', SAND)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .result(HUSK_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/iron_golem", Generator.Range.from(ARMOR_TRIM))
                .key('a', CARVED_PUMPKIN)
                .key('b', IRON_BLOCK)
                .pattern(" a ")
                .pattern("bbb")
                .pattern(" b ")
                .result(IRON_GOLEM_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/llama")
                .key('a', CHEST)
                .key('b', LEATHER)
                .key('c', RecipeGenerator.IngredientType.TAG, _ -> "wool_carpets")
                .pattern("bbb")
                .pattern("cac")
                .pattern("bbb")
                .result(LLAMA_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/magma_cube")
                .key('a', MAGMA_CREAM)
                .key('b', MAGMA_BLOCK)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(MAGMA_CUBE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/mooshroom")
                .key('a', MUSHROOM_STEW)
                .key('b', BEEF)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .result(MOOSHROOM_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/mule")
                .ingredient(HORSE_SPAWN_EGG)
                .ingredient(DONKEY_SPAWN_EGG)
                .result(MULE_SPAWN_EGG, 2);
        generator.shapeless("timo", "spawn_eggs/ocelot")
                .ingredient(CAT_SPAWN_EGG)
                .ingredient(VINE)
                .result(OCELOT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/panda", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .key('a', BAMBOO)
                .key('b', SLIME_BALL)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PANDA_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/parrot")
                .key('a', FEATHER)
                .key('b', DYE.red())
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PARROT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/phantom")
                .key('a', PHANTOM_MEMBRANE)
                .pattern("aaa")
                .pattern("aaa")
                .pattern("aaa")
                .result(PHANTOM_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/pig")
                .key('a', COOKED_PORKCHOP)
                .key('b', PORKCHOP)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .result(PIG_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/piglin_brute", Generator.Range.from(DIMENSIONS))
                .ingredient(PIGLIN_SPAWN_EGG)
                .ingredient(GOLDEN_AXE)
                .result(PIGLIN_BRUTE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/piglin", Generator.Range.from(NETHER))
                .key('a', GOLD_INGOT)
                .key('b', GOLDEN_SWORD, CROSSBOW)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PIGLIN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/pillager", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .key('a', ARROW)
                .key('b', CROSSBOW)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PILLAGER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/polar_bear")
                .key('a', SNOWBALL)
                .key('b', COOKED_COD)
                .pattern("aba")
                .pattern("aba")
                .pattern("aba")
                .result(POLAR_BEAR_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/pufferfish")
                .key('a', PUFFERFISH)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(PUFFERFISH_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/rabbit")
                .key('a', RABBIT)
                .key('b', RABBIT_HIDE)
                .key('c', RABBIT_FOOT)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .result(RABBIT_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/ravager", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .key('a', SADDLE)
                .key('b', EMERALD)
                .pattern("aaa")
                .pattern("bbb")
                .pattern("aaa")
                .result(RAVAGER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/salmon")
                .key('a', SALMON)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SALMON_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/sheep")
                .key('a', RecipeGenerator.IngredientType.TAG, _ -> "wool")
                .key('b', MUTTON)
                .pattern("aaa")
                .pattern("aba")
                .pattern("bbb")
                .result(SHEEP_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/shulker")
                .ingredient(SHULKER_SHELL)
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "skulls")
                .result(SHULKER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/silverfish")
                .key('a', CRACKED_STONE_BRICKS)
                .key('b', SPAWNER)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SILVERFISH_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/skeleton_horse")
                .ingredient(SKELETON_SPAWN_EGG)
                .ingredient(HORSE_SPAWN_EGG)
                .result(SKELETON_HORSE_SPAWN_EGG, 2);
        generator.shaped("timo", "spawn_eggs/skeleton")
                .key('a', BONE)
                .key('b', ARROW)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SKELETON_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/slime")
                .key('a', SLIME_BALL)
                .key('b', SLIME_BLOCK)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SLIME_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/sniffer", Generator.Range.from(SNIFFER))
                .key('a', MOSS_BLOCK)
                .key('b', SNIFFER_EGG)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SNIFFER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/snow_golem", Generator.Range.from(ARMOR_TRIM))
                .key('a', CARVED_PUMPKIN)
                .key('b', SNOW_BLOCK)
                .pattern("a")
                .pattern("b")
                .pattern("b")
                .result(SNOW_GOLEM_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/spider")
                .key('a', TRIPWIRE)
                .key('b', SPIDER_EYE)
                .pattern("aaa")
                .pattern("bab")
                .pattern("aaa")
                .result(SPIDER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/squid")
                .key('a', INK_SAC)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SQUID_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/stray", Generator.Range.to(Main.DEEPSLATE.sub(1)))
                .ingredient(SKELETON_SPAWN_EGG)
                .ingredient(SNOW_BLOCK)
                .result(STRAY_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/stray", Generator.Range.from(Main.DEEPSLATE))
                .ingredient(SKELETON_SPAWN_EGG)
                .ingredient(POWDER_SNOW)
                .result(STRAY_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/strider", Generator.Range.from(NETHER))
                .key('a', TRIPWIRE)
                .key('b', SADDLE)
                .key('c', LAVA_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("ccc")
                .result(STRIDER_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/tadpole", Generator.Range.from(STRUCTURE))
                .ingredient(FROG_SPAWN_EGG)
                .ingredient(SLIME_BALL)
                .ingredient(SLIME_BALL)
                .result(TADPOLE_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/trader_llama", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(LLAMA_SPAWN_EGG)
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "wool_carpets")
                .result(TRADER_LLAMA_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/tropcial_fish")
                .key('a', TROPICAL_FISH)
                .key('b', WATER_BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(TROPICAL_FISH_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/turtle")
                .key('a', SEAGRASS)
                .key('b', BOWL)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(TURTLE_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/vex")
                .ingredient(EVOKER_SPAWN_EGG)
                .result(VEX_SPAWN_EGG, 3);
        generator.shaped("timo", "spawn_eggs/villager")
                .key('a', EMERALD)
                .key('b', EMERALD_BLOCK)
                .pattern("aaa")
                .pattern("bab")
                .pattern("aaa")
                .result(VILLAGER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/vindicator")
                .key('a', EMERALD)
                .key('b', IRON_AXE)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(VINDICATOR_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/wandering_trader", Generator.Range.from(VILLAGE_AND_PILLAGE))
                .ingredient(VILLAGER_SPAWN_EGG)
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "wool_carpets")
                .result(WANDERING_TRADER_SPAWN_EGG, 2);
        generator.shaped("timo", "spawn_eggs/warden", Generator.Range.from(STRUCTURE))
                .key('a', SCULK)
                .key('b', SCULK_SHRIEKER)
                .key('c', SCULK_CATALYST)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aca")
                .result(WARDEN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/witch")
                .key('a', SPLASH_POTION)
                .pattern("aaa")
                .pattern("aaa")
                .pattern("aaa")
                .result(WITCH_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/wither_skeleton")
                .key('a', COAL)
                .key('b', STONE_SWORD)
                .key('c', BONE)
                .pattern("cac")
                .pattern("aba")
                .pattern("cac")
                .result(WITHER_SKELETON_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/wither", Generator.Range.from(ARMOR_TRIM))
                .key('a', WITHER_SKELETON_SKULL)
                .key('b', SOUL_SAND, SOUL_SOIL)
                .pattern("aaa")
                .pattern("bbb")
                .pattern(" b ")
                .result(WITHER_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/wolf")
                .key('a', RecipeGenerator.IngredientType.TAG, _ -> "wolf_food")
                .key('b', BONE)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(WOLF_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zoglin", Generator.Range.from(NETHER))
                .ingredient(HOGLIN_SPAWN_EGG)
                .result(ZOGLIN_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zombie_horse")
                .ingredient(ZOMBIE_SPAWN_EGG)
                .ingredient(HORSE_SPAWN_EGG)
                .result(ZOMBIE_HORSE_SPAWN_EGG, 2);
        generator.shapeless("timo", "spawn_eggs/zombie_villager")
                .ingredient(ZOMBIE_SPAWN_EGG)
                .ingredient(VILLAGER_SPAWN_EGG)
                .result(ZOMBIE_VILLAGER_SPAWN_EGG, 2);
        generator.shaped("timo", "spawn_eggs/zombie")
                .key('a', ROTTEN_FLESH)
                .key('b', CARROT_CROP, POTATO_CROP, IRON_INGOT)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(ZOMBIE_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zombified_piglin", Generator.Range.to(NETHER.sub(1)))
                .ingredient(GOLD_BLOCK, ZOMBIE_SPAWN_EGG)
                .result(ZOMBIFIED_PIGLIN_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zombified_piglin", new Generator.Range(NETHER, DIMENSIONS.sub(1)))
                .ingredient(PIGLIN_SPAWN_EGG, ZOMBIE_SPAWN_EGG)
                .result(ZOMBIFIED_PIGLIN_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zombified_piglin", Generator.Range.from(DIMENSIONS))
                .ingredient(PIGLIN_SPAWN_EGG, PIGLIN_BRUTE_SPAWN_EGG)
                .result(ZOMBIFIED_PIGLIN_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/armadillo", Generator.Range.from(ARMADILLO))
                .key('a', ARMADILLO_SCUTE)
                .key('b', BRUSH)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(ARMADILLO_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/bogged", Generator.Range.from(BOGGED))
                .key('a', VINE)
                .key('b', RED_MUSHROOM)
                .key('c', TIPPED_ARROW)
                .key('d', BONE)
                .pattern("dad")
                .pattern("bcb")
                .pattern("dad")
                .result(BOGGED_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/breeze", new Generator.Range(BREEZE, BREEZE_ROD.sub(1)))
                .key('a', WIND_CHARGE)
                .key('b', COPPER_BLOCK.weathering().unaffected(), COPPER_BLOCK.waxed().unaffected())
                .key('c', WIND_CHARGE)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("aaa")
                .result(BREEZE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/breeze", Generator.Range.from(BREEZE_ROD))
                .key('a', Items.BREEZE_ROD)
                .key('b', COPPER_BLOCK.weathering().unaffected(), COPPER_BLOCK.waxed().unaffected())
                .key('c', WIND_CHARGE)
                .pattern("aaa")
                .pattern("bcb")
                .pattern("aaa")
                .result(BREEZE_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/creaking", Generator.Range.from(PALE_OAK))
                .key('a', CREAKING_HEART)
                .key('b', PALE_OAK_LOG)
                .pattern("bbb")
                .pattern("bab")
                .pattern("bbb")
                .result(CREAKING_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/happy_ghast", Generator.Range.from(HAPPY_GHAST))
                .ingredient(DRIED_GHAST)
                .ingredient(WATER_BUCKET)
                .result(HAPPY_GHAST_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/nautilus", Generator.Range.from(SPEAR))
                .key('a', NAUTILUS_SHELL)
                .key('b', HEART_OF_THE_SEA)
                .key('c', WATER_BUCKET)
                .pattern("aaa")
                .pattern("cba")
                .pattern("aaa")
                .result(NAUTILUS_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/zombie_nautilus", Generator.Range.from(SPEAR))
                .ingredient(NAUTILUS_SPAWN_EGG)
                .ingredient(ZOMBIE_SPAWN_EGG)
                .result(ZOMBIE_NAUTILUS_SPAWN_EGG, 2);
        generator.shaped("timo", "spawn_eggs/parched", Generator.Range.from(PARCHED))
                .key('a', SKELETON_SPAWN_EGG)
                .key('b', TIPPED_ARROW)
                .pattern("aaa")
                .pattern("aba")
                .pattern("a a")
                .result(PARCHED_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/camel_husk", Generator.Range.from(PARCHED))
                .ingredient(HUSK_SPAWN_EGG)
                .ingredient(CAMEL_SPAWN_EGG)
                .result(CAMEL_HUSK_SPAWN_EGG, 2);
        generator.shaped("timo", "spawn_eggs/copper_golem", Generator.Range.from(SHELF))
                .key('a', CARVED_PUMPKIN)
                .key('b', list -> list.addAll(COPPER_BLOCK.list()))
                .pattern("a")
                .pattern("b")
                .result(COPPER_GOLEM_SPAWN_EGG);
        generator.shaped("timo", "spawn_eggs/sulfur_cube", Generator.Range.from(SULFUR))
                .key('a', Items.SULFUR)
                .key('b', BUCKET)
                .pattern("aaa")
                .pattern("aba")
                .pattern("aaa")
                .result(SULFUR_CUBE_SPAWN_EGG);
        generator.shapeless("timo", "spawn_eggs/frostbite", Generator.Range.from(FROSTBITE))
                .ingredient(ZOMBIE_SPAWN_EGG)
                .ingredient(POWDER_SNOW)
                .result(FROSTBITE_SPAWN_EGG);
    }

    private static void generateWoodcutterWoodType(Generator generator, Generator.Range versions, VersionId plank, @Nullable Items.VersionId sapling, VersionId log,
                                                   VersionId hangingSign, VersionId sign, VersionId door, VersionId fence, VersionId fenceGate, VersionId slab, VersionId stairs, VersionId trapdoor,
                                                   VersionId shelf) {
        generator.stonecutting("timo", "woodcutter/" + plank.id(generator.minVersion()), versions)
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "planks")
                .result(plank);
        if (sapling != null)
            generator.stonecutting("timo", "woodcutter/" + sapling.id(generator.minVersion()), versions)
                    .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "saplings")
                    .result(sapling);
        generator.stonecutting("timo", "woodcutter/" + log.id(generator.minVersion()), versions)
                .ingredient(RecipeGenerator.IngredientType.TAG, _ -> "logs")
                .result(log);
        generator.stonecutting("timo", "woodcutter/" + hangingSign.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(hangingSign);
        generator.stonecutting("timo", "woodcutter/" + sign.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(sign, 3);
        generator.stonecutting("timo", "woodcutter/" + door.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(door);
        generator.stonecutting("timo", "woodcutter/" + fence.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(fence, 6);
        generator.stonecutting("timo", "woodcutter/" + fenceGate.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(fenceGate);
        generator.stonecutting("timo", "woodcutter/" + slab.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(slab, 2);
        generator.stonecutting("timo", "woodcutter/" + stairs.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(stairs);
        generator.stonecutting("timo", "woodcutter/" + trapdoor.id(generator.minVersion()), versions)
                .ingredient(plank)
                .result(trapdoor);
        generator.stonecutting("timo", "woodcutter/" + shelf.id(SHELF), Generator.Range.intersection(versions, Generator.Range.from(SHELF)))
                .ingredient(plank)
                .result(shelf);
    }

    private static void generateMaterialUnpack(Generator generator, VersionId base,
                                               VersionId helmet, VersionId chestplate, VersionId leggings, VersionId boots, @Nullable Items.VersionId sword, @Nullable Items.VersionId axe,
                                               @Nullable Items.VersionId pickaxe, @Nullable Items.VersionId shovel, @Nullable Items.VersionId hoe, @Nullable Items.VersionId spear,
                                               @Nullable Items.VersionId horseArmor) {
        generator.shapeless("timo", "unpack/" + boots.id(generator.minVersion()))
                .ingredient(boots)
                .result(base, 4);
        generator.shapeless("timo", "unpack/" + leggings.id(generator.minVersion()))
                .ingredient(leggings)
                .result(base, 7);
        generator.shapeless("timo", "unpack/" + chestplate.id(generator.minVersion()))
                .ingredient(chestplate)
                .result(base, 8);
        generator.shapeless("timo", "unpack/" + helmet.id(generator.minVersion()))
                .ingredient(helmet)
                .result(base, 5);
        if (sword != null)
            generator.shapeless("timo", "unpack/" + sword.id(generator.minVersion()))
                    .ingredient(sword, hoe)
                    .result(base, 2);
        if (axe != null)
            generator.shapeless("timo", "unpack/" + axe.id(generator.minVersion()))
                    .ingredient(pickaxe, axe)
                    .result(base, 3);
        if (shovel != null)
            generator.shapeless("timo", "unpack/" + shovel.id(generator.minVersion()))
                    .ingredient(shovel)
                    .result(base);
        if (spear != null)
            generator.shapeless("timo", "unpack/" + spear.id(SPEAR), Generator.Range.from(SPEAR))
                    .ingredient(spear)
                    .result(base);
        if (horseArmor != null)
            generator.shapeless("timo", "unpack/" + horseArmor.id(generator.minVersion()))
                    .ingredient(horseArmor)
                    .result(base, 6);
    }
}
