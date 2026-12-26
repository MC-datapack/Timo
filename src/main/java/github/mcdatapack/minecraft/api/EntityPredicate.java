package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

public class EntityPredicate {
    private Optional<Items.VersionId> entityType = Optional.empty();
    private Optional<String> team = Optional.empty();
    private Optional<Items.VersionId> nbt = Optional.empty();
    private Optional<LocationPredicate> location = Optional.empty();
    private Optional<DistancePredicate> distance = Optional.empty();
    private Optional<Flags> flags = Optional.empty();
    private Optional<Map<Slot, ItemPredicate>> equipment = Optional.empty();
    private Optional<EntityPredicate> vehicle = Optional.empty();
    private Optional<EntityPredicate> passenger = Optional.empty();
    private Optional<LocationPredicate> steppingOn = Optional.empty();
    private Optional<EntityPredicate> targetEntity = Optional.empty();
    private Optional<Map<Items.VersionId, EffectPredicate>> effects = Optional.empty();
    private Optional<TypeSpecific> typeSpecific = Optional.empty();

    public EntityPredicate() {}

    public void registerOverlays(OverlayAccess generator) {
        generator.registerOverlay(102);
        location.ifPresent(location -> location.registerOverlays(generator));
        if (equipment.isPresent())
            for (ItemPredicate predicate : equipment.get().values())
                predicate.registerOverlays(generator);
        vehicle.ifPresent(vehicle -> vehicle.registerOverlays(generator));
        passenger.ifPresent(passenger -> passenger.registerOverlays(generator));
        steppingOn.ifPresent(location -> location.registerOverlays(generator));
        targetEntity.ifPresent(target -> target.registerOverlays(generator));
        typeSpecific.ifPresent(specific -> specific.registerOverlays(generator));
    }

    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (entityType.isPresent())
            object.addProperty(version.getDataPackVersion() < 102 ? "type" : generator.identifier("entity_type", version), generator.identifier(entityType.get(), version));
        if (team.isPresent())
            object.addProperty(version.getDataPackVersion() < 102 ? "team" : generator.identifier("team", version), team.get());
        if (nbt.isPresent())
            object.addProperty("nbt", nbt.get().id(version));
        if (location.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "location" : generator.identifier("location", version), location.get().getJson(generator, version));
        if (distance.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "distance" : generator.identifier("distance", version), distance.get().getJson(generator, version));
        if (flags.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "flags" : generator.identifier("flags", version), flags.get().getJson(generator, version));
        if (equipment.isPresent()) {
            JsonObject map = new JsonObject();
            for (Map.Entry<Slot, ItemPredicate> entry : equipment.get().entrySet())
                map.add(entry.getKey().id(version), entry.getValue().getJson(generator, version));
            object.add(version.getDataPackVersion() < 102 ? "equipment" : generator.identifier("equipment", version), map);
        }
        if (vehicle.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "vehicle" : generator.identifier("vehicle", version), vehicle.get().getJson(generator, version));
        if (passenger.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "passenger" : generator.identifier("passenger", version), passenger.get().getJson(generator, version));
        if (steppingOn.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "stepping_on" : generator.identifier("stepping_on", version), steppingOn.get().getJson(generator, version));
        if (targetEntity.isPresent())
            object.add(version.getDataPackVersion() < 102 ? "target_entity" : generator.identifier("target_entity", version), targetEntity.get().getJson(generator, version));
        if (effects.isPresent()) {
            JsonObject map = new JsonObject();
            for (Map.Entry<Items.VersionId, EffectPredicate> entry : effects.get().entrySet())
                map.add(generator.identifier(entry.getKey(), version), entry.getValue().getJson(generator, version));
            object.add(version.getDataPackVersion() < 102 ? "effects" : generator.identifier("effects", version), map);
        }
        if (typeSpecific.isPresent()) {
            if (version.index() < 10) {
                typeSpecific.get().addToJson(object, generator, version);
            } else if (version.getDataPackVersion() < 102)
                object.add("type_specific", typeSpecific.get().getJson(generator, version));
            else {
                String name = Arrays.stream(typeSpecific.get().getJson(generator, version).get("type").getAsString().split(":")).toList().getLast();
                object.add(generator.identifier("type_specific/" + name, version), typeSpecific.get().getJson(generator, version));
            }
        }
        return object;
    }

    public EntityPredicate entityType(Items.VersionId entityType) {
        this.entityType = Optional.of(entityType);
        return this;
    }

    public EntityPredicate team(String team) {
        this.team = Optional.of(team);
        return this;
    }

    public EntityPredicate nbt(Items.VersionId nbt) {
        this.nbt = Optional.of(nbt);
        return this;
    }

    public EntityPredicate location(LocationPredicate location) {
        this.location = Optional.of(location);
        return this;
    }

    public EntityPredicate distance(DistancePredicate distance) {
        this.distance = Optional.of(distance);
        return this;
    }

    public EntityPredicate flags(Flags flags) {
        this.flags = Optional.of(flags);
        return this;
    }

    public EntityPredicate equipment(Map<Slot, ItemPredicate> equipment) {
        this.equipment = Optional.of(equipment);
        return this;
    }

    public EntityPredicate vehicle(EntityPredicate vehicle) {
        this.vehicle = Optional.of(vehicle);
        return this;
    }

    public EntityPredicate passenger(EntityPredicate passenger) {
        this.passenger = Optional.of(passenger);
        return this;
    }

    public EntityPredicate steppingOn(LocationPredicate steppingOn) {
        this.steppingOn = Optional.of(steppingOn);
        return this;
    }

    public EntityPredicate targetEntity(EntityPredicate targetEntity) {
        this.targetEntity = Optional.of(targetEntity);
        return this;
    }

    public EntityPredicate effects(Map<Items.VersionId, EffectPredicate> effects) {
        this.effects = Optional.of(effects);
        return this;
    }

    public EntityPredicate typeSpecific(TypeSpecific typeSpecific) {
        this.typeSpecific = Optional.of(typeSpecific);
        return this;
    }

    public record Flags(OptionalBoolean onFire, OptionalBoolean sneaking, OptionalBoolean sprinting, OptionalBoolean swimming, OptionalBoolean baby) {
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            if (onFire.isPresent())
                object.addProperty("is_on_fire", onFire.getAsBoolean());
            if (sneaking.isPresent())
                object.addProperty("sneaking", sneaking.getAsBoolean());
            if (sprinting.isPresent())
                object.addProperty("sprinting", sprinting.getAsBoolean());
            if (swimming.isPresent())
                object.addProperty("swimming", swimming.getAsBoolean());
            if (baby.isPresent())
                object.addProperty("baby", baby.getAsBoolean());
            return object;
        }
    }

    public interface TypeSpecific {
        void registerOverlays(OverlayAccess access);

        JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version);
        default JsonObject addToJson(JsonObject object, Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            throw new IllegalArgumentException("The old format of type specific is not supported by " + getClass().getName());
        }
    }

    public record FishingHook(OptionalBoolean inOpenWater) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", "fishing_hook");
            if (inOpenWater.isPresent())
                object.addProperty("in_open_water", inOpenWater.getAsBoolean());
            return object;
        }

        @Override
        public JsonObject addToJson(JsonObject object, Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject fishing = new JsonObject();
            if (inOpenWater.isPresent())
                fishing.addProperty("in_open_water", inOpenWater.getAsBoolean());
            object.add("fishing_hook", fishing);
            return object;
        }
    }

    public record Lightning(Optional<NumberProvider<Integer>> blocksSetOnFire, Optional<EntityPredicate> entityStruck) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {
            entityStruck.ifPresent(predicate -> predicate.registerOverlays(access));
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", "lightning");
            if (blocksSetOnFire.isPresent())
                object.add("blocks_set_on_fire", blocksSetOnFire.get().getJson(generator, version, false));
            if (entityStruck.isPresent())
                object.add("entity_struck", entityStruck.get().getJson(generator, version));
            return object;
        }

        @Override
        public JsonObject addToJson(JsonObject object, Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject lightning = new JsonObject();
            if (blocksSetOnFire.isPresent())
                lightning.add("blocks_set_on_fire", blocksSetOnFire.get().getJson(generator, version, false));
            if (entityStruck.isPresent())
                lightning.add("entity_struck", entityStruck.get().getJson(generator, version));
            object.add("lightning_bolt", lightning);
            return object;
        }
    }

    public record Player(Optional<Map<Items.VersionId, Boolean>> advancements, Optional<Gamemode> gamemode,
                         Optional<NumberProvider<Integer>> level, Optional<Map<Items.VersionId, Boolean>> recipes,
                         Optional<EntityPredicate> lookingAt, Stat... stats) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {}

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", "player");
            if (advancements.isPresent()) {
                JsonObject advancements = new JsonObject();
                for (Map.Entry<Items.VersionId, Boolean> entry : this.advancements.get().entrySet())
                    advancements.addProperty(generator.identifier(entry.getKey(), version), entry.getValue());
                object.add("advancements", advancements);
            }
            if (gamemode().isPresent())
                object.addProperty("gamemode", gamemode.get().getName());
            if (level.isPresent())
                object.add("level", level.get().getJson(generator, version, false));
            if (recipes().isPresent()) {
                JsonObject recipes = new JsonObject();
                for (Map.Entry<Items.VersionId, Boolean> entry : this.recipes.get().entrySet())
                    recipes.addProperty(generator.identifier(entry.getKey(), version), entry.getValue());
                object.add("recipes", recipes);
            }
            if (stats.length > 0) {
                JsonArray stats = new JsonArray();
                for (Stat stat : this.stats)
                    stats.add(stat.getJson(generator, version));
                object.add("stats", stats);
            }
            if (lookingAt().isPresent())
                object.add("looking_at", lookingAt.get().getJson(generator, version));
            return object;
        }

        @Override
        public JsonObject addToJson(JsonObject object, Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject player = new JsonObject();
            if (advancements.isPresent()) {
                JsonObject advancements = new JsonObject();
                for (Map.Entry<Items.VersionId, Boolean> entry : this.advancements.get().entrySet())
                    advancements.addProperty(generator.identifier(entry.getKey(), version), entry.getValue());
                player.add("advancements", advancements);
            }
            if (gamemode().isPresent())
                player.addProperty("gamemode", gamemode.get().getName());
            if (level.isPresent())
                player.add("level", level.get().getJson(generator, version, false));
            if (recipes().isPresent()) {
                JsonObject recipes = new JsonObject();
                for (Map.Entry<Items.VersionId, Boolean> entry : this.recipes.get().entrySet())
                    recipes.addProperty(generator.identifier(entry.getKey(), version), entry.getValue());
                player.add("recipes", recipes);
            }
            if (stats.length > 0) {
                JsonArray stats = new JsonArray();
                for (Stat stat : this.stats)
                    stats.add(stat.getJson(generator, version));
                player.add("stats", stats);
            }
            if (lookingAt().isPresent())
                player.add("looking_at", lookingAt.get().getJson(generator, version));
            object.add("player", player);
            return object;
        }

        public enum Gamemode {
            SURVIVAL, CREATIVE, ADVENTURE, SPECTATOR;

            public String getName() {
                return name().toLowerCase();
            }
        }

        public record Stat(Type type, Items.VersionId stat, NumberProvider<Integer> value) {
            public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("type", generator.identifier(type.name().toLowerCase(), version));
                object.addProperty("stat", generator.identifier(stat, version));
                object.add("value", value.getJson(generator, version, false));
                return object;
            }

            public enum Type {
                CUSTOM, CRAFTED, USED, BROKEN, MINED, KILLED, PICKED_UP, DROPPED, KILLED_BY;
            }
        }
    }

    public record Raider(OptionalBoolean isCaptain, OptionalBoolean hasRaid) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {
            access.registerOverlay(37);
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 37)
                throw new RuntimeException("Raider specific type is only available from 37");
            JsonObject object = new JsonObject();
            object.addProperty("type", "raider");
            if (isCaptain.isPresent())
                object.addProperty("is_captain", isCaptain.getAsBoolean());
            if (hasRaid.isPresent())
                object.addProperty("has_raid", hasRaid.getAsBoolean());
            return object;
        }
    }

    public record Sheep(OptionalBoolean sheared, Optional<Color> color) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {
            access.registerOverlay(51);
            access.registerOverlay(63);
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 51)
                throw new RuntimeException("Sheep specific type is only available from 51");
            if (color.isPresent() && version.getDataPackVersion() >= 63)
                throw new RuntimeException("Sheep specific type does not support color after 62");
            JsonObject object = new JsonObject();
            object.addProperty("type", "sheep");
            if (sheared().isPresent())
                object.addProperty("sheared", sheared.getAsBoolean());
            if (color.isPresent())
                object.addProperty("color", color.get().getName());
            return object;
        }

        public enum Color {
            WHITE, LIGHT_GRAY, GRAY, BLACK, BROWN, RED, PURPLE, MAGENTA, PINK, BLUE, LIGHT_BLUE, CYAN, LIME, GREEN, ORANGE, YELLOW;

            public String getName() {
                return name().toLowerCase();
            }
        }
    }

    public record Slime(Optional<NumberProvider<Integer>> size) implements TypeSpecific {
        @Override
        public void registerOverlays(OverlayAccess access) {
            access.registerOverlay(103);
        }

        @Override
        public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", version.getDataPackVersion() < 103 ? "slime" : "cube_mob");
            if (size.isPresent())
                object.add("size", size.get().getJson(generator, version, false));
            return object;
        }
    }
}