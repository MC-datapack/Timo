package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.List;

public class PlacedFeatureGenerator extends Generator.TypedGenerator {
    private Items.VersionId configuredFeature;
    private final List<PlacementModifier> placementModifiers = new ArrayList<>();

    protected PlacedFeatureGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public PlacedFeatureGenerator configuredFeature(Items.VersionId id) {
        configuredFeature = id;
        return this;
    }

    public PlacedFeatureGenerator addPlacementModifier(PlacementModifier modifier) {
        placementModifiers.add(modifier);
        if (modifier instanceof SaplingWouldSurvivePlacementModifier) {
            generator.registerOverlay(115);
            generator.registerOverlay(119);
        }
        if (modifier instanceof RandomOffsetPlacementModifier) {
            generator.registerOverlay(109);
        }
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/placed_feature";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 8)
            throw new IllegalArgumentException("Placed features require 1.18");
        JsonObject object = new JsonObject();
        object.addProperty("feature", identifier(configuredFeature, version));
        JsonArray placement = new JsonArray();
        for (PlacementModifier modifier : placementModifiers)
            placement.add(modifier.getJson(this, version));
        object.add("placement", placement);
        return object;
    }

    public interface PlacementModifier {
        JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version);
    }

    public record BiomePlacementModifier() implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("biome", version));
            return object;
        }
    }

    public record InSquarePlacementModifier() implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("in_square", version));
            return object;
        }
    }

    public record RaritiyFilterPlacementModifier(int chance) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("rarity_filter", version));
            object.addProperty("chance", chance);
            return object;
        }
    }

    public record HeightmapPlacementModifier(Heightmap map) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("heightmap", version));
            object.addProperty("heightmap", map.name());
            return object;
        }
    }

    public record WeightedCountPlacementModifier(WeightedListEntry... distribution) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("count", version));
            JsonObject count = new JsonObject();
            count.addProperty("type", generator.identifier("weighted_list", version));
            JsonArray distribution = new JsonArray();
            for (WeightedListEntry listEntry : this.distribution) {
                JsonObject entry = new JsonObject();
                entry.addProperty("data", listEntry.data);
                entry.addProperty("weight", listEntry.weight);
                distribution.add(entry);
            }
            count.add("distribution", distribution);
            object.add("count", count);
            return object;
        }

        public record WeightedListEntry(int data, int weight) {
        }
    }

    public record CountPlacementModifier(int count) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("count", version));
            object.addProperty("count", count);
            return object;
        }
    }

    public record SaplingWouldSurvivePlacementModifier(Items.VersionId sapling) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("block_predicate_filter", version));
            JsonObject predicate = new JsonObject();
            predicate.addProperty("type", generator.identifier("would_survive", version));
            if (version.getDataPackVersion() < 115) {
                JsonObject state = new JsonObject();
                state.addProperty("Name", generator.identifier(sapling, version));
                JsonObject properties = new JsonObject();
                properties.addProperty("stage", "0");
                state.add("Properties", properties);
                predicate.add("state", state);
            } else if (version.getDataPackVersion() < 119) {
                JsonObject state = new JsonObject();
                state.addProperty("id", generator.identifier(sapling, version));
                JsonObject properties = new JsonObject();
                properties.addProperty("stage", "0");
                state.add("properties", properties);
                predicate.add("state", state);
            } else {
                predicate.addProperty("state", generator.identifier(sapling, version));
            }
            object.add("predicate", predicate);
            return object;
        }
    }

    public record ReplaceablePlacementModifier() implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("block_predicate_filter", version));
            JsonObject predicate = new JsonObject();
            predicate.addProperty("type", generator.identifier("replaceable", version));
            object.add("predicate", predicate);
            return object;
        }
    }

    public record SurfaceWaterDepthFilterPlacementModifier(int maxDepth) implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("surface_water_depth_filter", version));
            object.addProperty("max_water_depth", maxDepth);
            return object;
        }
    }

    public record RandomOffsetPlacementModifier(Trapezoid xzSpread, Trapezoid ySpread) implements PlacementModifier {
        public record Trapezoid(int min, int max, int plateau) {}

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            if (version.getDataPackVersion() < 109) {
                object.addProperty("type", generator.identifier("random_offset", version));
                JsonObject xz = new JsonObject();
                xz.addProperty("type", generator.identifier("trapezoid", version));
                xz.addProperty("min", xzSpread.min);
                xz.addProperty("max", xzSpread.max);
                xz.addProperty("plateau", xzSpread.plateau);
                object.add("xz_spread", xz);
                JsonObject y = new JsonObject();
                y.addProperty("type", generator.identifier("trapezoid", version));
                y.addProperty("min", ySpread.min);
                y.addProperty("max", ySpread.max);
                y.addProperty("plateau", ySpread.plateau);
                object.add("y_spread", y);
            } else {
                object.addProperty("type", generator.identifier("offset", version));
                JsonObject xz = new JsonObject();
                xz.addProperty("type", generator.identifier("trapezoid", version));
                xz.addProperty("min", xzSpread.min);
                xz.addProperty("max", xzSpread.max);
                xz.addProperty("plateau", xzSpread.plateau);
                object.add("x", xz);
                object.add("z", xz);
                JsonObject y = new JsonObject();
                y.addProperty("type", generator.identifier("trapezoid", version));
                y.addProperty("min", ySpread.min);
                y.addProperty("max", ySpread.max);
                y.addProperty("plateau", ySpread.plateau);
                object.add("y", y);
            }
            return object;
        }
    }

    public record AirPlacementModifier() implements PlacementModifier {
        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("block_predicate_filter", version));
            JsonObject predicate = new JsonObject();
            predicate.addProperty("type", generator.identifier("matching_blocks", version));
            predicate.addProperty("blocks", generator.identifier("air", version));
            object.add("predicate", predicate);
            return object;
        }
    }
}