package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.DecorationStep;
import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.Heightmap;
import github.mcdatapack.minecraft.api.JigsawStructureGenerator;

import static github.mcdatapack.minecraft.Main.*;

public class Structures {
    public static void generateStructures(Generator generator) {
        generator.jigsawStructure("patrick", "airplane", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:end")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:airplane")
                .size(7)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(100),
                        new JigsawStructureGenerator.AbsoluteHeight(200)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "pillage_ship", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:ocean")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:pillage_ship")
                .size(7)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(-3))
                .maxDistanceFromCenter(48)
                .useExpansionHack()
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG);
        generator.jigsawStructure("patrick", "portal", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:all_biomes_without_ocean")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:portal")
                .size(7)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(48)
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG);
        generator.jigsawStructure("patrick", "redstone_chamber", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:all_biomes")
                .step(DecorationStep.TOP_LAYER_MODIFICATION)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:redstone_chamber")
                .size(7)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(-50),
                        new JigsawStructureGenerator.AbsoluteHeight(0)
                ))
                .maxDistanceFromCenter(128);
        generator.jigsawStructure("patrick", "redstone_chamber2", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:all_biomes")
                .step(DecorationStep.TOP_LAYER_MODIFICATION)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:redstone_chamber2")
                .size(7)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(-50),
                        new JigsawStructureGenerator.AbsoluteHeight(0)
                ))
                .maxDistanceFromCenter(128);
        generator.jigsawStructure("patrick", "village_cherry", Generator.Range.from(CHERRY))
                .generatesIn(_ -> "cherry_grove")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:village_cherry")
                .size(7)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(116)
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG)
                .useExpansionHack();
        generator.jigsawStructure("patrick", "village_ship", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:ocean")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.NONE)
                .startPool(_ -> "patrick:village_ship")
                .size(7)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(-3))
                .maxDistanceFromCenter(48)
                .useExpansionHack()
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG);
        generator.jigsawStructure("patrick", "dungeons/shulker", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:end")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:dungeons/shulker")
                .size(7)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(45),
                        new JigsawStructureGenerator.AbsoluteHeight(64)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "dungeons/wither_skeleton", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "#minecraft:nether")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.ENCAPSULATE)
                .startPool(_ -> "patrick:dungeons/wither_skeleton")
                .size(7)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(0),
                        new JigsawStructureGenerator.AbsoluteHeight(95)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "village_swamp", Generator.Range.from(STRUCTURE))
                .generatesIn(_ -> "swamp")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:village_swamp")
                .size(7)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(116)
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG)
                .useExpansionHack();
        generator.jigsawStructure("patrick", "camps/crimson", Generator.Range.from(CAMPS))
                .generatesIn(_ -> "minecraft:crimson_forest")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:camps/crimson")
                .size(1)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(40),
                        new JigsawStructureGenerator.AbsoluteHeight(70)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "camps/warped", Generator.Range.from(CAMPS))
                .generatesIn(_ -> "minecraft:warped_forest")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:camps/warped")
                .size(1)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(40),
                        new JigsawStructureGenerator.AbsoluteHeight(70)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "camps/soul_sand_valley", Generator.Range.from(CAMPS))
                .generatesIn(_ -> "minecraft:soul_sand_valley")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:camps/soul")
                .size(1)
                .startHeight(new JigsawStructureGenerator.UniformHeight(
                        new JigsawStructureGenerator.AbsoluteHeight(40),
                        new JigsawStructureGenerator.AbsoluteHeight(70)
                ))
                .maxDistanceFromCenter(116);
        generator.jigsawStructure("patrick", "camps/end", Generator.Range.from(CAMPS))
                .generatesIn(_ -> "minecraft:end_highlands")
                .step(DecorationStep.SURFACE_STRUCTURES)
                .terrainAdaption(JigsawStructureGenerator.TerrainAdaption.BEARD_THIN)
                .startPool(_ -> "patrick:camps/end")
                .size(1)
                .startHeight(new JigsawStructureGenerator.AbsoluteHeight(0))
                .maxDistanceFromCenter(116)
                .projectStartToHeightmap(Heightmap.WORLD_SURFACE_WG);
    }
}
