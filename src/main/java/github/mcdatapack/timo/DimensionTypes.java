package github.mcdatapack.timo;

import github.mcdatapack.timo.api.Generator;

import static github.mcdatapack.timo.Main.*;

public class DimensionTypes {
    public static void generateDimensionTypes(Generator generator) {
        generator.dimensionType("timo", "rich", Generator.Range.from(STRUCTURE))
                .piglinSafe()
                .respawnAnchers()
                .ceiling()
                .coordinateScale(10)
                .ambientLight(1)
                .logicalHeight(4064)
                .infiniburn(_ -> "infiniburn_end")
                .minY(-2032)
                .height(4064)
                .monsterSpawnLightLevel(0)
                .monsterSpawnBlockLightLimit(0);
    }
}
