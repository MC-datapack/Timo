package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;

public class Structures {
    public static void generateStructures(Generator generator) {
        generator.jigsawStructure("patrick", "airplane")
                .generatesIn(_ -> "#minecraft:end")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:airplane")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.UniformHeight(
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(100),
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(200)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "pillage_ship")
                .generatesIn(_ -> "#minecraft:ocean")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:pillage_ship")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.AbsoluteHeight(-3))
                .maxDistanceFromCenter(48)
                .useExpansionHack()
                .projectStartToHeightmap(Generator.Heightmap.WORLD_SURFACE);
        generator.jigsawStructure("patrick", "portal")
                .generatesIn(_ -> "#minecraft:all_biomes_without_ocean")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:portal")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(48)
                .projectStartToHeightmap(Generator.Heightmap.WORLD_SURFACE_WG);
        generator.jigsawStructure("patrick", "redstone_chamber")
                .generatesIn(_ -> "#minecraft:all_biomes")
                .step(Generator.DecorationStep.TOP_LAYER_MODIFICATION)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:redstone_chamber")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.UniformHeight(
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(-50),
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(0)
                ))
                .maxDistanceFromCenter(128);
        generator.jigsawStructure("patrick", "redstone_chamber2")
                .generatesIn(_ -> "#minecraft:all_biomes")
                .step(Generator.DecorationStep.TOP_LAYER_MODIFICATION)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:redstone_chamber2")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.UniformHeight(
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(-50),
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(0)
                ))
                .maxDistanceFromCenter(128);
        generator.jigsawStructure("patrick", "village_cherry")
                .generatesIn(_ -> "cherry_grove")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:village_cherry")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(116)
                .projectStartToHeightmap(Generator.Heightmap.WORLD_SURFACE);
        generator.jigsawStructure("patrick", "village_ship")
                .generatesIn(_ -> "#minecraft:ocean")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:village_ship")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.AbsoluteHeight(-3))
                .maxDistanceFromCenter(48)
                .useExpansionHack()
                .projectStartToHeightmap(Generator.Heightmap.WORLD_SURFACE);
        generator.jigsawStructure("patrick", "dungeons/shulker")
                .generatesIn(_ -> "#minecraft:end")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:dungeons/shulker")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.UniformHeight(
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(45),
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(64)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "dungeons/wither_skeleton")
                .generatesIn(_ -> "#minecraft:nether")
                .step(Generator.DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(Generator.JigsawStructureGenerator.TerrainAdaption.ENCAPSULATE)
                .startPool(_ -> "patrick:dungeons/wither_skeleton")
                .size(7)
                .startHeight(new Generator.JigsawStructureGenerator.UniformHeight(
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(0),
                        new Generator.JigsawStructureGenerator.AbsoluteHeight(95)
                ))
                .maxDistanceFromCenter(116);
    }
}
