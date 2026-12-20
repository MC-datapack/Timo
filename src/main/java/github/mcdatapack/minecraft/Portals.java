package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.DIMENSIONS;

public class Portals {
    public static void generatePortals(Generator generator) {
        generator.portal("timo", "rich", Generator.Range.from(DIMENSIONS))
                .block(NETHERITE_BLOCK)
                .dim(_ -> "timo:rich")
                .r(34)
                .g(204)
                .b(0);
        generator.portal("timo", "single_biome/badlands", Generator.Range.from(DIMENSIONS))
                .block(DYED_TERRACOTTA.brown())
                .dim(_ -> "timo:single_biome/badlands")
                .r(34)
                .g(204)
                .b(0);
        generator.portal("timo", "single_biome/basalt_deltas", Generator.Range.from(DIMENSIONS))
                .block(BASALT)
                .dim(_ -> "timo:single_biome/basalt_deltas")
                .r(96)
                .g(96)
                .b(96);
        generator.portal("timo", "single_biome/cherry_grove", Generator.Range.from(DIMENSIONS))
                .block(CHERRY_LEAVES)
                .dim(_ -> "timo:single_biome/cherry_grove")
                .r(255)
                .g(102)
                .b(178);
        generator.portal("timo", "single_biome/deep_frozen_ocean", Generator.Range.from(DIMENSIONS))
                .block(BLUE_ICE)
                .dim(_ -> "timo:single_biome/deep_frozen_ocean")
                .r(0)
                .g(0)
                .b(102);
        generator.portal("timo", "single_biome/deep_lukewarm_ocean", Generator.Range.from(DIMENSIONS))
                .block(CONCRETE.lightBlue())
                .dim(_ -> "timo:single_biome/deep_lukewarm_ocean")
                .r(0)
                .g(204)
                .b(204);
        generator.portal("timo", "single_biome/flower_forest", Generator.Range.from(DIMENSIONS))
                .block(OAK_LEAVES)
                .dim(_ -> "timo:single_biome/flower_forest")
                .r(0)
                .g(104)
                .b(3);
        generator.portal("timo", "single_biome/mushroom_fields_brown", Generator.Range.from(DIMENSIONS))
                .block(BROWN_MUSHROOM_BLOCK)
                .dim(_ -> "timo:single_biome/mushroom_fields")
                .r(153)
                .g(76)
                .b(0);
        generator.portal("timo", "single_biome/mushroom_fields_red", Generator.Range.from(DIMENSIONS))
                .block(RED_MUSHROOM_BLOCK)
                .dim(_ -> "timo:single_biome/mushroom_fields")
                .r(255)
                .g(0)
                .b(0);
        generator.portal("timo", "single_biome/soul_sand_valley", Generator.Range.from(DIMENSIONS))
                .block(SOUL_SAND)
                .dim(_ -> "timo:single_biome/soul_sand_valley")
                .r(54)
                .g(34)
                .b(0);
        generator.portal("timo", "single_biome/swamp", Generator.Range.from(DIMENSIONS))
                .block(SLIME_BLOCK)
                .dim(_ -> "timo:single_biome/swamp")
                .r(51)
                .g(51)
                .b(0);
        generator.portal("timo", "single_biome/warm_ocean_brain", Generator.Range.from(DIMENSIONS))
                .block(BRAIN_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(0)
                .b(127);
        generator.portal("timo", "single_biome/warm_ocean_bubble", Generator.Range.from(DIMENSIONS))
                .block(BUBBLE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(153)
                .g(0)
                .b(153);
        generator.portal("timo", "single_biome/warm_ocean_fire", Generator.Range.from(DIMENSIONS))
                .block(FIRE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(51)
                .b(51);
        generator.portal("timo", "single_biome/warm_ocean_horn", Generator.Range.from(DIMENSIONS))
                .block(HORN_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(255)
                .g(255)
                .b(0);
        generator.portal("timo", "single_biome/warm_ocean_tube", Generator.Range.from(DIMENSIONS))
                .block(TUBE_CORAL_BLOCK)
                .dim(_ -> "timo:single_biome/warm_ocean")
                .r(0)
                .g(0)
                .b(204);
    }
}
