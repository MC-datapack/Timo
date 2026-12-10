package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.OptionalBoolean;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;
import static github.mcdatapack.minecraft.Main.SULFUR;

public class LootTables {
    public static void generateChestLootTables(Generator generator) {
        generator.lootTable("patrick", "chests/cherry_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOODEN_HOE, OptionalInt.of(50), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STONE_HOE, OptionalInt.of(25), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_HOE, OptionalInt.of(12), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HOE, OptionalInt.of(8), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_HOE, OptionalInt.of(5), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 4),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CARROT_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTATO_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WHEAT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BEETROOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_SAPLING, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PINK_PETALS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PINK_TULIP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.of(50), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.of(50), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("patrick", "chests/pillage_ship", Generator.Range.to(36))
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POPPY, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(0, 2), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(3, 5), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARROW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CROSSBOW, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("patrick", "chests/pillage_ship", Generator.Range.from(37))
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POPPY, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(0, 2), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(3, 5), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARROW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CROSSBOW, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OMINOUS_BOTTLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetOminousBottleAmplifier(new Generator.UniformNumber<>(0, 4)))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("patrick", "chests/redstone_chamber_secret")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("patrick", "chests/redstone_chamber")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COMPARATOR, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REPEATER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_DUST, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SLIME_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HONEY_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PISTON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STICKY_PISTON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_TORCH, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEVER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.TagLootEntry(
                                _ -> "buttons", true, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OBSERVER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_LAMP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SMOOTH_STONE_SLAB, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLASS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                QUARTZ, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.0001f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.ConstantNumber<>(16), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("patrick", "chests/village_ship")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SALMON_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COD_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_GOLEM_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHARCOAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_COD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_SALMON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/abandoned_mineshaft")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CAVE_SPIDER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_RABBIT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_BERRY_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COBBLESTONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 18), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.0625f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TORCH, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 18), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SOUL_TORCH, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MINECART, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHEST_MINECART, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HOPPER_MINECART, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TNT_MINECART, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FURNACE_MINECART, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                RAIL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 25), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POWERED_RAIL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 25), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ACTIVATOR_RAIL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 25), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DETECTOR_RAIL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 25), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/ancient_city_ice_box")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.of(
                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.0625f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CARROT_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BAKED_POTATO, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SUSPICIOUS_STEW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false),
                                        new Generator.LootTableGenerator.SetStewEffect(List.of(
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "haste", new Generator.ConstantNumber<>(20)),
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "darkness", new Generator.ConstantNumber<>(20))
                                        )))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_CARROT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ICE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/ancient_city")
                .type(Generator.LootTableGenerator.LootContext.BLOCK)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SCULK_CATALYST, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SCULK_SENSOR, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SCULK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.UniformNumber<>(15, 45), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                AMETHYST_SHARD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_BERRY_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_WARD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_OTHERSIDE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_CAT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_13, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DISC_FRAGMENT_5, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARD_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARD_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.03f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/bastion_bridge")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CROSSBOW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.5f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_BRUTE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_SCRAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANCIENT_DEBRIS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_UPGRADE_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LODESTONE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/bastion_hoglin_stable")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_PORKCHOP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HOGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_BRUTE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_SCRAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANCIENT_DEBRIS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SOUL_SAND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRYING_OBSIDIAN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OBSIDIAN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.5f, 1f), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.5f, 1f), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_UPGRADE_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/bastion_other")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_BRUTE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BONE_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SOUL_LANTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LANTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHAIN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.0725f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_CARROT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_PORKCHOP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_UPGRADE_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANCIENT_DEBRIS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/bastion_treasure")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAGMA_CUBE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_BRUTE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SOUL_LANTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LANTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHAIN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BONE_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_CARROT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_PORKCHOP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.05f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_SCRAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.4f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANCIENT_DEBRIS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PIGLIN_BANNER_PATTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERITE_UPGRADE_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/buried_treasure")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(0, 1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NAUTILUS_SHELL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HEART_OF_THE_SEA, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.of(20), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 5),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 3),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_COD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_SALMON, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTION, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetPotion(_ -> "long_water_breathing"))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTION, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetPotion(_ -> "water_breathing"))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/desert_pyramid")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 19), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.7f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GUNPOWDER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 19), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SAND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(3, 24), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPIDER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HUSK_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.295f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.455f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.455f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 16), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 16), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.7f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COPPER_BLOCK.weathering().unaffected(), OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.55f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/end_city_treasure")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENDER_PEARL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 20), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENDERMITE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENDERMAN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHORUS_FRUIT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHULKER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHULKER_SHELL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HORSE_ARMOR, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HOE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/igloo_chest")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.45f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_BEEF, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(COOKED_RABBIT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/jungle_temple_dispenser")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FIRE_CHARGE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LINGERING_POTION, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false),
                                        new Generator.LootTableGenerator.SetPotion(_ -> "strong_harming"))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/jungle_temple")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PARROT_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PANDA_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OCELOT_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MOSS_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                JUNGLE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 11), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                JUNGLE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MOSSY_COBBLESTONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 13), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 7), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.4f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 11), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BAMBOO, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 9), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WILD_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.9f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/nether_bridge")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.7f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.85f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WITHER_SKELETON_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BLAZE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.5f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                                        new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_CARROT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHIELD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.5f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTION, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetPotion(_ -> "long_fire_resistance"))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.96f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_STEM, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRIMSON_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WARPED_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BLAZE_POWDER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.35f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHER_BRICKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 11), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OBSIDIAN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                RIB_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/pillager_outpost")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PILLAGER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARROW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CROSSBOW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 21), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOAT_HORN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetInstrument(_ -> "#minecraft:goat_horns"))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/ruined_portal")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHERRACK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHER_QUARTZ_ORE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                RAW_GOLD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                RAW_GOLD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NETHER_GOLD_ORE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BELL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ZOGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.05f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ZOMBIFIED_PIGLIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FIRE_CHARGE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLINT_AND_STEEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLINT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.05f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_CARROT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_HORSE_ARMOR, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_HOE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OBSIDIAN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CRYING_OBSIDIAN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/shipwreck_map")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COMPASS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PAPER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 64), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.ExplorationMap(_ -> "on_treasure_maps", Generator.LootTableGenerator.ExplorationMap.Decoration.RED_X,
                                                OptionalInt.of(1), OptionalInt.empty(), OptionalBoolean.of(false)),
                                        new Generator.LootTableGenerator.SetTranslatedName(_ -> "filled_map.buried_treasure"))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAST_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/shipwreck_supply")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPONGE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BUCKET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PAPER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GUNPOWDER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CARROT_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTATO_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MOSS_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BAMBOO, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SUSPICIOUS_STEW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetStewEffect(List.of(
                                        new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "saturation", new Generator.ConstantNumber<>(20)),
                                        new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "water_breathing", new Generator.ConstantNumber<>(20)),
                                        new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "absorption", new Generator.ConstantNumber<>(20)),
                                        new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "regeneration", new Generator.ConstantNumber<>(20))
                                )))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_COD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_SALMON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 27), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BAMBOO_RAFT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 24), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/shipwreck_treasure")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DOLPHIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIDENT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANVIL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTING_TABLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.025f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LAPIS_LAZULI, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EXPERIENCE_BOTTLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 32), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 14), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 20), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAST_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/simple_dungeon")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COCOA_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BUCKET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 32), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COBBLESTONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(2, 15), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STONE_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f))),
                                        new Generator.LootTableGenerator.EnchantRandomly(true,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.05f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 7), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 20), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CREEPER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SKELETON_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ZOMBIE_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/spawn_bonus_chest")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STONE_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STONE_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(3),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                APPLE, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_SALMON, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 8),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BIRCH_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                JUNGLE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ACACIA_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MANGROVE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 12), true))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/stronghold_corridor")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                END_PORTAL_FRAME, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.03125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                END_STONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CARVED_PUMPKIN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 3),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 3),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENDER_PEARL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENDER_EYE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EYE_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/stronghold_crossing")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CARVED_PUMPKIN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EXPERIENCE_BOTTLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_DUST, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/stronghold_library")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EXPERIENCE_BOTTLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FIREWORK_ROCKET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PAPER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOKSHELF, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COMPASS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 20), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.UniformNumber<>(1, 4),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.UniformNumber<>(24, 36), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EYE_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/underwater_ruin_big")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.4f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ELDER_GUARDIAN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GUARDIAN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DROWNED_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_SQUID_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SQUID_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DOLPHIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TROPICAL_FISH_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COD_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SALMON_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIDENT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.ExplorationMap(_ -> "on_treasure_maps",
                                        Generator.LootTableGenerator.ExplorationMap.Decoration.RED_X, OptionalInt.of(1),
                                        OptionalInt.empty(), OptionalBoolean.of(false)))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/underwater_ruin_small")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ELDER_GUARDIAN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GUARDIAN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DROWNED_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_SQUID_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SQUID_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DOLPHIN_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TROPICAL_FISH_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COD_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SALMON_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIDENT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.ExplorationMap(_ -> "on_treasure_maps",
                                        Generator.LootTableGenerator.ExplorationMap.Decoration.RED_X, OptionalInt.of(1),
                                        OptionalInt.empty(), OptionalBoolean.of(false)))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/woodland_mansion")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_HOE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EVOKER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                VINDICATOR_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CROSSBOW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.7f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.3f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 7), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 9), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.64f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 11), false,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.8f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.7f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHAINMAIL_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.4f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_13, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_CAT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ENCHANTED_GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TOTEM_OF_UNDYING, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.2f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_AXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false,
                                                new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.4f))),
                                        new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(24), true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.6f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                VEX_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_armorer")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARMOR_STAND, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_butcher")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SMOKER, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHICKEN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_CHICKEN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BEEF, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_BEEF, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUTTON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_MUTTON, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PORKCHOP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_PORKCHOP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_cartographer")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DARK_OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COMPASS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PAPER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MAP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_desert_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BRAIN_CORAL_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BUBBLE_CORAL_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FIRE_CORAL_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HORN_CORAL_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TUBE_CORAL_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WHEAT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.95f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SAND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CACTUS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DEAD_BUSH, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_fisher")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "minecraft:gameplay/fishing", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHARCOAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CAMPFIRE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WATER_BUCKET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BARREL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_fletcher")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BIRCH_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BIRCH_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLINT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true,
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARROW, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.875f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "minecraft:gameplay/hero_of_the_village/fletcher_gift", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_mason")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POLISHED_ANDESITE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POLISHED_DIORITE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POLISHED_GRANITE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLOWER_POT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BRICK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_plains_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTATO_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_savanna_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WHEAT_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ACACIA_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ACACIA_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TALL_GRASS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_shepherd")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHEEP_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.03f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLOWER_BANNER_PATTERN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHEARS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WHEAT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 12), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(2),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.white(), OptionalInt.of(6), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.black(), OptionalInt.of(3), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.gray(), OptionalInt.of(2), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.brown(), OptionalInt.of(2), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.lightGray(), OptionalInt.of(2), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WOOL.pink(), OptionalInt.of(1), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_snowy_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FURNACE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BLAST_FURNACE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SMOKER, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHARCOAL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOW_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNOWBALL, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ICE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PACKED_ICE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BLUE_ICE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_taiga_house")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.1f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SWEET_BERRY_CROP, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PUMPKIN_PIE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_SIGN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_PLANKS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 16), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LARGE_FERN, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_tannery")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SADDLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COW_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 3), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.03f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_HORSE_ARMOR, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_temple")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EXPERIENCE_BOTTLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOWSTONE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LAPIS_LAZULI, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REDSTONE_DUST, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_toolsmith")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 4), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.25f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_SHOVEL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
        generator.lootTable("minecraft", "chests/village/village_weaponsmith")
                .type(Generator.LootTableGenerator.LootContext.CHEST)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHIPPED_ANVIL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.125f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SADDLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.45f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLDEN_HORSE_ARMOR, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.35f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 6), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GOLD_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_INGOT, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.75f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                APPLE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.775f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_PICKAXE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_SWORD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_HELMET, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_CHESTPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_LEGGINGS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                IRON_BOOTS, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 2), false))),
                                Optional.of(new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f)))
                        )
                ));
    }

    public static void generateArchaeologyLootTables(Generator generator) {
        generator.lootTable("minecraft", "archaeology/desert_pyramid")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARCHER_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MINER_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PRIZE_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SKULL_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TNT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SKELETON_SKULL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CREEPER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ZOMBIE_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                VILLAGER_SPAWN_EGG, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "archaeology/desert_well")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ARMS_UP_POTTERY_SHERD, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BREWER_POTTERY_SHERD, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BLOCK, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ZOMBIE_HORSE_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SKELETON_HORSE_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SUSPICIOUS_STEW, OptionalInt.of(1), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetStewEffect(
                                        List.of(
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "night_vision",
                                                        new Generator.UniformNumber<>(7, 10)),
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "jump_boost",
                                                        new Generator.UniformNumber<>(7, 10)),
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "saturation",
                                                        new Generator.UniformNumber<>(7, 10)),
                                                new Generator.LootTableGenerator.SetStewEffect.EffectInstance(_ -> "regeneration",
                                                        new Generator.UniformNumber<>(7, 10))
                                        )
                                ))), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "archaeology/ocean_ruin_cold")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BLADE_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EXPLORER_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MOURNER_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLENTY_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIDENT, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SQUID_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SALMON_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GUARDIAN_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_SQUID_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DROWNED_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "archaeology/ocean_ruin_warm")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.of(2), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ANGLER_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHELTER_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNORT_POTTERY_SHERD, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SNIFFER_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TORCHFLOWER_CROP, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PITCHER_CROP, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DOLPHIN_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ELDER_GUARDIAN_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COD_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TROPICAL_FISH_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PUFFERFISH_SPAWN_EGG, OptionalInt.of(1), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "archaeology/trail_ruins_common")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHIPPED_ANVIL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SMITHING_TABLE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TERRACOTTA, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DECORATED_POT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_SIGN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_SIGN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WHEAT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BRICK, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.ConstantNumber<>(2), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_HANGING_SIGN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_HANGING_SIGN, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COAL, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FLOWER_POT, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "archaeology/trail_ruins_rare")
                .type(Generator.LootTableGenerator.LootContext.ARCHAEOLOGY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                EMERALD_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BLOCK, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BURN_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DANGER_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FRIEND_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HEART_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HEARTBREAK_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HOWL_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHEAF_POTTERY_SHERD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HOST_ARMOR_TRIM_SMITHING_TEMPLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                MUSIC_DISC_RELIC, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
    }

    public static void generateBlockLootTables(Generator generator) {
        generator.lootTable("minecraft", "blocks/player_head", Generator.Range.from(33))
                .type(Generator.LootTableGenerator.LootContext.BLOCK)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CopyBlockEntityComponents())),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "blocks/reinforced_deepslate")
                .type(Generator.LootTableGenerator.LootContext.BLOCK)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.MatchTool(
                                        new Generator.ItemPredicate()
                                                .enchantments(
                                                        Map.of(
                                                                _ -> "silk_touch", new Generator.UniformNumber<>(Optional.of(1), Optional.empty())
                                                        )
                                                )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                REINFORCED_DEEPSLATE, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "blocks/spawner")
                .type(Generator.LootTableGenerator.LootContext.BLOCK)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.MatchTool(
                                        new Generator.ItemPredicate()
                                                .enchantments(
                                                        Map.of(
                                                                _ -> "silk_touch", new Generator.UniformNumber<>(Optional.of(1), Optional.empty())
                                                        )
                                                )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPAWNER, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
    }

    public static void generateGameplayLootTables(Generator generator) {
        generator.lootTable("minecraft", "gameplay/fishing")
                .type(Generator.LootTableGenerator.LootContext.FISHING)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "gameplay/fishing/junk", OptionalInt.of(30), OptionalInt.of(-2), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "gameplay/fishing/treasure", OptionalInt.of(20), OptionalInt.of(2), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "gameplay/fishing/fish", OptionalInt.of(50), OptionalInt.of(0), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "gameplay/fishing/fish")
                .type(Generator.LootTableGenerator.LootContext.FISHING)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SALMON, OptionalInt.of(40), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TROPICAL_FISH, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PUFFERFISH, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_SALMON, OptionalInt.of(25), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                COOKED_COD, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "gameplay/fishing/junk")
                .type(Generator.LootTableGenerator.LootContext.FISHING)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LILY_PAD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER_BOOTS, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.UniformNumber<>(1, 30), false),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 0.9f), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                LEATHER, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BONE, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                POTION, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetPotion(_ -> "long_water_breathing"))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIPWIRE, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 1f), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOWL, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                STICK, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                INK_SAC, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 64), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIPWIRE_HOOK, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 5), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                OAK_LOG, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 64), false))),
                                Optional.of(new Generator.LootTableGenerator.LocationCheck(OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                        new Generator.LocationPredicate()
                                                .biome(_ -> "forest")
                                ))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BIRCH_LOG, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 64), false))),
                                Optional.of(new Generator.LootTableGenerator.LocationCheck(OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                        new Generator.LocationPredicate()
                                                .biome(_ -> "birch_forest")
                                ))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SPRUCE_LOG, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 64), false))),
                                Optional.of(new Generator.LootTableGenerator.LocationCheck(OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                        new Generator.LocationPredicate()
                                                .biome(_ -> "taiga")
                                ))
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                CHERRY_LOG, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(4, 64), false))),
                                Optional.of(new Generator.LootTableGenerator.LocationCheck(OptionalInt.empty(), OptionalInt.empty(), OptionalInt.empty(),
                                        new Generator.LocationPredicate()
                                                .biome(_ -> "cherry_grove")
                                ))
                        )
                ));
        generator.lootTable("minecraft", "gameplay/fishing/treasure")
                .type(Generator.LootTableGenerator.LootContext.FISHING)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NAME_TAG, OptionalInt.of(15), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 10), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SADDLE, OptionalInt.of(15), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOW, OptionalInt.of(15), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.9f, 1f), false),
                                        new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                FISHING_ROD, OptionalInt.of(10), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0.9f, 1f), false),
                                        new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                BOOK, OptionalInt.of(15), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.ConstantNumber<>(30), true),
                                        new Generator.LootTableGenerator.EnchantRandomly(true))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                NAUTILUS_SHELL, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(1, 8), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DIAMOND_BOOTS, OptionalInt.of(5), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.EnchantWithLevels(new Generator.UniformNumber<>(15, 45), true),
                                        new Generator.LootTableGenerator.SetDamage(new Generator.UniformNumber<>(0f, 0.01f), false))),
                                Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                HEART_OF_THE_SEA, OptionalInt.of(5), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TOTEM_OF_UNDYING, OptionalInt.of(5), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                TRIDENT, OptionalInt.of(5), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DROWNED_SPAWN_EGG, OptionalInt.of(5), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                GLOW_SQUID_SPAWN_EGG, OptionalInt.of(6), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                SQUID_SPAWN_EGG, OptionalInt.of(4), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
    }

    public static void generateEntityLootTables(Generator generator) {
        generator.lootTable("vanilla", "entities/allay")
                .copyFrom(getCopyLoot("allay", 15));
        generator.lootTable("vanilla", "entities/armadillo", Generator.Range.from(ARMADILLO))
                .copyFrom(getCopyLoot("allay", ARMADILLO));
        generator.lootTable("vanilla", "entities/axolotl")
                .copyFrom(getCopyLoot("axolotl", 15));
        generator.lootTable("vanilla", "entities/bat")
                .copyFrom(getCopyLoot("bat", 15));
        generator.lootTable("vanilla", "entities/bee")
                .copyFrom(getCopyLoot("bee", 15));
        generator.lootTable("vanilla", "entities/blaze")
                .copyFrom(getCopyLoot("blaze", 15));
        generator.lootTable("vanilla", "entities/bogged", Generator.Range.from(BOGGED))
                .copyFrom(getCopyLoot("allay", BOGGED));
        generator.lootTable("vanilla", "entities/breeze", Generator.Range.from(BREEZE))
                .copyFrom(getCopyLoot("breeze", BREEZE));
        generator.lootTable("vanilla", "entities/camel")
                .copyFrom(getCopyLoot("camel", 15));
        generator.lootTable("vanilla", "entities/camel_husk", Generator.Range.from(PARCHED))
                .copyFrom(getCopyLoot("allay", PARCHED));
        generator.lootTable("vanilla", "entities/cat")
                .copyFrom(getCopyLoot("cat", 15));
        generator.lootTable("vanilla", "entities/cave_spider")
                .copyFrom(getCopyLoot("cave_spider", 15));
        generator.lootTable("vanilla", "entities/chicken")
                .copyFrom(getCopyLoot("chicken", 15));
        generator.lootTable("vanilla", "entities/cod")
                .copyFrom(getCopyLoot("cod", 15));
        generator.lootTable("vanilla", "entities/copper_golem", Generator.Range.from(SHELF))
                .copyFrom(getCopyLoot("copper_golem", SHELF));
        generator.lootTable("vanilla", "entities/cow")
                .copyFrom(getCopyLoot("cow", 15));
        generator.lootTable("vanilla", "entities/creeper")
                .copyFrom(getCopyLoot("creeper", 15));
        generator.lootTable("vanilla", "entities/dolphin")
                .copyFrom(getCopyLoot("dolphin", 15));
        generator.lootTable("vanilla", "entities/donkey")
                .copyFrom(getCopyLoot("donkey", 15));
        generator.lootTable("vanilla", "entities/drowned")
                .copyFrom(getCopyLoot("drowned", 15));
        generator.lootTable("vanilla", "entities/elder_guardian")
                .copyFrom(getCopyLoot("elder_guardian", 15));
        generator.lootTable("vanilla", "entities/enderman")
                .copyFrom(getCopyLoot("enderman", 15));
        generator.lootTable("vanilla", "entities/endermite")
                .copyFrom(getCopyLoot("endermite", 15));
        generator.lootTable("vanilla", "entities/evoker")
                .copyFrom(getCopyLoot("evoker", 15));
        generator.lootTable("vanilla", "entities/fox")
                .copyFrom(getCopyLoot("fox", 15));
        generator.lootTable("vanilla", "entities/frog")
                .copyFrom(getCopyLoot("frog", 15));
        generator.lootTable("vanilla", "entities/frostbite", Generator.Range.from(FROSTBITE))
                .copyFrom(getCopyLoot("frostbite", FROSTBITE));
        generator.lootTable("vanilla", "entities/ghast")
                .copyFrom(getCopyLoot("ghast", 15));
        generator.lootTable("vanilla", "entities/glow_squid")
                .copyFrom(getCopyLoot("glow_squid", 15));
        generator.lootTable("vanilla", "entities/goat")
                .copyFrom(getCopyLoot("goat", 15));
        generator.lootTable("vanilla", "entities/guardian")
                .copyFrom(getCopyLoot("guardian", 15));
        generator.lootTable("vanilla", "entities/happy_ghast", Generator.Range.from(HAPPY_GHAST))
                .copyFrom(getCopyLoot("happy_ghast", HAPPY_GHAST));
        generator.lootTable("vanilla", "entities/hoglin")
                .copyFrom(getCopyLoot("hoglin", 15));
        generator.lootTable("vanilla", "entities/horse")
                .copyFrom(getCopyLoot("horse", 15));
        generator.lootTable("vanilla", "entities/husk")
                .copyFrom(getCopyLoot("husk", 15));
        generator.lootTable("vanilla", "entities/illusioner")
                .copyFrom(getCopyLoot("illusioner", 15));
        generator.lootTable("vanilla", "entities/iron_golem")
                .copyFrom(getCopyLoot("iron_golem", 15));
        generator.lootTable("vanilla", "entities/llama")
                .copyFrom(getCopyLoot("llama", 15));
        generator.lootTable("vanilla", "entities/magma_cube")
                .copyFrom(getCopyLoot("magma_cube", 15));
        generator.lootTable("vanilla", "entities/mooshroom")
                .copyFrom(getCopyLoot("mooshroom", 15));
        generator.lootTable("vanilla", "entities/mule")
                .copyFrom(getCopyLoot("mule", 15));
        generator.lootTable("vanilla", "entities/nautilus", Generator.Range.from(SPEAR))
                .copyFrom(getCopyLoot("nautilus", SPEAR));
        generator.lootTable("vanilla", "entities/ocelot")
                .copyFrom(getCopyLoot("ocelot", 15));
        generator.lootTable("vanilla", "entities/panda")
                .copyFrom(getCopyLoot("panda", 15));
        generator.lootTable("vanilla", "entities/parched", Generator.Range.from(PARCHED))
                .copyFrom(getCopyLoot("parched", PARCHED));
        generator.lootTable("vanilla", "entities/parrot")
                .copyFrom(getCopyLoot("parrot", 15));
        generator.lootTable("vanilla", "entities/phantom")
                .copyFrom(getCopyLoot("phantom", 15));
        generator.lootTable("vanilla", "entities/pig")
                .copyFrom(getCopyLoot("pig", 15));
        generator.lootTable("vanilla", "entities/piglin")
                .copyFrom(getCopyLoot("piglin", 15));
        generator.lootTable("vanilla", "entities/piglin_brute")
                .copyFrom(getCopyLoot("piglin_brute", 15));
        generator.lootTable("vanilla", "entities/pillager")
                .copyFrom(getCopyLoot("pillager", 15));
        generator.lootTable("vanilla", "entities/player")
                .copyFrom(getCopyLoot("player", 15));
        generator.lootTable("vanilla", "entities/polar_bear")
                .copyFrom(getCopyLoot("polar_bear", 15));
        generator.lootTable("vanilla", "entities/pufferfish")
                .copyFrom(getCopyLoot("pufferfish", 15));
        generator.lootTable("vanilla", "entities/rabbit")
                .copyFrom(getCopyLoot("rabbit", 15));
        generator.lootTable("vanilla", "entities/ravager")
                .copyFrom(getCopyLoot("ravager", 15));
        generator.lootTable("vanilla", "entities/salmon")
                .copyFrom(getCopyLoot("salmon", 15));
        generator.lootTable("vanilla", "entities/sheep")
                .copyFrom(getCopyLoot("sheep", 15));
        generator.lootTable("vanilla", "entities/sheep/black")
                .copyFrom(getCopyLoot("sheep/black", 15));
        generator.lootTable("vanilla", "entities/sheep/blue")
                .copyFrom(getCopyLoot("sheep/blue", 15));
        generator.lootTable("vanilla", "entities/sheep/brown")
                .copyFrom(getCopyLoot("sheep/brown", 15));
        generator.lootTable("vanilla", "entities/sheep/cyan")
                .copyFrom(getCopyLoot("sheep/cyan", 15));
        generator.lootTable("vanilla", "entities/sheep/gray")
                .copyFrom(getCopyLoot("sheep/gray", 15));
        generator.lootTable("vanilla", "entities/sheep/green")
                .copyFrom(getCopyLoot("sheep/green", 15));
        generator.lootTable("vanilla", "entities/sheep/light_blue")
                .copyFrom(getCopyLoot("sheep/light_blue", 15));
        generator.lootTable("vanilla", "entities/sheep/light_gray")
                .copyFrom(getCopyLoot("sheep/light_gray", 15));
        generator.lootTable("vanilla", "entities/sheep/lime")
                .copyFrom(getCopyLoot("sheep/lime", 15));
        generator.lootTable("vanilla", "entities/sheep/magenta")
                .copyFrom(getCopyLoot("sheep/magenta", 15));
        generator.lootTable("vanilla", "entities/sheep/orange")
                .copyFrom(getCopyLoot("sheep/orange", 15));
        generator.lootTable("vanilla", "entities/sheep/pink")
                .copyFrom(getCopyLoot("sheep/pink", 15));
        generator.lootTable("vanilla", "entities/sheep/purple")
                .copyFrom(getCopyLoot("sheep/purple", 15));
        generator.lootTable("vanilla", "entities/sheep/red")
                .copyFrom(getCopyLoot("sheep/red", 15));
        generator.lootTable("vanilla", "entities/sheep/white")
                .copyFrom(getCopyLoot("sheep/white", 15));
        generator.lootTable("vanilla", "entities/sheep/yellow")
                .copyFrom(getCopyLoot("sheep/yellow", 15));
        generator.lootTable("vanilla", "entities/shulker")
                .copyFrom(getCopyLoot("shulker", 15));
        generator.lootTable("vanilla", "entities/silverfish")
                .copyFrom(getCopyLoot("silverfish", 15));
        generator.lootTable("vanilla", "entities/skeleton")
                .copyFrom(getCopyLoot("skeleton", 15));
        generator.lootTable("vanilla", "entities/skeleton_horse")
                .copyFrom(getCopyLoot("skeleton_horse", 15));
        generator.lootTable("vanilla", "entities/slime")
                .copyFrom(getCopyLoot("slime", 15));
        generator.lootTable("vanilla", "entities/sniffer")
                .copyFrom(getCopyLoot("sniffer", 15));
        generator.lootTable("vanilla", "entities/snow_golem")
                .copyFrom(getCopyLoot("snow_golem", 15));
        generator.lootTable("vanilla", "entities/spider")
                .copyFrom(getCopyLoot("spider", 15));
        generator.lootTable("vanilla", "entities/squid")
                .copyFrom(getCopyLoot("squid", 15));
        generator.lootTable("vanilla", "entities/stray")
                .copyFrom(getCopyLoot("stray", 15));
        generator.lootTable("vanilla", "entities/strider")
                .copyFrom(getCopyLoot("strider", 15));
        generator.lootTable("vanilla", "entities/sulfur_cube", Generator.Range.from(SULFUR))
                .copyFrom(getCopyLoot("sulfur_cube", SULFUR));
        generator.lootTable("vanilla", "entities/tadpole")
                .copyFrom(getCopyLoot("tadpole", 15));
        generator.lootTable("vanilla", "entities/trader_llama")
                .copyFrom(getCopyLoot("trader_llama", 15));
        generator.lootTable("vanilla", "entities/tropical_fish")
                .copyFrom(getCopyLoot("tropical_fish", 15));
        generator.lootTable("vanilla", "entities/turtle")
                .copyFrom(getCopyLoot("turtle", 15));
        generator.lootTable("vanilla", "entities/vex")
                .copyFrom(getCopyLoot("vex", 15));
        generator.lootTable("vanilla", "entities/villager")
                .copyFrom(getCopyLoot("villager", 15));
        generator.lootTable("vanilla", "entities/vindicator")
                .copyFrom(getCopyLoot("vindicator", 15));
        generator.lootTable("vanilla", "entities/wandering_trader")
                .copyFrom(getCopyLoot("wandering_trader", 15));
        generator.lootTable("vanilla", "entities/warden")
                .copyFrom(getCopyLoot("warden", 15));
        generator.lootTable("vanilla", "entities/witch")
                .copyFrom(getCopyLoot("witch", 15));
        generator.lootTable("vanilla", "entities/wither")
                .copyFrom(getCopyLoot("wither", 15));
        generator.lootTable("vanilla", "entities/wither_skeleton")
                .copyFrom(getCopyLoot("wither_skeleton", 15));
        generator.lootTable("vanilla", "entities/wolf")
                .copyFrom(getCopyLoot("wolf", 15));
        generator.lootTable("vanilla", "entities/zoglin")
                .copyFrom(getCopyLoot("zoglin", 15));
        generator.lootTable("vanilla", "entities/zombie")
                .copyFrom(getCopyLoot("zombie", 15));
        generator.lootTable("vanilla", "entities/zombie_horse")
                .copyFrom(getCopyLoot("zombie_horse", 15));
        generator.lootTable("vanilla", "entities/zombie_nautilus", Generator.Range.from(SPEAR))
                .copyFrom(getCopyLoot("zombie_nautilus", SPEAR));
        generator.lootTable("vanilla", "entities/zombie_villager")
                .copyFrom(getCopyLoot("zombie_villager", 15));
        generator.lootTable("vanilla", "entities/zombified_piglin")
                .copyFrom(getCopyLoot("zombified_piglin", 15));

        generator.lootTable("minecraft", "entities/allay")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Allay" : "Allay Head", MOB_HEAD_TEXTURES.get("allay"),
                                        _ -> "entity.allay.ambient_without_item")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/allay", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/armadillo", Generator.Range.from(ARMADILLO))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Armadillo" : "Armadillo Head", MOB_HEAD_TEXTURES.get("armadillo"),
                                        _ -> "entity.armadillo.roll")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/armadillo", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/axolotl")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Lucy Axolotl" : "Lucy Axolotl Head", MOB_HEAD_TEXTURES.get("axolotl_lucy"),
                                                _ -> "entity.axolotl.idle_air")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:0}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Wild Axolotl" : "Wild Axolotl Head", MOB_HEAD_TEXTURES.get("axolotl_wild"),
                                                _ -> "entity.axolotl.idle_air")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gold Axolotl" : "Gold Axolotl Head", MOB_HEAD_TEXTURES.get("axolotl_gold"),
                                                _ -> "entity.axolotl.idle_air")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:2}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cyan Axolotl" : "Cyan Axolotl Head", MOB_HEAD_TEXTURES.get("axolotl_cyan"),
                                                _ -> "entity.axolotl.idle_air")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:3}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Blue Axolotl" : "Blue Axolotl Head", MOB_HEAD_TEXTURES.get("axolotl_blue"),
                                                _ -> "entity.axolotl.idle_air")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:4}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/axolotl", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/bat")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Bat" : "Bat Head", MOB_HEAD_TEXTURES.get("bat"),
                                        _ -> "entity.bat.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/bat", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/bee")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.02f
                                        )
                                )),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Bee" : "Bee Head", MOB_HEAD_TEXTURES.get("bee"),
                                                _ -> "entity.bee.loop")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{AngerTime:0,HasNectar:0b}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Pollinated Bee" : "Pollinated Bee Head", MOB_HEAD_TEXTURES.get("bee_pollinated"),
                                                _ -> "entity.bee.pollinate")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{AngerTime:0,HasNectar:1b}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Angry Bee" : "Angry Bee Head", MOB_HEAD_TEXTURES.get("bee_angry"),
                                                _ -> "entity.bee.loop_agressive")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{HasNectar:0b}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Angry Pollinated Bee" : "Angry Pollinated Bee Head", MOB_HEAD_TEXTURES.get("bee_angry_pollinated"),
                                                _ -> "entity.bee.loop_aggressive")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{HasNectar:1b}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/bee", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/blaze")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.0005f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Blaze" : "Blaze Head", MOB_HEAD_TEXTURES.get("blaze"),
                                        _ -> "entity.blaze.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/blaze", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/bogged", Generator.Range.from(BOGGED))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Bogged" : "Bogged Head", MOB_HEAD_TEXTURES.get("bogged"),
                                        _ -> "entity.bogged.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/bogged", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/breeze", Generator.Range.from(BREEZE))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Breeze" : "Breeze Head", MOB_HEAD_TEXTURES.get("breeze"),
                                        _ -> "entity.breeze.idle_air")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/breeze", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/camel")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Camel" : "Camel Head", MOB_HEAD_TEXTURES.get("camel"),
                                        _ -> "entity.camel.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/camel", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/camel_husk", Generator.Range.from(PARCHED))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.1f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Camel Husk" : "Camel Husk Head", MOB_HEAD_TEXTURES.get("camel_husk"),
                                        _ -> "entity.camel_husk.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/camel_husk", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/cat")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .35f, 0.02f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Tabby Cat" : "Tabby Cat Head", MOB_HEAD_TEXTURES.get("cat_tabby"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:tabby\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Tuxedo Cat" : "Tuxedo Cat Head", MOB_HEAD_TEXTURES.get("cat_tuxedo"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:black\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Red Cat" : "Red Cat Head", MOB_HEAD_TEXTURES.get("cat_red"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:red\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Siamese Cat" : "Siamese Cat Head", MOB_HEAD_TEXTURES.get("cat_siamese"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:siamese\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "British Shorthair Cat" : "British Shorthair Cat Head", MOB_HEAD_TEXTURES.get("cat_british_shorthair"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:british_shorthair\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Calico Cat" : "Calico Cat Head", MOB_HEAD_TEXTURES.get("cat_calico"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:calico\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Persian Cat" : "Persian Cat Head", MOB_HEAD_TEXTURES.get("cat_persian"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:persian\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Ragdoll Cat" : "Ragdoll Cat Head", MOB_HEAD_TEXTURES.get("cat_ragdoll"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:ragdoll\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Cat" : "White Cat Head", MOB_HEAD_TEXTURES.get("cat_white"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:white\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Jellie Cat" : "Jellie Cat Head", MOB_HEAD_TEXTURES.get("cat_jellie"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:jellie\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Black Cat" : "Black Cat Head", MOB_HEAD_TEXTURES.get("cat_black"),
                                                _ -> "entity.cat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:all_black\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/cat", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/cave_spider")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .015f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Cave Spider" : "Cave Spider Head", MOB_HEAD_TEXTURES.get("cave_spider"),
                                        _ -> "entity.spider.step")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/cave_spider", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/chicken", Generator.Range.to(CHICKEN_VARIANTS - 1))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Chicken" : "Chicken Head", MOB_HEAD_TEXTURES.get("chicken"),
                                        _ -> "entity.chicken.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/chicken", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/chicken", Generator.Range.from(CHICKEN_VARIANTS))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.empty(),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Temperate Chicken" : "Temperate Chicken Head", MOB_HEAD_TEXTURES.get("chicken"),
                                                _ -> "entity.chicken.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:temperate\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cold Chicken" : "Cold Chicken Head", MOB_HEAD_TEXTURES.get("chicken_cold"),
                                                _ -> "entity.chicken.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:cold\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Warm Chicken" : "Warm Chicken Head", MOB_HEAD_TEXTURES.get("chicken_warm"),
                                                _ -> "entity.chicken.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:warm\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/chicken", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/cod")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Cod" : "Cod Head", MOB_HEAD_TEXTURES.get("cod"),
                                        _ -> "entity.cod.flop")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/cod", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/copper_golem", Generator.Range.from(SHELF))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.1f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.empty(),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Copper Golem" : "Copper Golem Head", MOB_HEAD_TEXTURES.get("copper_golem"),
                                                _ -> "entity.copper_golem.spin")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{weather_state:\"unaffected\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Exposed Copper Golem" : "Exposed Copper Golem Head", MOB_HEAD_TEXTURES.get("copper_golem_exposed"),
                                                _ -> "entity.copper_golem.spin")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{weather_state:\"exposed\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Weathered Copper Golem" : "Weathered Copper Golem Head", MOB_HEAD_TEXTURES.get("copper_golem_weathered"),
                                                _ -> "entity.copper_golem_weathered.spin")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{weather_state:\"weathered\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Oxidized Copper Golem" : "Oxidized Copper Golem Head", MOB_HEAD_TEXTURES.get("copper_golem_oxidized"),
                                                _ -> "entity.copper_golem_oxidized.spin")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{weather_state:\"oxidized\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/copper_golem", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/cow", Generator.Range.to(COW_VARIANTS - 1))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Cow" : "Cow Head", MOB_HEAD_TEXTURES.get("cow"),
                                        _ -> "entity.cow.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/cow", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/cow", Generator.Range.from(COW_VARIANTS))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.empty(),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Temperate Cow" : "Temperate Cow Head", MOB_HEAD_TEXTURES.get("cow"),
                                                _ -> "entity.cow.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:temperate\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cold Cow" : "Cold Cow Head", MOB_HEAD_TEXTURES.get("cow_cold"),
                                                _ -> "entity.cow.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:cold\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Warm Cow" : "Warm Cow Head", MOB_HEAD_TEXTURES.get("cow_warm"),
                                                _ -> "entity.cow.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:warm\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/cow", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/creeper")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{powered:1b}")
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Charged Creeper" : "Charged Creeper Head", MOB_HEAD_TEXTURES.get("charged_creeper"),
                                        _ -> "entity.generic.explode")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/creeper", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/dolphin")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Dolphin" : "Dolphin Head", MOB_HEAD_TEXTURES.get("dolphin"),
                                        _ -> "entity.dolphin.ambient_water")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/dolphin", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/donkey")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.09f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Donkey" : "Donkey Head", MOB_HEAD_TEXTURES.get("donkey"),
                                        _ -> "entity.donkey.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/donkey", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/drowned")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Drowned" : "Drowned Head", MOB_HEAD_TEXTURES.get("drowned"),
                                        _ -> "entity.drowned.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/drowned", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/elder_guardian")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Elder Guardian" : "Elder Guardian Head", MOB_HEAD_TEXTURES.get("elder_guardian"),
                                        _ -> "entity.elder_guardian_ambient.flop")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/elder_guardian", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/enderman")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.0001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Enderman" : "Enderman Head", MOB_HEAD_TEXTURES.get("enderman"),
                                        _ -> "entity.enderman.scream")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/enderman", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/ender_dragon")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                ELYTRA, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DRAGON_BREATH, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(
                                        new Generator.LootTableGenerator.SetCount(new Generator.UniformNumber<>(8, 16), true),
                                        new Generator.LootTableGenerator.LootingEnchant(new Generator.UniformNumber<>(0, 1), OptionalInt.empty())
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                DRAGON_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/endermite")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Endermite" : "Endermite Head", MOB_HEAD_TEXTURES.get("endermite"),
                                        _ -> "entity.endermite.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/endermite", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/evoker")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Evoker" : "Evoker Head", MOB_HEAD_TEXTURES.get("evoker"),
                                        _ -> "entity.evoker.prepare_attack")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/evoker", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/fox")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Fox" : "Fox Head", MOB_HEAD_TEXTURES.get("fox"),
                                                _ -> "entity.fox.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(.1f, .004f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Type:\"red\"}")
                                                )
                                        )
                                )),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Snow Fox" : "Snow Fox Head", MOB_HEAD_TEXTURES.get("fox_snow"),
                                                _ -> "entity.fox.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(.2f, .004f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Type:\"snow\"}")
                                                )
                                        )
                                ))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/fox", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/frog")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cold Frog" : "Cold Frog Head", MOB_HEAD_TEXTURES.get("frog_cold"),
                                                _ -> "entity.frog.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(.2f, .01f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{variant:\"minecraft:cold\"}")
                                                )
                                        )
                                )),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Temperate Frog" : "Temperate Frog Head", MOB_HEAD_TEXTURES.get("frog_temperate"),
                                                _ -> "entity.frog.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(.2f, .01f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{variant:\"minecraft:temperate\"}")
                                                )
                                        )
                                )),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Warm Frog" : "Warm Frog Head", MOB_HEAD_TEXTURES.get("frog_warm"),
                                                _ -> "entity.frog.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(.2f, .01f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{variant:\"minecraft:warm\"}")
                                                )
                                        )
                                ))
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/frog", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/ghast")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .0625f, 0.0125f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Ghast" : "Ghast Head", MOB_HEAD_TEXTURES.get("ghast"),
                                        _ -> "entity.ghast.warn")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/ghast", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/glow_squid")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Glow Squid" : "Glow Squid Head", MOB_HEAD_TEXTURES.get("glow_squid"),
                                        _ -> "entity.glow_squid.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/glow_squid", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/goat")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Goat" : "Goat Head", MOB_HEAD_TEXTURES.get("goat"),
                                                _ -> "entity.goat.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.01f, 0.001f),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{IsScreamingGoat:0b}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Screaming Goat" : "Screaming Goat Head", MOB_HEAD_TEXTURES.get("goat"),
                                                _ -> "entity.goat.screaming.prepare_ram")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{IsScreamingGoat:1b}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/goat", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/happy_ghast", Generator.Range.from(HAPPY_GHAST))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(0.1f, 0.1f)
                                )),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Happy Ghast" : "Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast"),
                                                _ -> "entity.happy_ghast.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .equipment(Map.of(
                                                                        Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                                .count(new Generator.ConstantNumber<>(1))
                                                                ))
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Red Harness Happy Ghast" : "Red Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_red_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.red())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Yellow Harness Happy Ghast" : "Yellow Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_yellow_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.yellow())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Harness Happy Ghast" : "White Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_white_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.white())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Purple Harness Happy Ghast" : "Purple Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_purple_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.purple())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Pink Harness Happy Ghast" : "Pink Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_pink_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.pink())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Orange Harness Happy Ghast" : "Orange Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_orange_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.orange())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Magenta Harness Happy Ghast" : "Magenta Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_magenta_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.magenta())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Lime Harness Happy Ghast" : "Lime Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_lime_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.lime())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Harness Happy Ghast" : "Gray Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_gray_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.gray())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Light Blue Harness Happy Ghast" : "Light Blue Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_light_blue_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.lightBlue())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Green Harness Happy Ghast" : "Green Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_green_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.green())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Harness Happy Ghast" : "Gray Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_gray_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.gray())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cyan Harness Happy Ghast" : "Cyan Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_cyan_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.cyan())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Harness Happy Ghast" : "Brown Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_brown_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.brown())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Blue Harness Happy Ghast" : "Blue Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_blue_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.blue())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Black Harness Happy Ghast" : "Black Harness Happy Ghast Head", MOB_HEAD_TEXTURES.get("happy_ghast_black_harness"),
                                                _ -> "minecraft:entity.happy_ghast.harness_goggles_down")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .equipment(Map.of(
                                                                Generator.Slot.BODY, new Generator.ItemPredicate()
                                                                        .item(HARNESS.black())
                                                                        .count(new Generator.ConstantNumber<>(1))
                                                        ))
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/happy_ghast", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/hoglin")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .03f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Hoglin" : "Hoglin Head", MOB_HEAD_TEXTURES.get("hoglin"),
                                        _ -> "entity.hoglin.angry")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/hoglin", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/horse")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .027f, 0.01f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Horse" : "White Horse Head", MOB_HEAD_TEXTURES.get("horse_white"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:0}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:256}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:512}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:768}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1024}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Creamy Horse" : "Creamy Horse Head", MOB_HEAD_TEXTURES.get("horse_creamy"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:257}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:513}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:769}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1025}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Chestnut Horse" : "Chestnut Horse Head", MOB_HEAD_TEXTURES.get("horse_chestnut"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:2}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:258}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:514}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:770}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1026}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Horse" : "Brown Horse Head", MOB_HEAD_TEXTURES.get("horse_brown"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:3}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:259}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:515}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:771}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1027}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Black Horse" : "Black Horse Head", MOB_HEAD_TEXTURES.get("horse_black"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:4}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:260}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:516}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:772}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1028}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Horse" : "Gray Horse Head", MOB_HEAD_TEXTURES.get("horse_gray"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:5}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:261}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:517}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:773}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1029}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Dark Brown Horse" : "Dark Brown Horse Head", MOB_HEAD_TEXTURES.get("horse_dark_brown"),
                                                _ -> "entity.horse.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:6}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:262}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:518}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:774}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Variant:1030}")
                                                )
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/horse", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/husk")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .06f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Husk" : "Husk Head", MOB_HEAD_TEXTURES.get("husk"),
                                        _ -> "entity.husk.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/husk", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/illusioner")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .25f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Illusioner" : "Illusioner Head", MOB_HEAD_TEXTURES.get("illusioner"),
                                        _ -> "entity.illusioner.cast_spell")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/illusioner", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/iron_golem")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.015f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Iron Golem" : "Iron Golem Head", MOB_HEAD_TEXTURES.get("iron_golem"),
                                        _ -> "entity.iron_golem.hurt")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/iron_golem", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/llama")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .024f, 0.02f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Creamy Llama" : "Creamy Llama Head", MOB_HEAD_TEXTURES.get("llama_creamy"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:0}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Llama" : "White Llama Head", MOB_HEAD_TEXTURES.get("llama_white"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:1}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Llama" : "Brown Llama Head", MOB_HEAD_TEXTURES.get("llama_brown"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:2}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Llama" : "Gray Llama Head", MOB_HEAD_TEXTURES.get("llama_gray"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:3}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/llama", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/magma_cube")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Magma Cube" : "Magma Cube Head", MOB_HEAD_TEXTURES.get("magma_cube"),
                                        _ -> "entity.magma_cube.squish")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/magma_cube", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/mooshroom")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.KilledByPlayer()
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Red Mooshroom" : "Red Mooshroom Head", MOB_HEAD_TEXTURES.get("mooshroom_red"),
                                                _ -> "entity.cow.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        0.01f, 0.001f
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Type:\"red\"}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Mooshroom" : "Brown Mooshroom Head", MOB_HEAD_TEXTURES.get("mooshroom_brown"),
                                                _ -> "entity.cow.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        0.01f, 0.001f
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{Type:\"brown\"}")
                                                )
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/mooshroom", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/mule")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Mule" : "Mule Head", MOB_HEAD_TEXTURES.get("mule"),
                                        _ -> "entity.mule.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/mule", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/nautilus", Generator.Range.from(SPEAR))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Nautilus" : "Nautilus Head", MOB_HEAD_TEXTURES.get("nautilus"),
                                        _ -> "entity.nautilus.dash")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/nautilus", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/ocelot")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .02f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Ocelot" : "Ocelot Head", MOB_HEAD_TEXTURES.get("ocelot"),
                                        _ -> "entity.ocelot.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/ocelot", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/panda")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .27f, 0.004f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Aggressive Panda" : "Aggressive Panda Head", MOB_HEAD_TEXTURES.get("panda_aggressive"),
                                                _ -> "entity.panda.aggressive_ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"aggressive\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Lazy Panda" : "Lazy Panda Head", MOB_HEAD_TEXTURES.get("panda_lazy"),
                                                _ -> "entity.panda.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"lazy\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Playful Panda" : "Playful Panda Head", MOB_HEAD_TEXTURES.get("panda_playful"),
                                                _ -> "entity.panda.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"playful\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Worried Panda" : "Worried Panda Head", MOB_HEAD_TEXTURES.get("panda_worried"),
                                                _ -> "entity.panda.worried_ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"worried\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Panda" : "Brown Panda Head", MOB_HEAD_TEXTURES.get("panda_brown"),
                                                _ -> "entity.panda.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"brown\",HiddenGene:\"brown\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Weak Panda" : "Weak Panda Head", MOB_HEAD_TEXTURES.get("panda_weak"),
                                                _ -> "entity.panda.sneeze")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{MainGene:\"weak\",HiddenGene:\"weak\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Panda" : "Panda Head", MOB_HEAD_TEXTURES.get("panda_normal"),
                                                _ -> "entity.panda.ambient")
                                        )), Optional.empty()
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/panda", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/parched", Generator.Range.from(PARCHED))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Parched" : "Parched Head", MOB_HEAD_TEXTURES.get("parched"),
                                        _ -> "entity.parched.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/parched", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/parrot")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .25f, 0.02f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Red Parrot" : "Red Parrot Head", MOB_HEAD_TEXTURES.get("parrot_red"),
                                                _ -> "entity.parrot.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:0}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Blue Parrot" : "Blue Parrot Head", MOB_HEAD_TEXTURES.get("parrot_blue"),
                                                _ -> "entity.parrot.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:1}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Green Parrot" : "Green Parrot Head", MOB_HEAD_TEXTURES.get("parrot_green"),
                                                _ -> "entity.parrot.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:2}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Light Blue Parrot" : "Light Blue Parrot Head", MOB_HEAD_TEXTURES.get("parrot_light_blue"),
                                                _ -> "entity.parrot.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:3}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Parrot" : "Gray Parrot Head", MOB_HEAD_TEXTURES.get("parrot_gray"),
                                                _ -> "entity.parrot.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:4}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/parrot", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/phantom")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Phantom" : "Phantom Head", MOB_HEAD_TEXTURES.get("phantom"),
                                        _ -> "entity.phantom.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/phantom", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/pig", Generator.Range.to(PIG_VARIANTS - 1))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .01f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Pig" : "Pig Head", MOB_HEAD_TEXTURES.get("pig"),
                                        _ -> "entity.pig.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/pig", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/pig", Generator.Range.from(PIG_VARIANTS))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .01f, 0.001f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Pig" : "Pig Head", MOB_HEAD_TEXTURES.get("pig"),
                                                _ -> "entity.pig.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:temperate\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cold Pig" : "Cold Pig Head", MOB_HEAD_TEXTURES.get("pig_cold"),
                                                _ -> "entity.pig.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:cold\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Warm Pig" : "Warm Pig Head", MOB_HEAD_TEXTURES.get("pig_warm"),
                                                _ -> "entity.pig.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:warm\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/pig", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/piglin_brute")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Piglin Brute" : "Piglin Brute Head", MOB_HEAD_TEXTURES.get("piglin_brute"),
                                        _ -> "entity.piglin_brute.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/piglin_brute", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/pillager")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .025f, 0.005f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Pillager" : "Pillager Head", MOB_HEAD_TEXTURES.get("pillager"),
                                        _ -> "entity.pillager.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/pillager", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/player")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.SetPlayerHeadLore()
                                )), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/polar_bear")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Polar Bear" : "Polar Bear Head", MOB_HEAD_TEXTURES.get("polar_bear"),
                                        _ -> "entity.polar_bear.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/polar_bear", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/pufferfish")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .15f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Pufferfish" : "Pufferfish Head", MOB_HEAD_TEXTURES.get("pufferfish"),
                                        _ -> "entity.puffer_fish.blow_up")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/pufferfish", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/rabbit")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.KilledByPlayer()
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Toast" : "Toast Head", MOB_HEAD_TEXTURES.get("rabbit_toast"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"Toast\\\"}\"}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{CustomName:\"\\\"Toast\\\"\"}")
                                                )
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Rabbit" : "Brown Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_brown"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:0}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Rabbit" : "White Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_white"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:1}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Black Rabbit" : "Black Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_black"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:2}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Black and White Rabbit" : "Black and White Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_black_and_white"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:3}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gold Rabbit" : "Gold Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_gold"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:4}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Salt and Pepper Rabbit" : "Salt and Pepper Rabbit Head", MOB_HEAD_TEXTURES.get("rabbit_salt_and_pepper"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{RabbitType:5}")
                                                ),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(0.26f, 0.05f)
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Killer Bunny" : "Killer Bunny Head", MOB_HEAD_TEXTURES.get("rabbit_killer_bunny"),
                                                _ -> "entity.rabbit.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{RabbitType:99}")
                                        )
                                )
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/rabbit", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/ravager")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .25f, 0.02f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Ravager" : "Ravager Head", MOB_HEAD_TEXTURES.get("ravager"),
                                        _ -> "entity.ravager.roar")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/ravager", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/salmon")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Salmon" : "Salmon Head", MOB_HEAD_TEXTURES.get("salmon"),
                                        _ -> "entity.salmon.flop")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/salmon", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/shulker")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .15f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Shulker" : "Shulker Head", MOB_HEAD_TEXTURES.get("shulker"),
                                        _ -> "entity.shulker.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/shulker", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/silverfish")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Silverfish" : "Silverfish Head", MOB_HEAD_TEXTURES.get("silverfish"),
                                        _ -> "entity.silverfish.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/silverfish", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/skeleton_horse")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .2f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Skeleton Horse" : "Skeleton Horse Head", MOB_HEAD_TEXTURES.get("skeleton_horse"),
                                        _ -> "entity.skeleton_horse.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/skeleton_horse", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/slime")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Slime" : "Slime Head", MOB_HEAD_TEXTURES.get("slime"),
                                        _ -> "entity.slime.squish_small")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/slime", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sniffer")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Sniffer" : "Sniffer Head", MOB_HEAD_TEXTURES.get("sniffer"),
                                        _ -> "entity.sniffer.scenting")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sniffer", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/snow_golem")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Snow Golem" : "Snow Golem Head", MOB_HEAD_TEXTURES.get("snow_golem"),
                                        _ -> "entity.snow_golem.hurt")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/snow_golem", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/spider")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Spider" : "Spider Head", MOB_HEAD_TEXTURES.get("spider"),
                                        _ -> "entity.spider.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/spider", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/squid")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Squid" : "Squid Head", MOB_HEAD_TEXTURES.get("squid"),
                                        _ -> "entity.squid.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/squid", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/stray")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .06f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Stray" : "Stray Head", MOB_HEAD_TEXTURES.get("stray"),
                                        _ -> "entity.stray.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/stray", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/strider")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Strider" : "Strider Head", MOB_HEAD_TEXTURES.get("strider"),
                                        _ -> "entity.strider.ambient")
                                )), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Cold Strider" : "Cold Strider Head", MOB_HEAD_TEXTURES.get("strider_cold"),
                                        _ -> "entity.strider.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/strider", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/tadpole")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Tadpole" : "Tadpole Head", MOB_HEAD_TEXTURES.get("tadpole"),
                                        _ -> "entity.tadpole.flop")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/tadpole", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/trader_llama")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.AllOfLootCondition(
                                                new Generator.LootTableGenerator.KilledByPlayer(),
                                                new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                        .024f, 0.02f
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Creamy Trader Llama" : "Creamy Trader Llama Head", MOB_HEAD_TEXTURES.get("trader_llama_creamy"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:0}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "White Trader Llama" : "White Trader Llama Head", MOB_HEAD_TEXTURES.get("trader_llama_white"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:1}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Brown Trader Llama" : "Brown Trader Llama Head", MOB_HEAD_TEXTURES.get("trader_llama_brown"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:2}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Gray Trader Llama" : "Gray Trader Llama Head", MOB_HEAD_TEXTURES.get("trader_llama_gray"),
                                                _ -> "entity.llama.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{Variant:3}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/trader_llama", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/tropical_fish")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Tropical Fish" : "Tropical Fish Head", MOB_HEAD_TEXTURES.get("tropical_fish"),
                                        _ -> "entity.tropical_fish.flop")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/tropical_fish", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/turtle")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Turtle" : "Turtle Head", MOB_HEAD_TEXTURES.get("turtle"),
                                        _ -> "entity.turtle.ambient_land")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/turtle", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/vex")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.01f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Vex" : "Vex Head", MOB_HEAD_TEXTURES.get("vex"),
                                        _ -> "entity.vex.ambient")
                                )), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Vex" : "Vex Head", MOB_HEAD_TEXTURES.get("vex_charge"),
                                        _ -> "entity.vex.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/vex", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/villager")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.KilledByPlayer()
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Armorer Villager" : "Armorer Villager Head", MOB_HEAD_TEXTURES.get("villager_armorer"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:armorer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Butcher Villager" : "Butcher Villager Head", MOB_HEAD_TEXTURES.get("villager_butcher"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:butcher\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cartographer Villager" : "Cartographer Villager Head", MOB_HEAD_TEXTURES.get("villager_cartographer"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:cartographer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cleric Villager" : "Cleric Villager Head", MOB_HEAD_TEXTURES.get("villager_cleric"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:cleric\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Farmer Villager" : "Farmer Villager Head", MOB_HEAD_TEXTURES.get("villager_farmer"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:farmer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Fisherman Villager" : "Fisherman Villager Head", MOB_HEAD_TEXTURES.get("villager_fisherman"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:fisherman\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Fletcher Villager" : "Fletcher Villager Head", MOB_HEAD_TEXTURES.get("villager_fletcher"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:fletcher\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Leatherworker Villager" : "Leatherworker Villager Head", MOB_HEAD_TEXTURES.get("villager_leatherworker"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:leatherworker\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Librarian Villager" : "Librarian Villager Head", MOB_HEAD_TEXTURES.get("villager_librarian"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:librarian\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Mason Villager" : "Mason Villager Head", MOB_HEAD_TEXTURES.get("villager_mason"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:mason\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Nitwit Villager" : "Nitwit Villager Head", MOB_HEAD_TEXTURES.get("villager_nitwit"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:nitwit\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Villager" : "Villager Head", MOB_HEAD_TEXTURES.get("villager_none"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:none\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Shepherd Villager" : "Shepherd Villager Head", MOB_HEAD_TEXTURES.get("villager_shepherd"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:shepherd\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Toolsmith Villager" : "Toolsmith Villager Head", MOB_HEAD_TEXTURES.get("villager_toolsmith"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:toolsmith\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Weaponsmith Villager" : "Weaponsmith Villager Head", MOB_HEAD_TEXTURES.get("villager_weaponsmith"),
                                                _ -> "entity.villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:weaponsmith\"}}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/villager", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/vindicator")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .05f, 0.015f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Vindicator" : "Vindicator Head", MOB_HEAD_TEXTURES.get("vindicator"),
                                        _ -> "entity.vindicator.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/vindicator", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/wandering_trader")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Wandering Trader" : "Wandering Trader Head", MOB_HEAD_TEXTURES.get("wandering_trader"),
                                        _ -> "entity.wandering_trader.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/wandering_trader", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/warden")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Warden" : "Warden Head", MOB_HEAD_TEXTURES.get("warden"),
                                        _ -> "entity.warden.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/warden", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/witch")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .005f, 0.001f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Witch" : "Witch Head", MOB_HEAD_TEXTURES.get("witch"),
                                        _ -> "entity.witch.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/witch", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/wither")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Wither" : "Wither Head", MOB_HEAD_TEXTURES.get("wither"),
                                        _ -> "entity.wither.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChance(new Generator.ConstantNumber<>(0.5f))
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Wither Projectile" : "Wither Projectile Head", MOB_HEAD_TEXTURES.get("wither_projectile"),
                                        _ -> "entity.wither.shoot")
                                )), Optional.empty()
                        ),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Blue Wither Projectile" : "Blue Wither Projectile Head", MOB_HEAD_TEXTURES.get("wither_blue_projectile"),
                                        _ -> "entity.wither.shoot")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/wither", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/zoglin")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .02f, 0.05f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Vindicator" : "Vindicator Head", MOB_HEAD_TEXTURES.get("zoglin"),
                                        _ -> "entity.zoglin.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/zoglin", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/zombie_horse")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Zombie Horse" : "Zombie Horse Head", MOB_HEAD_TEXTURES.get("zombie_horse"),
                                        _ -> "entity.zombie_horse.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/zombie_horse", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/zombie_nautilus", Generator.Range.from(SPEAR))
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                .1f, 0.1f
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.empty(),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Zombie Nautilus" : "Zombie Nautilus Head", MOB_HEAD_TEXTURES.get("zombie_nautilus"),
                                                _ -> "entity.zombie_nautilus.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:temperate\"}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Warm Zombie Nautilus" : "Warm Zombie Nautilus Head", MOB_HEAD_TEXTURES.get("zombie_nautilus_warm"),
                                                _ -> "entity.zombie_nautilus.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{variant:\"minecraft:warm\"}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/zombie_nautilus", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/zombie_villager")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(
                                        new Generator.LootTableGenerator.KilledByPlayer()
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Armorer Zombie Villager" : "Armorer Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_armorer"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:armorer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Butcher Zombie Villager" : "Butcher Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_butcher"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:butcher\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cartographer Zombie Villager" : "Cartographer Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_cartographer"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:cartographer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Cleric Zombie Villager" : "Cleric Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_cleric"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:cleric\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Farmer Zombie Villager" : "Farmer Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_farmer"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:farmer\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Fisherman Zombie Villager" : "Fisherman Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_fisherman"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:fisherman\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Fletcher Zombie Villager" : "Fletcher Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_fletcher"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:fletcher\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Leatherworker Zombie Villager" : "Leatherworker Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_leatherworker"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:leatherworker\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Librarian Zombie Villager" : "Librarian Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_librarian"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:librarian\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Mason Zombie Villager" : "Mason Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_mason"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:mason\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Nitwit Zombie Villager" : "Nitwit Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_nitwit"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:nitwit\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Zombie Villager" : "Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_none"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:none\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Shepherd Zombie Villager" : "Shepherd Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_shepherd"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:shepherd\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Toolsmith Zombie Villager" : "Toolsmith Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_toolsmith"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:toolsmith\"}}")
                                        ))
                                ),
                                new Generator.LootTableGenerator.ItemLootEntry(
                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                v -> v < 33 ? "Weaponsmith Zombie Villager" : "Weaponsmith Zombie Villager Head", MOB_HEAD_TEXTURES.get("zombie_villager_weaponsmith"),
                                                _ -> "entity.zombie_villager.ambient")
                                        )), Optional.of(
                                        new Generator.LootTableGenerator.EntityProperties(
                                                Generator.Entity.THIS,
                                                new Generator.EntityPredicate()
                                                        .nbt(_ -> "{VillagerData:{profession:\"minecraft:weaponsmith\"}}")
                                        ))
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/zombie_villager", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/zombified_piglin")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.KilledByPlayer()
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Zombified Piglin" : "Zombified Piglin Head", MOB_HEAD_TEXTURES.get("zombified_piglin"),
                                        _ -> "entity.zombiefied_piglin.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/zombified_piglin", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/wolf")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                new Generator.LootTableGenerator.AlternativesLootEntry(
                                        Optional.of(new Generator.LootTableGenerator.KilledByPlayer()),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Ashen Wolf" : "Ashen Wolf Head", MOB_HEAD_TEXTURES.get("wolf_ashen"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:ashen\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Ashen Wolf" : "Angry Ashen Wolf Head", MOB_HEAD_TEXTURES.get("wolf_ashen_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:ashen\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Black Wolf" : "Black Wolf Head", MOB_HEAD_TEXTURES.get("wolf_black"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:black\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Black Wolf" : "Angry Black Wolf Head", MOB_HEAD_TEXTURES.get("wolf_black_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:black\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Chestnut Wolf" : "Chestnut Wolf Head", MOB_HEAD_TEXTURES.get("wolf_chestnut"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:chestnut\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Chestnut Wolf" : "Angry Chestnut Wolf Head", MOB_HEAD_TEXTURES.get("wolf_chestnut_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:chestnut\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Pale Wolf" : "Ashen Pale Head", MOB_HEAD_TEXTURES.get("wolf_pale"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:pale\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Pale Wolf" : "Angry Pale Wolf Head", MOB_HEAD_TEXTURES.get("wolf_pale_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:pale\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Rusty Wolf" : "Rusty Wolf Head", MOB_HEAD_TEXTURES.get("wolf_rusty"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:rusty\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Rusty Wolf" : "Angry Rusty Wolf Head", MOB_HEAD_TEXTURES.get("wolf_rusty_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:rusty\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Snowy Wolf" : "Snowy Wolf Head", MOB_HEAD_TEXTURES.get("wolf_snowy"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:snowy\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Snowy Wolf" : "Angry Snowy Wolf Head", MOB_HEAD_TEXTURES.get("wolf_snowy_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:snowy\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Spotted Wolf" : "Spotted Wolf Head", MOB_HEAD_TEXTURES.get("wolf_spotted"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:spotted\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Spotted Wolf" : "Angry Spotted Wolf Head", MOB_HEAD_TEXTURES.get("wolf_spotted_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:spotted\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Striped Wolf" : "Striped Wolf Head", MOB_HEAD_TEXTURES.get("wolf_striped"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:striped\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Striped Wolf" : "Angry Striped Wolf Head", MOB_HEAD_TEXTURES.get("wolf_striped_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:striped\"}")
                                                        ))
                                                )
                                        ),
                                        new Generator.LootTableGenerator.AlternativesLootEntry(
                                                Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Woods Wolf" : "Woods Wolf Head", MOB_HEAD_TEXTURES.get("wolf_woods"),
                                                                _ -> "entity.wolf.ambient")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:woods\",AngerTime:0}")
                                                        ))
                                                ),
                                                new Generator.LootTableGenerator.ItemLootEntry(
                                                        PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                        List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                                v -> v < 33 ? "Angry Woods Wolf" : "Angry Woods Wolf Head", MOB_HEAD_TEXTURES.get("wolf_woods_angry"),
                                                                _ -> "entity.wolf.growl")
                                                        )), Optional.of(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{variant:\"minecraft:woods\"}")
                                                        ))
                                                )
                                        )
                                ),
                                new Generator.LootTableGenerator.AlternativesLootEntry(
                                        Optional.of(new Generator.LootTableGenerator.RandomChanceWithLooting(0.2f, 0.01f)),
                                        new Generator.LootTableGenerator.ItemLootEntry(
                                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                        v -> v < 33 ? "Pale Wolf" : "Pale Wolf Head", MOB_HEAD_TEXTURES.get("wolf_pale"),
                                                        _ -> "entity.wolf.ambient")
                                                )), Optional.of(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{AngerTime:0}")
                                                ))
                                        ),
                                        new Generator.LootTableGenerator.ItemLootEntry(
                                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                                        v -> v < 33 ? "Angry Pale Wolf" : "Angry Pale Wolf Head", MOB_HEAD_TEXTURES.get("wolf_pale_angry"),
                                                        _ -> "entity.wolf.growl")
                                                )), Optional.empty()
                                        )
                                )
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/wolf", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/black")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Black Sheep" : "Black Sheep Head", MOB_HEAD_TEXTURES.get("sheep_black"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/black", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/blue")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Blue Sheep" : "Blue Sheep Head", MOB_HEAD_TEXTURES.get("sheep_blue"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/blue", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/brown")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Brown Sheep" : "Brown Sheep Head", MOB_HEAD_TEXTURES.get("sheep_brown"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/brown", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/cyan")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Cyan Sheep" : "Cyan Sheep Head", MOB_HEAD_TEXTURES.get("sheep_cyan"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/cyan", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/gray")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Gray Sheep" : "Gray Sheep Head", MOB_HEAD_TEXTURES.get("sheep_gray"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/gray", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/green")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Green Sheep" : "Green Sheep Head", MOB_HEAD_TEXTURES.get("sheep_green"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/green", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/light_blue")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Light Blue Sheep" : "Light Blue Sheep Head", MOB_HEAD_TEXTURES.get("sheep_light_blue"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/light_blue", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/light_gray")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Light Gray Sheep" : "Light Gray Sheep Head", MOB_HEAD_TEXTURES.get("sheep_light_gray"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/light_gray", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/lime")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Lime Sheep" : "Lime Sheep Head", MOB_HEAD_TEXTURES.get("sheep_lime"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/lime", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/magenta")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Magenta Sheep" : "Magenta Sheep Head", MOB_HEAD_TEXTURES.get("sheep_magenta"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/magenta", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/orange")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Orange Sheep" : "Orange Sheep Head", MOB_HEAD_TEXTURES.get("sheep_orange"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/orange", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/pink")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Pink Sheep" : "Pink Sheep Head", MOB_HEAD_TEXTURES.get("sheep_pink"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/pink", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/purple")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Purple Sheep" : "Purple Sheep Head", MOB_HEAD_TEXTURES.get("sheep_purple"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/purple", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/red")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Red Sheep" : "Red Sheep Head", MOB_HEAD_TEXTURES.get("sheep_red"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/red", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/white")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "White Sheep" : "White Sheep Head", MOB_HEAD_TEXTURES.get("sheep_white"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/white", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/yellow")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.0175f, 0.0025f
                                        ),
                                        new Generator.LootTableGenerator.Inverted(
                                                new Generator.LootTableGenerator.AnyOfLootCondition(
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                        ),
                                                        new Generator.LootTableGenerator.EntityProperties(
                                                                Generator.Entity.THIS,
                                                                new Generator.EntityPredicate()
                                                                        .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                        )
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "Yellow Sheep" : "Yellow Sheep Head", MOB_HEAD_TEXTURES.get("sheep_yellow"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "entities/sheep/jeb_sheep", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ))
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        new Generator.LootTableGenerator.LootTableLootEntry(
                                _ -> "vanilla:entities/sheep/yellow", OptionalInt.empty(), OptionalInt.empty(), Optional.empty(), Optional.empty()
                        )
                ));
        generator.lootTable("minecraft", "entities/sheep/jeb_sheep")
                .type(Generator.LootTableGenerator.LootContext.ENTITY)
                .addPool(new Generator.LootTableGenerator.Pool(
                        new Generator.ConstantNumber<>(1),
                        Optional.empty(),
                        Optional.of(
                                new Generator.LootTableGenerator.AllOfLootCondition(
                                        new Generator.LootTableGenerator.KilledByPlayer(),
                                        new Generator.LootTableGenerator.RandomChanceWithLooting(
                                                0.1f, 0.05f
                                        ),
                                        new Generator.LootTableGenerator.AnyOfLootCondition(
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{CustomName:\"{\\\"text\\\":\\\"jeb_\\\"}\"}")
                                                ),
                                                new Generator.LootTableGenerator.EntityProperties(
                                                        Generator.Entity.THIS,
                                                        new Generator.EntityPredicate()
                                                                .nbt(_ -> "{CustomName:\"\\\"jeb_\\\"\"}")
                                                )
                                        )
                                )
                        ),
                        Optional.empty(),
                        new Generator.LootTableGenerator.ItemLootEntry(
                                PLAYER_HEAD, OptionalInt.empty(), OptionalInt.empty(), Optional.of(
                                List.of(new Generator.LootTableGenerator.CustomMobHead(
                                        v -> v < 33 ? "jeb_ Sheep" : "jeb_ Sheep Head", MOB_HEAD_TEXTURES.get("sheep_jeb"),
                                        _ -> "entity.sheep.ambient")
                                )), Optional.empty()
                        )
                ));
    }

    private static VersionId getCopyLoot(String entity, int from) {
        return v -> {
            if (v < 24 && from < 24)
                return "vanilla/15/loot_tables/entities/" + entity;
            else if (v < 32 && from < 32)
                return "vanilla/24/loot_tables/entities/" + entity;
            else if (v < 42 && from < 42)
                return "vanilla/32/loot_tables/entities/" + entity;
            else if (v < 46 && from < 46)
                return "vanilla/42/loot_tables/entities/" + entity;
            else if (v < 51 && from < 51)
                return "vanilla/46/loot_table/entities/" + entity;
            else if (v < 72 && from < 72)
                return "vanilla/51/loot_table/entities/" + entity;
            else if (v < 82 && from < 82)
                return "vanilla/72/loot_table/entities/" + entity;
            else if (v < 89 && from < 89)
                return "vanilla/82/loot_table/entities/" + entity;
            else if (v < 92 && from < 92)
                return "vanilla/89/loot_table/entities/" + entity;
            else if (v < 102 && from < 102)
                return "vanilla/92/loot_table/entities/" + entity;
            else if (v < 103 && from < 103)
                return "vanilla/102/loot_table/entities/" + entity;
            else if (v < 111 && from < 111)
                return "vanilla/103/loot_table/entities/" + entity;
            else if (v < 123 && from < 123)
                return "vanilla/111/loot_table/entities/" + entity;
            else
                return "vanilla/123/loot_table/entities/" + entity;
        };
    }
}
