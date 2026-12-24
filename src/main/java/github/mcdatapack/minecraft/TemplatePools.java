package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.TemplatePoolGenerator;

import java.util.List;

import static github.mcdatapack.minecraft.Main.*;

public class TemplatePools {
    public static void generateTemplatePools(Generator generator) {
        generator.templatePool("patrick", "airplane", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:airplane/middle", _ -> "patrick:airplane", "rigid"
                ));
        generator.templatePool("patrick", "con_middle_back", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/back"));
        generator.templatePool("patrick", "con_middle_front", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/front"));
        generator.templatePool("patrick", "con_wing_l", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/wing_l"));
        generator.templatePool("patrick", "con_wing_r", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/wing_r"));
        generator.templatePool("patrick", "pillage_ship", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:pillage_ship"));
        generator.templatePool("patrick", "portal", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:portal"));
        generator.templatePool("patrick", "redstone_chamber", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_2"));
        generator.templatePool("patrick", "redstone_chamber2", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_5"));
        generator.templatePool("patrick", "village_ship", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:village_ship"));
        generator.templatePool("patrick", "village_cherry", Generator.Range.from(CHERRY))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/center"));
        generator.templatePool("patrick", "cherry/farm", Generator.Range.from(CHERRY))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/farm"));
        generator.templatePool("patrick", "cherry/house", Generator.Range.from(CHERRY))
                .addElement(50, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/house_1"))
                .addElement(50, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/house_2"))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/fletcher"))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/shepherd"))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/butcher"))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/cartographer"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/armorer"))
                .addElement(20, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/fisher"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/mason"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/tannery"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/temple"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/toolsmith"))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/weaponsmith"));
        generator.templatePool("patrick", "cherry/streets", Generator.Range.from(CHERRY))
                .addElement(55, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/straight_1",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ))
                .addElement(55, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/straight_2",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/curve_1",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/curve_2",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ))
                .addElement(40, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/3_crossing",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/4_crossing",
                        _ -> "patrick:cherry/streets", "terrain_matching"
                ));
        generator.templatePool("patrick", "cherry/decor", Generator.Range.from(CHERRY))
                .addElement(5, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/lamp"))
                .addElement(3, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/bench"));
        generator.templatePool("patrick", "dungeons/shulker", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/white", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/gray", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/light_gray", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/black", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/brown", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/red", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/orange", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/magenta", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/purple", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/pink", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/lime", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/green", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/cyan", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/blue", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/light_blue", "rigid"
                ))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:dungeons/shulker", _ -> "patrick:shulker/yellow", "rigid"
                ));
        generator.templatePool("patrick", "dungeons/wither_skeleton", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/wither_skeleton"));
        generator.templatePool("patrick", "redstone_chamber/con1_2", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_1"));
        generator.templatePool("patrick", "redstone_chamber/con2_3", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_3"));
        generator.templatePool("patrick", "redstone_chamber/con4_5", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_4"));
        generator.templatePool("patrick", "redstone_chamber/con5_6", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_6"));
        generator.templatePool("patrick", "redstone_chamber/con6_7", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_7"));
        generator.templatePool("patrick", "village_swamp", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/center"));
        generator.templatePool("patrick", "swamp/farm", Generator.Range.from(STRUCTURE))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/farm"));
        generator.templatePool("patrick", "swamp/house", Generator.Range.from(STRUCTURE))
                .addElement(50, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/house_1", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(50, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/house_2", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/fletcher", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/shepherd", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/butcher", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(25, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/cartographer", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/armorer", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(20, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/fisher", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/mason", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/tannery", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/temple", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/toolsmith", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/weaponsmith", _ -> "patrick:swamp/houses", "rigid"
                ))
                .addElement(15, new TemplatePoolGenerator.SingePoolElement(
                        _ -> "patrick:swamp/houses/library", _ -> "patrick:swamp/houses", "rigid"
                ));
        generator.templatePool("patrick", "swamp/streets", Generator.Range.from(STRUCTURE))
                .addElement(55, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/straight_1",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ))
                .addElement(55, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/straight_2",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/curve_1",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/curve_2",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ))
                .addElement(40, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/3_crossing",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ))
                .addElement(30, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/streets/4_crossing",
                        _ -> "patrick:swamp/streets", "terrain_matching"
                ));
        generator.templatePool("patrick", "swamp/decor", Generator.Range.from(STRUCTURE))
                .addElement(8, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/decor/lamp"))
                .addElement(2, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/decor/mushroom_red"))
                .addElement(3, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:swamp/decor/mushroom_brown"));
        generator.templatePool("patrick", "camps/crimson", Generator.Range.from(CAMPS))
                .addElement(5, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/crimson_1"))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/crimson_2"));
        generator.templatePool("patrick", "camps/warped", Generator.Range.from(CAMPS))
                .addElement(5, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/warped_1"))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/warped_2"));
        generator.templatePool("patrick", "camps/soul", Generator.Range.from(CAMPS))
                .addElement(5, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/soul_1"))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/soul_2"));
        generator.templatePool("patrick", "camps/end", Generator.Range.from(CAMPS))
                .addElement(5, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/end_1"))
                .addElement(1, new TemplatePoolGenerator.SingePoolElement(_ -> "patrick:camps/end_2"));
    }
}
