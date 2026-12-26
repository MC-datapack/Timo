package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

import static github.mcdatapack.minecraft.Main.CAMEL;
import static github.mcdatapack.minecraft.Main.CAMPS;

public class NbtFileCopiers {
    public static void copyNbtFiles(Generator generator) {
        generator.nbt("patrick", "portal")
                .nbtFile("nbt_source_files/portal.nbt");
        generator.nbt("patrick", "pillage_ship")
                .nbtFile("nbt_source_files/pillage_ship.nbt");
        generator.nbt("patrick", "ship_bottom")
                .nbtFile("nbt_source_files/ship_bottom.nbt");
        generator.nbt("patrick", "village_ship")
                .nbtFile("nbt_source_files/village_ship.nbt");
        generator.nbt("patrick", "airplane/back")
                .nbtFile("nbt_source_files/airplane/back.nbt");
        generator.nbt("patrick", "airplane/front")
                .nbtFile("nbt_source_files/airplane/front.nbt");
        generator.nbt("patrick", "airplane/middle")
                .nbtFile("nbt_source_files/airplane/middle.nbt");
        generator.nbt("patrick", "airplane/wing_l")
                .nbtFile("nbt_source_files/airplane/wing_l.nbt");
        generator.nbt("patrick", "airplane/wing_r")
                .nbtFile("nbt_source_files/airplane/wing_r.nbt");
        generator.nbt("patrick", "cherry/3_crossing", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/3_crossing.nbt");
        generator.nbt("patrick", "cherry/4_crossing", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/4_crossing.nbt");
        generator.nbt("patrick", "cherry/armorer", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/armorer.nbt");
        generator.nbt("patrick", "cherry/butcher", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/butcher.nbt");
        generator.nbt("patrick", "cherry/cartographer", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/cartographer.nbt");
        generator.nbt("patrick", "cherry/center", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/center.nbt");
        generator.nbt("patrick", "cherry/curve_1", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/curve_1.nbt");
        generator.nbt("patrick", "cherry/curve_2", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/curve_2.nbt");
        generator.nbt("patrick", "cherry/farm", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/farm.nbt");
        generator.nbt("patrick", "cherry/fisher", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/fisher.nbt");
        generator.nbt("patrick", "cherry/fletcher", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/fletcher.nbt");
        generator.nbt("patrick", "cherry/house_1", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/house_1.nbt");
        generator.nbt("patrick", "cherry/house_2", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/house_2.nbt");
        generator.nbt("patrick", "cherry/mason", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/mason.nbt");
        generator.nbt("patrick", "cherry/shepherd", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/shepherd.nbt");
        generator.nbt("patrick", "cherry/straight_1", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/straight_1.nbt");
        generator.nbt("patrick", "cherry/straight_2", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/straight_2.nbt");
        generator.nbt("patrick", "cherry/tannery", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/tannery.nbt");
        generator.nbt("patrick", "cherry/temple", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/temple.nbt");
        generator.nbt("patrick", "cherry/toolsmith", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/toolsmith.nbt");
        generator.nbt("patrick", "cherry/weaponsmith", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/weaponsmith.nbt");
        generator.nbt("patrick", "cherry/lamp", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/lamp.nbt");
        generator.nbt("patrick", "cherry/bench", Generator.Range.from(CAMEL))
                .nbtFile("nbt_source_files/cherry/bench.nbt");
        generator.nbt("patrick", "dungeons/wither_skeleton")
                .nbtFile("nbt_source_files/dungeons/wither_skeleton.nbt");
        generator.nbt("patrick", "dungeons/shulker")
                .nbtFile("nbt_source_files/dungeons/shulker.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_1")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chaber_1.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_2")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_2.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_3")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_3.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_4")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_4.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_5")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_5.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_6")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_6.nbt");
        generator.nbt("patrick", "redstone_chamber/redstone_chamber_7")
                .nbtFile("nbt_source_files/redstone_chamber/redstone_chamber_7.nbt");
        generator.nbt("patrick", "swamp/decor/lamp")
                .nbtFile("nbt_source_files/swamp/decor/lamp.nbt");
        generator.nbt("patrick", "swamp/decor/mushroom_brown")
                .nbtFile("nbt_source_files/swamp/decor/mushroom_brown.nbt");
        generator.nbt("patrick", "swamp/decor/mushroom_red")
                .nbtFile("nbt_source_files/swamp/decor/mushroom_red.nbt");
        generator.nbt("patrick", "swamp/houses/armorer")
                .nbtFile("nbt_source_files/swamp/houses/armorer.nbt");
        generator.nbt("patrick", "swamp/houses/butcher")
                .nbtFile("nbt_source_files/swamp/houses/butcher.nbt");
        generator.nbt("patrick", "swamp/houses/cartographer")
                .nbtFile("nbt_source_files/swamp/houses/cartographer.nbt");
        generator.nbt("patrick", "swamp/houses/fisher")
                .nbtFile("nbt_source_files/swamp/houses/fisher.nbt");
        generator.nbt("patrick", "swamp/houses/fletcher")
                .nbtFile("nbt_source_files/swamp/houses/fletcher.nbt");
        generator.nbt("patrick", "swamp/houses/house_1")
                .nbtFile("nbt_source_files/swamp/houses/house_1.nbt");
        generator.nbt("patrick", "swamp/houses/house_2")
                .nbtFile("nbt_source_files/swamp/houses/house_2.nbt");
        generator.nbt("patrick", "swamp/houses/library")
                .nbtFile("nbt_source_files/swamp/houses/library.nbt");
        generator.nbt("patrick", "swamp/houses/mason")
                .nbtFile("nbt_source_files/swamp/houses/mason.nbt");
        generator.nbt("patrick", "swamp/houses/shepherd")
                .nbtFile("nbt_source_files/swamp/houses/shepherd.nbt");
        generator.nbt("patrick", "swamp/houses/tannery")
                .nbtFile("nbt_source_files/swamp/houses/tannery.nbt");
        generator.nbt("patrick", "swamp/houses/temple")
                .nbtFile("nbt_source_files/swamp/houses/temple.nbt");
        generator.nbt("patrick", "swamp/houses/toolsmith")
                .nbtFile("nbt_source_files/swamp/houses/toolsmith.nbt");
        generator.nbt("patrick", "swamp/houses/weaponsmith")
                .nbtFile("nbt_source_files/swamp/houses/weaponsmith.nbt");
        generator.nbt("patrick", "swamp/streets/3_crossing")
                .nbtFile("nbt_source_files/swamp/streets/3_crossing.nbt");
        generator.nbt("patrick", "swamp/streets/4_crossing")
                .nbtFile("nbt_source_files/swamp/streets/4_crossing.nbt");
        generator.nbt("patrick", "swamp/streets/curve_1")
                .nbtFile("nbt_source_files/swamp/streets/curve_1.nbt");
        generator.nbt("patrick", "swamp/streets/curve_2")
                .nbtFile("nbt_source_files/swamp/streets/curve_2.nbt");
        generator.nbt("patrick", "swamp/streets/straight_1")
                .nbtFile("nbt_source_files/swamp/streets/straight_1.nbt");
        generator.nbt("patrick", "swamp/streets/straight_2")
                .nbtFile("nbt_source_files/swamp/streets/straight_2.nbt");
        generator.nbt("patrick", "swamp/center")
                .nbtFile("nbt_source_files/swamp/center.nbt");
        generator.nbt("patrick", "swamp/farm")
                .nbtFile("nbt_source_files/swamp/farm.nbt");
        generator.nbt("patrick", "camps/crimson_1", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/crimson_1.nbt");
        generator.nbt("patrick", "camps/crimson_2", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/crimson_2.nbt");
        generator.nbt("patrick", "camps/warped_1", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/warped_1.nbt");
        generator.nbt("patrick", "camps/warped_2", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/warped_2.nbt");
        generator.nbt("patrick", "camps/soul_1", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/soul_1.nbt");
        generator.nbt("patrick", "camps/soul_2", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/soul_2.nbt");
        generator.nbt("patrick", "camps/end_1", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/end_1.nbt");
        generator.nbt("patrick", "camps/end_2", Generator.Range.from(CAMPS))
                .nbtFile("nbt_source_files/camps/end_2.nbt");
    }
}
