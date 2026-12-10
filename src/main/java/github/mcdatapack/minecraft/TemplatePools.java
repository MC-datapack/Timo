package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

public class TemplatePools {
    public static void generateTemplatePools(Generator generator) {
        generator.templatePool("patrick", "airplane")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/middle"));
        generator.templatePool("patrick", "con_middle_back")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/back"));
        generator.templatePool("patrick", "con_middle_front")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/front"));
        generator.templatePool("patrick", "con_wing_l")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/wing_l"));
        generator.templatePool("patrick", "con_wing_r")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:airplane/wing_r"));
        generator.templatePool("patrick", "pillage_ship")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:pillage_ship"));
        generator.templatePool("patrick", "portal")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:portal"));
        generator.templatePool("patrick", "redstone_chamber")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_2"));
        generator.templatePool("patrick", "redstone_chamber2")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_5"));
        generator.templatePool("patrick", "village_cherry")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/center"));
        generator.templatePool("patrick", "village_ship")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:village_ship"));
        generator.templatePool("patrick", "cherry/farm")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/farm"));
        generator.templatePool("patrick", "cherry/house")
                .addElement(50, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/house_1"))
                .addElement(50, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/house_2"))
                .addElement(25, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/fletcher"))
                .addElement(25, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/shepherd"))
                .addElement(25, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/butcher"))
                .addElement(25, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/cartographer"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/armorer"))
                .addElement(20, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/fisher"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/mason"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/tannery"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/temple"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/toolsmith"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/weaponsmith"));
        generator.templatePool("patrick", "cherry/streets")
                .addElement(55, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/street", _ -> "empty", "terrain_matching"))
                .addElement(30, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/curve", _ -> "empty", "terrain_matching"))
                .addElement(20, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/3_crossing", _ -> "empty", "terrain_matching"))
                .addElement(15, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:cherry/4_crossing", _ -> "empty", "terrain_matching"));
        generator.templatePool("patrick", "dungeons/shulker_color")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/default"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/black"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/blue"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/brown"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/cyan"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/gray"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/green"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/light_blue"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/light_gray"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/lime"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/magenta"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/orange"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/pink"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/purple"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/red"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/white"))
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/yellow"));
        generator.templatePool("patrick", "dungeons/shulker")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/shulker/start"));
        generator.templatePool("patrick", "dungeons/wither_skeleton")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:dungeons/wither_skeleton"));
        generator.templatePool("patrick", "redstone_chamber/con1_2")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_1"));
        generator.templatePool("patrick", "redstone_chamber/con2_3")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_3"));
        generator.templatePool("patrick", "redstone_chamber/con4_5")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_4"));
        generator.templatePool("patrick", "redstone_chamber/con5_6")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_6"));
        generator.templatePool("patrick", "redstone_chamber/con6_7")
                .addElement(1, new Generator.TemplatePoolGenerator.SingePoolElement(_ -> "patrick:redstone_chamber/redstone_chamber_7"));
    }
}
