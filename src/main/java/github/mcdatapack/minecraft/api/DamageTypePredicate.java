package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.Optional;

public record DamageTypePredicate(Optional<EntityPredicate> directEntity, Optional<EntityPredicate> sourceEntity, DamageTypeTag... tags) {
    public void registerOverlays(OverlayAccess generator) {
        Optional<EntityPredicate> predicate = directEntity.or(() -> sourceEntity);
        predicate.ifPresent(entityPredicate -> entityPredicate.registerOverlays(generator));
        for (DamageTypeTag tag : tags)
            tag.registerOverlays(generator);
    }

    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (directEntity.isPresent())
            object.add("direct_entity", directEntity.get().getJson(generator, version));
        if (sourceEntity.isPresent())
            object.add("source_entity", sourceEntity.get().getJson(generator, version));
        if (tags.length > 0) {
            JsonArray tags = new JsonArray();
            for (DamageTypeTag tag : this.tags)
                tags.add(tag.getJson(generator, version));
            object.add("tags", tags);
        }
        return object;
    }

    public interface DamageTypeTag {
        void registerOverlays(OverlayAccess generator);

        JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version);
    }

    public record IdDamageTypeTag(Items.VersionId id, boolean expected) implements DamageTypeTag {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("id", generator.identifier(id, version));
            object.addProperty("expected", expected);
            return object;
        }
    }

    public record TagDamageTypeTag(Items.VersionId tag, boolean expected) implements DamageTypeTag {
        @Override
        public void registerOverlays(OverlayAccess generator) {
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("id", "#" + generator.identifier(tag, version));
            object.addProperty("expected", expected);
            return object;
        }
    }
}