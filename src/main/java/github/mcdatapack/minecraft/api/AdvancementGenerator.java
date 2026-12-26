package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.*;

public class AdvancementGenerator extends Generator.TypedGenerator {
    private Optional<Display> display = Optional.empty();
    private final Map<String, Criterion> criteria = new HashMap<>();
    private Optional<List<String[]>> requirements = Optional.empty();
    private Optional<Items.VersionId> rewardFunction = Optional.empty();
    private Optional<Items.VersionId> rewardRecipe = Optional.empty();
    private Optional<Items.VersionId> parent = Optional.empty();

    protected AdvancementGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(45);
    }

    public AdvancementGenerator display(Display display) {
        this.display = Optional.of(display);
        display.registerOverlayVersions(generator);
        return this;
    }

    public AdvancementGenerator parent(Items.VersionId parent) {
        this.parent = Optional.of(parent);
        return this;
    }

    public AdvancementGenerator criterion(String name, Criterion criterion) {
        criteria.put(name, criterion);
        criterion.registerOverlayVersions(generator);
        return this;
    }

    public AdvancementGenerator requirement(String... criteria) {
        if (requirements.isEmpty())
            requirements = Optional.of(new ArrayList<>());
        requirements.get().add(criteria);
        return this;
    }

    public AdvancementGenerator rewardRecipe(Items.VersionId recipe) {
        rewardRecipe = Optional.of(recipe);
        return this;
    }

    public AdvancementGenerator rewardFunction(Items.VersionId rewardFunction) {
        this.rewardFunction = Optional.of(rewardFunction);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return version.getDataPackVersion() < 45 ? "advancements" : "advancement";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (parent.isPresent())
            object.addProperty("parent", identifier(parent.get(), version));
        if (display.isPresent())
            object.add("display", display.get().getJson(this, version));
        JsonObject criteria = new JsonObject();
        for (Map.Entry<String, Criterion> entry : this.criteria.entrySet())
            criteria.add(entry.getKey(), entry.getValue().getJson(this, version));
        object.add("criteria", criteria);
        if (requirements.isPresent()) {
            JsonArray requirements = new JsonArray();
            for (String[] requirement : this.requirements.get()) {
                JsonArray array = new JsonArray();
                for (String s : requirement)
                    array.add(s);
                requirements.add(array);
            }
            object.add("requirements", requirements);
        }
        if (rewardFunction.or(() -> rewardRecipe).isPresent()) {
            JsonObject rewards = new JsonObject();
            if (rewardFunction.isPresent())
                rewards.addProperty("function", identifier(rewardFunction.get(), version));
            if (rewardRecipe.isPresent()) {
                JsonArray array = new JsonArray();
                array.add(identifier(rewardRecipe.get(), version));
                rewards.add("recipes", array);
            }
            object.add("rewards", rewards);
        }
        return object;
    }

    public static class Display {
        private Icon icon;
        private String title, description;
        private Optional<Frame> frame = Optional.empty();
        private Optional<Items.VersionId> background = Optional.empty();
        private OptionalBoolean showToast = OptionalBoolean.empty(), announceToChat = OptionalBoolean.empty(), hidden = OptionalBoolean.empty();

        public Display icon(Icon icon) {
            this.icon = icon;
            return this;
        }

        public Display title(String title) {
            this.title = title;
            return this;
        }

        public Display description(String description) {
            this.description = description;
            return this;
        }

        public Display frame(Frame frame) {
            this.frame = Optional.of(frame);
            return this;
        }

        public Display background(Items.VersionId background) {
            this.background = Optional.of(background);
            return this;
        }

        public Display showToast(boolean showToast) {
            this.showToast = OptionalBoolean.of(showToast);
            return this;
        }

        public Display announceToChat(boolean announceToChat) {
            this.announceToChat = OptionalBoolean.of(announceToChat);
            return this;
        }

        public Display hidden(boolean hidden) {
            this.hidden = OptionalBoolean.of(hidden);
            return this;
        }

        public void registerOverlayVersions(OverlayAccess generator) {
            icon.registerOverlayVersions(generator);
        }

        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.add("icon", icon.getJson(generator, version));
            JsonObject title = new JsonObject();
            title.addProperty("translate", this.title);
            object.add("title", title);
            JsonObject description = new JsonObject();
            description.addProperty("translate", this.description);
            object.add("description", description);
            if (frame.isPresent())
                object.addProperty("frame", frame.get().getName());
            if (background.isPresent())
                object.addProperty("background", generator.identifier(background.get(), version));
            if (showToast.isPresent())
                object.addProperty("show_toast", showToast.getAsBoolean());
            if (announceToChat.isPresent())
                object.addProperty("announce_to_chat", announceToChat.getAsBoolean());
            if (hidden.isPresent())
                object.addProperty("hidden", hidden.getAsBoolean());
            return object;
        }

        public record Icon(Items.VersionId item, boolean enchantmentGlint) {
            public void registerOverlayVersions(OverlayAccess generator) {
                generator.registerOverlay(33);
            }

            public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty(version.getDataPackVersion() < 33 ? "item" : "id", generator.identifier(item, version));
                if (enchantmentGlint) {
                    if (version.getDataPackVersion() < 33)
                        object.addProperty("nbt", "{Enchantments:[{}]}");
                    else {
                        JsonObject components = new JsonObject();
                        components.addProperty(generator.identifier("enchantment_glint_override", version), true);
                        object.add("components", components);
                    }
                }
                return object;
            }
        }

        public enum Frame {
            CHALLENGE, GOAL, TASK;

            public String getName() {
                return name().toLowerCase();
            }
        }
    }

    public interface Criterion {
        default void registerOverlayVersions(OverlayAccess generator) {
            generator.registerOverlay(111);
        }

        Items.VersionId getName();

        void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version);

        EntityCondition[] player();

        default JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("trigger", generator.identifier(getName(), version));
            JsonObject conditions = new JsonObject();
            if (player().length == 1) {
                conditions.add("player", player()[0].getJsonOuter(generator, version));
            }
            addAdditionalConditions(conditions, generator, version);
            object.add("conditions", conditions);
            return object;
        }
    }

    public record AllayDropItemOnBlock(Optional<LocationPredicate> location, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            location.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "allay_drop_item_on_block";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (location().isPresent())
                conditions.add("location", location.get().getJson(generator, version));
        }
    }

    public record AvoidVibration(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "avoid_vibration";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 10)
                throw new IllegalArgumentException("Avoided vibrations requires 1.19");
        }
    }

    public record BeeNestDestroyed(Optional<NumberProvider<Integer>> numBeesInside, Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "bee_nest_destroyed";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 4)
                throw new IllegalArgumentException("Bee nest destroyed requires 1.15");
            if (numBeesInside.isPresent())
                conditions.add("num_bees_inside", numBeesInside.get().getJson(generator, version, false));
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record BredAnimals(Optional<EntityCondition> child, Optional<EntityCondition> parent,
                              Optional<EntityCondition> partner, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            child.ifPresent(condition -> condition.registerOverlayVersion(generator));
            parent.ifPresent(condition -> condition.registerOverlayVersion(generator));
            partner.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "bred_animals";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (child.isPresent())
                conditions.add("child", child.get().getJsonOuter(generator, version));
            if (parent.isPresent())
                conditions.add("parent", parent.get().getJsonOuter(generator, version));
            if (partner.isPresent())
                conditions.add("partner", partner.get().getJsonOuter(generator, version));
        }
    }

    public record BrewedPotion(Optional<Items.VersionId> potion, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            generator.registerOverlay(111);
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "brewed_potion";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (potion.isPresent()) {
                if (version.getDataPackVersion() < 111)
                    conditions.addProperty("potion", generator.identifier(potion.get(), version));
                else {
                    JsonObject object = new JsonObject();
                    object.addProperty("potions", generator.identifier(potion.get(), version));
                    conditions.add("potion", object);
                }
            }
        }
    }

    public record ChangedDimension(Optional<Items.VersionId> from, Optional<Items.VersionId> to,
                                   EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "changed_dimension";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (from.isPresent())
                conditions.addProperty("from", generator.identifier(from.get(), version));
            if (to.isPresent())
                conditions.addProperty("to", generator.identifier(to.get(), version));
        }
    }

    public record ChanneledLightning(Optional<List<EntityCondition>> victims,
                                     EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            victims.ifPresent(conditions -> conditions.forEach(condition -> condition.registerOverlayVersion(generator)));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "channeled_lightning";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (victims.isPresent()) {
                JsonArray array = new JsonArray();
                for (EntityCondition victim : victims.get())
                    array.add(victim.getJson(generator, version));
                conditions.add("victims", array);
            }
        }
    }

    public record ConstructBeacon(Optional<NumberProvider<Integer>> level,
                                  EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "construct_beacon";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (level.isPresent())
                conditions.add("level", level.get().getJson(generator, version, false));
        }
    }

    public record ConsumeItem(Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "consume_item";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record CuredZombieVillager(Optional<EntityCondition> villager, Optional<EntityCondition> zombie,
                                      EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            villager.ifPresent(condition -> condition.registerOverlayVersion(generator));
            zombie.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "cured_zombie_villager";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (villager.isPresent())
                conditions.add("villager", villager.get().getJsonOuter(generator, version));
            if (zombie.isPresent())
                conditions.add("zombie", zombie.get().getJsonOuter(generator, version));
        }
    }

    public record EffectsChanged(Optional<Map<Items.VersionId, EffectPredicate>> effects,
                                 Optional<EntityCondition> source, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            source.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "effects_changed";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (effects.isPresent()) {
                JsonObject object = new JsonObject();
                for (Map.Entry<Items.VersionId, EffectPredicate> entry : effects.get().entrySet())
                    object.add(generator.identifier(entry.getKey(), version), entry.getValue().getJson(generator, version));
                conditions.add("effects", object);
            }
            if (source.isPresent())
                conditions.add("source", source.get().getJsonOuter(generator, version));
        }
    }

    public record EnchantedItem(Optional<ItemPredicate> item, Optional<NumberProvider<Integer>> levels,
                                EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "enchanted_item";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (levels.isPresent())
                conditions.add("levels", levels.get().getJson(generator, version, false));
        }
    }

    public record EnterBlock(Optional<Items.VersionId> block, Optional<Map<Items.VersionId, Items.VersionId>> state,
                             EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "enter_block";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (block.isPresent())
                conditions.addProperty(version.getDataPackVersion() < 111 ? "block" : "blocks", generator.identifier(block.get(), version));
            if (state.isPresent()) {
                JsonObject map = new JsonObject();
                for (Map.Entry<Items.VersionId, Items.VersionId> entry : state.get().entrySet())
                    map.addProperty(entry.getKey().id(version), entry.getValue().id(version));
                conditions.add("state", map);
            }
        }
    }

    public record EntityHurtPlayer(Optional<DamagePredicate> damage, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            damage.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "entity_hurt_player";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (damage.isPresent())
                conditions.add("damage", damage.get().getJson(generator, version));
        }
    }

    public record EntityKilledPlayer(Optional<EntityCondition> entity, Optional<DamageTypePredicate> killingBlow,
                                     EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
            killingBlow.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "entity_killed_player";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
            if (killingBlow.isPresent())
                conditions.add("killing_blow", killingBlow.get().getJson(generator, version));
        }
    }

    public record FallFromHeight(Optional<LocationPredicate> startPosition, Optional<DistancePredicate> distance, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            startPosition.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "fall_from_height";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 8)
                throw new IllegalArgumentException("Fall from height requires 1.18");
            if (startPosition.isPresent())
                conditions.add("start_position", startPosition.get().getJson(generator, version));
            if (distance.isPresent())
                conditions.add("distance", distance.get().getJson(generator, version));
        }
    }

    public record FilledBucket(Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "filled_bucket";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record FishingRodHooked(Optional<EntityCondition> entity, Optional<ItemPredicate> item,
                                   Optional<ItemPredicate> rod, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
            rod.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "fishing_rod_hooked";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (rod.isPresent())
                conditions.add("rod", rod.get().getJson(generator, version));
        }
    }

    public record HeroOfTheVillage(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "hero_of_the_village";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public record Impossible() implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "impossible";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }

        @Override
        public EntityCondition[] player() {
            return new EntityCondition[0];
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("trigger", generator.identifier(getName(), version));
            JsonObject conditions = new JsonObject();
            object.add("conditions", conditions);
            return object;
        }
    }

    public record InventoryChanged(Optional<List<ItemPredicate>> items, Optional<Slots> slots,
                                   EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            items.ifPresent(list -> list.forEach(predicate -> predicate.registerOverlays(generator)));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "inventory_changed";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (items.isPresent()) {
                JsonArray array = new JsonArray();
                for (ItemPredicate item : items.get())
                    array.add(item.getJson(generator, version));
                conditions.add("items", array);
            }
            if (slots.isPresent())
                conditions.add("slots", slots.get().getJson(generator, version));
        }

        public record Slots(Optional<NumberProvider<Integer>> empty, Optional<NumberProvider<Integer>> full,
                            Optional<NumberProvider<Integer>> occupied, EntityCondition... player) {
            public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                if (empty.isPresent())
                    object.add("empty", empty.get().getJson(generator, version, false));
                if (full.isPresent())
                    object.add("full", full.get().getJson(generator, version, false));
                if (occupied.isPresent())
                    object.add("occupied", occupied.get().getJson(generator, version, false));
                return object;
            }
        }
    }

    public record ItemDurabilityChanged(Optional<NumberProvider<Integer>> delta,
                                        Optional<NumberProvider<Integer>> durability, Optional<ItemPredicate> item,
                                        EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "item_durability_changed";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (delta.isPresent())
                conditions.add("delta", delta.get().getJson(generator, version, false));
            if (durability.isPresent())
                conditions.add("durability", durability.get().getJson(generator, version, false));
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record ItemUsedOnBlock(Optional<LocationPredicate> location, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            location.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "item_used_on_block";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 5)
                throw new IllegalArgumentException("Item used on block requires 1.15");
            if (location.isPresent())
                conditions.add("location", location.get().getJson(generator, version));
        }
    }

    public record KillMobNearSculkCatalyst(Optional<EntityCondition> entity,
                                           Optional<DamageTypePredicate> killingBlow,
                                           EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
            killingBlow.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "kill_mob_near_sculk_catalyst";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
            if (killingBlow.isPresent())
                conditions.add("killing_blow", killingBlow.get().getJson(generator, version));
        }
    }

    public record KilledByCrossbow(Optional<NumberProvider<Integer>> uniqueEntityTypes,
                                   Optional<List<EntityCondition>> victims,
                                   EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            victims.ifPresent(list -> list.forEach(condition -> condition.registerOverlayVersion(generator)));
        }

        @Override
        public Items.VersionId getName() {
            return v -> v < 53 ? "killed_by_crossbow" : "killed_by_arrow";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (uniqueEntityTypes.isPresent())
                conditions.add("unique_entity_types", uniqueEntityTypes.get().getJson(generator, version, false));
            if (victims.isPresent()) {
                JsonArray array = new JsonArray();
                for (EntityCondition condition : victims.get())
                    array.add(condition.getJsonOuter(generator, version));
                conditions.add("victims", array);
            }
            if (version.getDataPackVersion() < 53)
                conditions.add("fired_from_weapon", new ItemPredicate()
                        .item(Items.CROSSBOW).getJson(generator, version));
        }
    }

    public record Levitation(Optional<DistancePredicate> distance, Optional<NumberProvider<Integer>> duration, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "levitation";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (distance.isPresent())
                conditions.add("distance", distance.get().getJson(generator, version));
            if (duration.isPresent())
                conditions.add("duration", duration.get().getJson(generator, version, false));
        }
    }

    public record LightningStrike(Optional<EntityCondition> lighting, Optional<EntityCondition> byStander,
                                  EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            lighting.ifPresent(condition -> condition.registerOverlayVersion(generator));
            byStander.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "lightning_strike";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (lighting.isPresent())
                conditions.add("lightning", lighting.orElseThrow().getJsonOuter(generator, version));
            if (byStander.isPresent())
                conditions.add("bystander", byStander.orElseThrow().getJsonOuter(generator, version));
        }
    }

    public record Location(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "location";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public record NetherTravel(Optional<LocationPredicate> startPosition, Optional<DistancePredicate> distance,
                               EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            startPosition.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "nether_travel";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (startPosition.isPresent())
                conditions.add("start_position", startPosition.get().getJson(generator, version));
            if (distance.isPresent())
                conditions.add("distance", distance.get().getJson(generator, version));
        }
    }

    public record PlacedBlocks(Optional<LocationPredicate> location, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            location.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "placed_block";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (location.isPresent())
                conditions.add("location", location.get().getJson(generator, version));
        }
    }

    public record PlayerGeneratesContainerLoot(Optional<Items.VersionId> lootTable, EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "player_generates_container_loot";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 5)
                throw new IllegalArgumentException("Player generates container loot requires 1.15");
            if (lootTable.isPresent())
                conditions.addProperty(version.getDataPackVersion() < 111 ? "loot_table" : "loot_tables", generator.identifier(lootTable.get(), version));
        }
    }

    public record PlayerHurtEntity(Optional<EntityCondition> entity, Optional<DamagePredicate> damage, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
            damage.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "player_hurt_entity";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 12)
                throw new IllegalArgumentException("Player hurt entity requires 1.19.4");
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
            if (damage.isPresent())
                conditions.add("damage", damage.get().getJson(generator, version));
        }
    }

    public record PlayerInteractedWithEntity(Optional<ItemPredicate> item, Optional<EntityCondition> entity, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "player_interact_with_entity";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 12)
                throw new IllegalArgumentException("Player interacted with entity requires 1.19.4");
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
        }
    }

    public record PlayerKilledEntity(Optional<EntityCondition> entity, Optional<EntityPredicate> pre1_15Entity,
                                     Optional<DamageTypePredicate> killingBlow, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
            killingBlow.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "player_killed_entity";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent()) {
                if (version.index() < 5)
                    conditions.add("entity", pre1_15Entity
                            .orElseThrow(() -> new AssertionError("Expected pre1_15Entity to be present")).getJson(generator, version));
                else
                    conditions.add("entity", entity.get().getJsonOuter(generator, version));
            }
            if (killingBlow.isPresent())
                conditions.add("killing_blow", killingBlow.get().getJson(generator, version));
        }
    }

    public record RecipeCrafted(Items.VersionId recipe, Optional<List<ItemPredicate>> ingredients, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            ingredients.ifPresent(list -> list.forEach(predicate -> predicate.registerOverlays(generator)));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "recipe_crafted";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            conditions.addProperty(version.getDataPackVersion() < 111 ? "recipe_id" : "recipes", generator.identifier(recipe, version));
            if (ingredients.isPresent()) {
                JsonArray array = new JsonArray();
                for (ItemPredicate predicate : ingredients.get())
                    array.add(predicate.getJson(generator, version));
                conditions.add("ingredients", array);
            }
        }
    }

    public record RecipeUnlocked(Items.VersionId recipe, EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "recipe_unlocked";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            conditions.addProperty(version.getDataPackVersion() < 111 ? "recipe" : "recipes", generator.identifier(recipe, version));
        }
    }

    public record RideEntityInLava(Optional<LocationPredicate> startPosition, Optional<DistancePredicate> distance, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            startPosition.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "ride_entity_in_lava";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 8)
                throw new IllegalArgumentException("Ride entity in lava requires 1.18");
            if (startPosition.isPresent())
                conditions.add("start_position", startPosition.get().getJson(generator, version));
            if (distance.isPresent())
                conditions.add("distance", distance.get().getJson(generator, version));
        }
    }

    public record ShotCrossbow(Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "shot_crossbow";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record SleptInBed(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "slept_in_bed";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public record SlideDownBlock(Optional<Items.VersionId> block, EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "slide_down_block";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 4)
                throw new IllegalArgumentException("Slide down block requires 1.15");
            if (block.isPresent())
                conditions.addProperty(version.getDataPackVersion() < 111 ? "block" : "blocks", generator.identifier(block.get(), version));
        }
    }

    public record StartedRiding(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "started_riding";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public record SummonedEntity(Optional<EntityCondition> entity, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "summoned_entity";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
        }
    }

    public record TameAnimal(Optional<EntityCondition> entity, Optional<EntityPredicate> pre1_15Entity, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "tame_animal";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (entity.isPresent()) {
                if (version.index() < 5)
                    conditions.add("entity", pre1_15Entity
                            .orElseThrow(() -> new AssertionError("Expected pre1_15Entity to be present")).getJson(generator, version));
                else
                    conditions.add("entity", entity.get().getJsonOuter(generator, version));
            }
        }
    }

    public record TargetHit(Optional<NumberProvider<Integer>> signalStrength, Optional<EntityCondition> projectile, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            projectile.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "target_hit";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (signalStrength.isPresent())
                conditions.add(version.index() < 5 ? "signalStrength" : "signal_strength", signalStrength.get().getJson(generator, version, false));
            if (projectile.isPresent() && version.index() > 5)
                conditions.add("projectile", projectile.get().getJsonOuter(generator, version));
        }
    }

    public record ThrownItemPickedUpByEntity(Optional<ItemPredicate> item, Optional<EntityCondition> entity, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
            entity.ifPresent(predicate -> predicate.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "thrown_item_picked_up_by_entity";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 5)
                throw new IllegalArgumentException("Thrown item picked up by entity requires 1.15");
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
        }
    }

    public record ThrownItemPickedUpByPlayer(Optional<ItemPredicate> item, Optional<EntityCondition> entity, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
            entity.ifPresent(condition -> condition.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "thrown_item_picked_up_by_item";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (entity.isPresent())
                conditions.add("entity", entity.get().getJsonOuter(generator, version));
        }
    }

    public record Tick(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "tick";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public record UsedEnderEye(Optional<NumberProvider<Double>> distance, EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "used_ender_eye";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (distance.isPresent())
                conditions.add("distance", distance.get().getJson(generator, version, false));
        }
    }

    public record UsedTotem(Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "used_totem";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record UsingItem(Optional<ItemPredicate> item, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "used_item";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
        }
    }

    public record VillagerTrade(Optional<ItemPredicate> item, Optional<EntityCondition> villager, EntityCondition... player) implements Criterion {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            Criterion.super.registerOverlayVersions(generator);
            item.ifPresent(predicate -> predicate.registerOverlays(generator));
            villager.ifPresent(predicate -> predicate.registerOverlayVersion(generator));
        }

        @Override
        public Items.VersionId getName() {
            return _ -> "villager_trade";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (item.isPresent())
                conditions.add("item", item.get().getJson(generator, version));
            if (villager.isPresent())
                conditions.add("villager", villager.get().getJsonOuter(generator, version));
        }
    }

    public record VoluntaryExile(EntityCondition... player) implements Criterion {
        @Override
        public Items.VersionId getName() {
            return _ -> "voluntary_exile";
        }

        @Override
        public void addAdditionalConditions(JsonObject conditions, AdvancementGenerator generator, OverlayAccess.Overlay version) {
        }
    }

    public interface EntityCondition {
        default void registerOverlayVersion(OverlayAccess access) {
            access.registerOverlay(111);
        }

        default JsonElement getJsonOuter(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 111) {
                if (this instanceof AllOf) {
                    return getJson(generator, version);
                } else {
                    JsonArray array = new JsonArray();
                    array.add(getJson(generator, version));
                    return array;
                }
            }
            return getJson(generator, version);
        }

        JsonElement getJson(AdvancementGenerator generator, OverlayAccess.Overlay version);
    }

    public record AllOf(EntityCondition... conditions) implements EntityCondition {
        @Override
        public JsonElement getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            if (version.index() < 111) {
                if (Arrays.stream(conditions).anyMatch(c -> c instanceof AllOf))
                    throw new IllegalArgumentException();
                JsonArray terms = new JsonArray();
                Arrays.stream(conditions).forEach(condition -> terms.add(condition.getJson(generator, version)));
                return terms;
            } else {
                JsonObject object = new JsonObject();
                object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("all_of", version));
                JsonArray terms = new JsonArray();
                Arrays.stream(conditions).forEach(condition -> terms.add(condition.getJson(generator, version)));
                object.add("terms", terms);
                return object;
            }
        }
    }

    public record AnyOf(EntityCondition... conditions) implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type",
                    generator.identifier(v -> v < 15 ? "alternative" : "any_of", version));
            JsonArray terms = new JsonArray();
            Arrays.stream(conditions).forEach(condition -> terms.add(condition.getJson(generator, version)));
            object.add("terms", terms);
            return object;
        }
    }

    public record Inverted(EntityCondition condition) implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("inverted", version));
            object.add("term", condition.getJson(generator, version));
            return object;
        }
    }

    public record DamageSourceProperties(DamageTypePredicate predicate) implements EntityCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            EntityCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("damage_source_properties", version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record EntityProperties(Entity entity, EntityPredicate predicate) implements EntityCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            entity.registerOverlays(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("entity_properties", version));
            object.addProperty("entity", entity.getVersionId(LootTableGenerator.LootContext.ENTITY).id(version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record KilledByPlayer() implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("killed_by_player", version));
            return object;
        }
    }

    public record LocationCheck(OptionalInt offsetX, OptionalInt offsetY, OptionalInt offsetZ, LocationPredicate predicate) implements EntityCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            EntityCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("location_check", version));
            if (offsetX.isPresent())
                object.addProperty("offset_x", offsetX.getAsInt());
            if (offsetY.isPresent())
                object.addProperty("offset_y", offsetY.getAsInt());
            if (offsetZ.isPresent())
                object.addProperty("offset_z", offsetZ.getAsInt());
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record MatchTool(ItemPredicate predicate) implements EntityCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            EntityCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("math_tool", version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record RandomChance(NumberProvider<Float> chance) implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("random_chance", version));
            object.add("chance", chance.getJson(generator, version, true));
            return object;
        }
    }

    public record RandomChanceWithLooting(float chance, float lootingMultiplier) implements EntityCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            EntityCondition.super.registerOverlayVersion(access);
            access.registerOverlay(42);
            access.registerOverlay(46);
        }

        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type",
                    generator.identifier(version.getDataPackVersion() < 42 ? "random_chance_with_looting" : "random_chance_with_enchanted_bonus", version));
            if (version.getDataPackVersion() < 42) {
                object.addProperty("chance", chance);
                object.addProperty("looting_multiplier", lootingMultiplier);
            } else if (version.getDataPackVersion() < 46) {
                object.addProperty("enchantment", generator.identifier("looting", version));
                JsonObject chance = new JsonObject();
                chance.addProperty("type", generator.identifier("linear", version));
                chance.addProperty("base", this.chance);
                chance.addProperty("per_level_above_first", lootingMultiplier);
                object.add("chance", chance);
            } else {
                object.addProperty("enchantment", generator.identifier("looting", version));
                object.addProperty("unenchanted_chance", chance);
                JsonObject enchantedChance = new JsonObject();
                enchantedChance.addProperty("type", generator.identifier("linear", version));
                enchantedChance.addProperty("base", chance + lootingMultiplier);
                enchantedChance.addProperty("per_level_above_first", lootingMultiplier);
                object.add("enchanted_chance", enchantedChance);
            }
            return object;
        }
    }

    public record SurvivesExplosion() implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("survives_explosion", version));
            return object;
        }
    }

    public record TableBonus(Items.VersionId enchantment, float... chances) implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("table_bonus", version));
            object.addProperty("enchantment", generator.identifier(enchantment, version));
            JsonArray chances = new JsonArray();
            for (float chance : this.chances)
                chances.add(chance);
            object.add("chances", chances);
            return object;
        }
    }

    public record WeatherCheck(boolean raining, boolean thundering) implements EntityCondition {
        @Override
        public JsonObject getJson(AdvancementGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("weather_check", version));
            object.addProperty("raining", raining);
            object.addProperty("thundering", thundering);
            return object;
        }
    }
}