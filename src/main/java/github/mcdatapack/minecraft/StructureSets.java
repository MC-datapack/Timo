package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Main.*;

public class StructureSets {
    public static void generateStructureSets(Generator generator) {
        generator.structureSet("patrick", "airplane", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:airplane")
                .salt(456246522)
                .frequency(.5f)
                .spacing(64)
                .separation(48);
        generator.structureSet("patrick", "ship", Generator.Range.from(STRUCTURE))
                .addStructure(3, _ -> "patrick:village_ship")
                .addStructure(1, _ -> "patrick:pillage_ship")
                .salt(13203245)
                .spacing(20)
                .separation(16);
        generator.structureSet("patrick", "portal", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:portal")
                .salt(896278634)
                .spacing(50)
                .separation(20);
        generator.structureSet("patrick", "redstone_chamber", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:redstone_chamber")
                .addStructure(1, _ -> "patrick:redstone_chamber2")
                .salt(654246274)
                .spacing(55)
                .separation(25);
        generator.structureSet("patrick", "village_cherry", Generator.Range.from(CHERRY))
                .addStructure(1, _ -> "patrick:village_cherry")
                .salt(678296455)
                .spacing(25)
                .separation(15);
        generator.structureSet("patrick", "dungeons/shulker", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:dungeons/shulker")
                .salt(45364532)
                .frequency(.125f)
                .spacing(40)
                .separation(32);
        generator.structureSet("patrick", "dungeons/wither_skeleton", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:dungeons/wither_skeleton")
                .salt(687978964)
                .spacing(40)
                .separation(32);
        generator.structureSet("patrick", "village_swamp", Generator.Range.from(STRUCTURE))
                .addStructure(1, _ -> "patrick:village_swamp")
                .salt(991434783)
                .spacing(25)
                .separation(15);
        generator.structureSet("patrick", "nether_camps", Generator.Range.from(CAMPS))
                .addStructure(1, _ -> "patrick:camps/warped")
                .addStructure(1, _ -> "patrick:camps/crimson")
                .addStructure(1, _ -> "patrick:camps/soul_sand_valley")
                .salt(496418629)
                .spacing(34)
                .separation(12);
        generator.structureSet("patrick", "end_camps", Generator.Range.from(CAMPS))
                .addStructure(1, _ -> "patrick:camps/end")
                .salt(914680821)
                .spacing(34)
                .separation(12);
    }
}
