package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Items.*;

public class Portals {
    public static void generatePortals(Generator generator) {
        generator.portal("timo", "rich")
                .block(NETHERITE_BLOCK)
                .dim(_ -> "timo:rich")
                .r(34)
                .g(204)
                .b(0);
        generator.portal("timo", "single_biome/badlands")
                .block(DYED_TERRACOTTA.brown())
                .dim(_ -> "timo:single_biome/badlands")
                .r(34)
                .g(204)
                .b(0);
        generator.portal("timo", "single_biome/basalt_deltas")
                .block(BASALT)
                .dim(_ -> "timo:single_biome/basalt_deltas")
                .r(96)
                .g(96)
                .b(96);
        generator.portal("timo", "single_biome/cherry_grove")
                .block(CHERRY_LEAVES)
                .dim(_ -> "timo:single_biome/cherry_grove")
                .r(255)
                .g(102)
                .b(178);
        generator.portal("timo", "single_biome/deep_frozen_ocean")
                .block(BLUE_ICE)
                .dim(_ -> "timo:single_biome/deep_frozen_ocean")
                .r(0)
                .g(0)
                .b(102);
        generator.portal("timo", "single_biome/deep_lukewarm_ocean")
                .block(CONCRETE.lightBlue())
                .dim(_ -> "timo:single_biome/deep_lukewarm_ocean")
                .r(0)
                .g(204)
                .b(204);
        generator.portal("timo", "single_biome/flower_forest")
                .block(OAK_LEAVES)
                .dim(_ -> "timo:single_biome/flower_forest")
                .r(0)
                .g(104)
                .b(3);
        generator.portal("timo", "single_biome/mushroom_fields_brown")
                .block(BROWN_MUSHROOM_BLOCK)
                .dim(_ -> "timo:single_biome/mushroom_fields")
                .r(153)
                .g(76)
                .b(0);
        generator.portal("timo", "single_biome/mushroom_fields_red")
                .block(RED_MUSHROOM_BLOCK)
                .dim(_ -> "timo:single_biome/mushroom_fields")
                .r(255)
                .g(0)
                .b(0);
        generator.portal("timo", "single_biome/soul_sand_valley")
                .block(SOUL_SAND)
                .dim(_ -> "timo:single_biome/soul_sand_valley")
                .r(54)
                .g(34)
                .b(0);
        generator.portal("timo", "single_biome/swamp")
                .block(SLIME_BLOCK)
                .dim(_ -> "timo:single_biome/swamp")
                .r(51)
                .g(51)
                .b(0);
        generator.portal("timo", "single_biome/warm_ocean_brain")
                .block(BRAIN_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(0)
                .b(127);
        generator.portal("timo", "single_biome/warm_ocean_bubble")
                .block(BUBBLE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(153)
                .g(0)
                .b(153);
        generator.portal("timo", "single_biome/warm_ocean_fire")
                .block(FIRE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(51)
                .b(51);
        generator.portal("timo", "single_biome/warm_ocean_horn")
                .block(HORN_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(255)
                .b(0);
        generator.portal("timo", "single_biome/warm_ocean_tube")
                .block(TUBE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(0)
                .g(0)
                .b(204);
    }
}
