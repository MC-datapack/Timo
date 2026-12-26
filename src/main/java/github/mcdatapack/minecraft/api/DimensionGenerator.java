package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

public class DimensionGenerator extends Generator.TypedGenerator {
    private Items.VersionId dimensionType;
    private DimensionGen generator;

    protected DimensionGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public DimensionGenerator dimensionType(Items.VersionId type) {
        dimensionType = type;
        return this;
    }

    public DimensionGenerator generator(DimensionGen generator) {
        this.generator = generator;
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "dimension";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 6)
            throw new IllegalArgumentException("Dimension requires 1.16.2");
        JsonObject object = new JsonObject();
        object.addProperty("type", identifier(dimensionType, version));
        object.add("generator", generator.getJson(this, version));
        return object;
    }

    public record DimensionGen(Items.VersionId type, Items.VersionId settings, BiomeSource biomeSource) {
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier(type, version));
            object.addProperty("settings", generator.identifier(settings, version));
            object.add("biome_source", biomeSource.getJson(generator, version));
            return object;
        }
    }

    public interface BiomeSource {
        JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version);
    }

    public record FixedBiomeSource(Items.VersionId biome) implements BiomeSource {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("fixed", version));
            object.addProperty("biome", generator.identifier(biome, version));
            return object;
        }
    }

    public record NoiseBiomeSource(Pair<Items.VersionId, NoiseConfig>... biomes) implements BiomeSource {
        public record NoiseConfig(double temperature, double humidity, double continentalness, double erosion,
                                  double weirdness, double depth, double offset) {
            public JsonObject getJson(OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("temperature", temperature);
                object.addProperty("humidity", humidity);
                object.addProperty("continentalness", continentalness);
                object.addProperty("erosion", erosion);
                object.addProperty("weirdness", weirdness);
                object.addProperty("depth", depth);
                object.addProperty("offset", offset);
                return object;
            }
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("multi_noise", version));
            JsonArray biomes = new JsonArray();
            for (Pair<Items.VersionId, NoiseConfig> pair : this.biomes) {
                JsonObject entry = new JsonObject();
                entry.addProperty("biome", generator.identifier(pair.first(), version));
                entry.add("parameters", pair.second().getJson(version));
                biomes.add(entry);
            }
            object.add("biomes", biomes);
            return object;
        }
    }
}