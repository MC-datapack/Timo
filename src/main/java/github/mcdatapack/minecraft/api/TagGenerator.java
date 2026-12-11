package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

public class TagGenerator extends Generator.TypedGenerator {
    private final TagType type;
    private boolean replace = false;
    private final List<Items.VersionId> tags = new ArrayList<>();
    private final List<Items.VersionId> items = new ArrayList<>();
    private final List<Items.VersionId> optionalTags = new ArrayList<>();
    private final List<Items.VersionId> optionalItems = new ArrayList<>();

    protected TagGenerator(TagType type, OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        this.type = type;
        if (type.minVersion > generator.minVersion().getDataPackVersion())
            generator.registerOverlay(type.minVersion);
        if (type.changesWithVersion != -1)
            generator.registerOverlay(type.changesWithVersion);
    }

    public TagGenerator replace() {
        replace = true;
        return this;
    }

    public TagGenerator addTag(Items.VersionId tag) {
        tags.add(tag);
        return this;
    }

    public TagGenerator add(Items.VersionId item) {
        items.add(item);
        return this;
    }

    public TagGenerator addOptionalTag(Items.VersionId tag) {
        optionalTags.add(tag);
        return this;
    }

    public TagGenerator addOptional(Items.VersionId item) {
        optionalItems.add(item);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "tags/" + type.infix.id(version);
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        object.addProperty("replace", replace);
        JsonArray values = new JsonArray();
        for (Items.VersionId tag : tags)
            values.add("#" + identifier(tag, version));
        for (Items.VersionId optionalTag : optionalTags) {
            JsonObject optional = new JsonObject();
            optional.addProperty("id", "#" + identifier(optionalTag, version));
            optional.addProperty("required", false);
            values.add(optional);
        }
        for (Items.VersionId item : items)
            values.add(identifier(item, version));
        for (Items.VersionId optionalItem : optionalItems) {
            JsonObject optional = new JsonObject();
            optional.addProperty("id", identifier(optionalItem, version));
            optional.addProperty("required", false);
            values.add(optional);
        }
        object.add("values", values);
        return object;
    }

    public enum TagType {
        BANNER_PATTERN(_ -> "banner_pattern", 10),
        BLOCK(v -> v < 43 ? "blocks" : "block", 1, 43),
        BLOCK_SOUND_SET(_ -> "block_sound_set", 123),
        DAMAGE_TYPE(_ -> "damage_type", 12),
        DIALOG(_ -> "dialog", 77),
        ENCHANTMENT(_ -> "enchantment", 39),
        ENTITY_TYPE(v -> v < 43 ? "entity_types" : "entity_type", 4, 43),
        FLUID(v -> v < 43 ? "fluids" : "fluid", 1, 43),
        FUNCTION(v -> v < 45 ? "functions" : "function", 4, 45),
        GAME_EVENT(v -> v < 43 ? "game_events" : "game_event", 7, 43),
        INSTRUMENT(_ -> "instrument", 10),
        ITEM(v -> v < 43 ? "items" : "item", 1, 43),
        PAINTING_VARIANT(_ -> "painting_variant", 10),
        POINT_OF_INTEREST_TYPE(_ -> "point_of_interes_type", 10),
        POTION(_ -> "potion", 8),
        TIMELINE(_ -> "timeline", 93),
        VILLAGER_TRADE(_ -> "villager_trade", 95),
        WORLDGEN_BIOME(_ -> "worldgen/biome", 8),
        WORLDGEN_FEATURE(_ -> "worldgen/feature", 101),
        WORLDGEN_FLAT_LEVEL_GENERATOR_PRESET(_ -> "worldgen/flat_level_generator_preset", 10),
        WORLDGEN_STRUCTURE(_ -> "worldgen/structure", 8),
        WORLDGEN_WORLD_PRESET(_ -> "worldgen/world_preset", 10);

        private final Items.VersionId infix;
        private final int minVersion;
        private final int changesWithVersion;

        TagType(Items.VersionId infix, int minVersion, int changesWithVersion) {
            this.infix = infix;
            this.minVersion = minVersion;
            this.changesWithVersion = changesWithVersion;
        }

        TagType(Items.VersionId infix, int minVersion) {
            this.infix = infix;
            this.minVersion = minVersion;
            this.changesWithVersion = -1;
        }
    }
}