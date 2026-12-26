package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import github.mcdatapack.minecraft.Items;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.*;

public class LootTableGenerator extends Generator.TypedGenerator {
    private LootContext type;
    private final List<Pool> pools = new ArrayList<>();
    private Optional<Items.VersionId> fromDict = Optional.empty();

    protected LootTableGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(45);
    }

    public void copyFrom(Items.VersionId fromDict) {
        this.fromDict = Optional.of(fromDict);
    }

    public LootTableGenerator copyFromOrElse(Items.VersionId fromDict) {
        this.fromDict = Optional.of(fromDict);
        return this;
    }

    public LootTableGenerator type(LootContext type) {
        this.type = type;
        return this;
    }

    public LootTableGenerator addPool(Pool pool) {
        pools.add(pool);
        pool.registerOverlayVersions(generator);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return version.getDataPackVersion() < 45 ? "loot_tables" : "loot_table";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (fromDict.isPresent()) {
            try {
                return JsonParser.parseReader(new FileReader(fromDict.get().id(version) + ".json")).getAsJsonObject();
            } catch (FileNotFoundException _) {}
        }
        JsonObject object = new JsonObject();
        object.addProperty("type", identifier(type.getName(), version));
        JsonArray pools = new JsonArray();
        for (Pool pool : this.pools)
            pools.add(pool.getJson(this, version));
        object.add("pools", pools);
        if (version.index() > 14)
            object.addProperty("random_sequence", "%s:%s".formatted(namespace, fileName));
        return object;
    }

    public enum LootContext {
        EMPTY, CHEST, FISHING, ENTITY, EQUIPMENT, ARCHAEOLOGY, VAULT, GIFT, BARTER, ADVANCEMENT_REWARD, GENERIC, BLOCK, SHEARING, ENTITY_INTERACT, BLOCK_INTERACT;

        public String getName() {
            return name().toLowerCase();
        }
    }

    public record Pool(NumberProvider<Integer> rolls, Optional<NumberProvider<Float>> bonusRolls,
                       Optional<LootCondition> condition, Optional<List<LootFunction>> functions,
                       LootEntry... lootEntries) {
        public Pool(NumberProvider<Integer> rolls, Optional<NumberProvider<Float>> bonusRolls, LootEntry... lootEntries) {
            this(rolls, bonusRolls, Optional.empty(), Optional.empty(), lootEntries);
        }

        public void registerOverlayVersions(OverlayAccess generator) {
            generator.registerOverlay(111);
            for (LootEntry entry : lootEntries)
                entry.registerOverlayVersions(generator);
            condition.ifPresent(condition -> condition.registerOverlayVersion(generator));
            functions.ifPresent(functions -> functions.forEach(function -> function.registerOverlayVersion(generator)));
        }

        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.add("rolls", rolls.getJson(generator, version, true));
            if (bonusRolls.isPresent())
                object.add("bonus_rolls", bonusRolls.get().getJson(generator, version, true));
            JsonArray entries = new JsonArray();
            Arrays.stream(lootEntries).forEach(entry -> entries.add(entry.getJson(generator, version)));
            object.add("entries", entries);
            if (condition.isPresent()) {
                if (version.getDataPackVersion() < 111) {
                    if (condition.get() instanceof AllOfLootCondition) {
                        object.add("conditions", condition.get().getJson(generator, version));
                    } else {
                        JsonArray array = new JsonArray();
                        array.add(condition.get().getJson(generator, version));
                        object.add("conditions", array);
                    }
                } else {
                    object.add("condition", condition.get().getJson(generator, version));
                }
            }
            if (functions.isPresent()) {
                JsonArray array = new JsonArray();
                for (LootFunction function : functions.get())
                    array.add(function.getJson(generator, version));
                object.add(version.getDataPackVersion() < 111 ? "functions" : "modifier", array);
            }
            return object;
        }
    }

    public interface LootEntry {
        default void registerOverlayVersions(OverlayAccess generator) {
            generator.registerOverlay(111);
            if (condition().isPresent())
                condition().get().registerOverlayVersion(generator);
        }

        JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version);

        Optional<LootCondition> condition();

        default void addDefaultEntries(JsonObject object, LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (condition().isPresent()) {
                if (version.getDataPackVersion() < 111) {
                    if (condition().get() instanceof AllOfLootCondition) {
                        object.add("conditions", condition().get().getJson(generator, version));
                    } else {
                        JsonArray array = new JsonArray();
                        array.add(condition().get().getJson(generator, version));
                        object.add("conditions", array);
                    }
                } else
                    object.add("condition", condition().get().getJson(generator, version));
            }
        }
    }

    public interface SingletonLootEntry extends LootEntry {
        Optional<List<LootFunction>> functions();

        OptionalInt weight();

        OptionalInt quality();

        @Override
        default void registerOverlayVersions(OverlayAccess generator) {
            LootEntry.super.registerOverlayVersions(generator);
            if (functions().isPresent())
                for (LootFunction function : functions().get())
                    function.registerOverlayVersion(generator);
        }

        @Override
        default void addDefaultEntries(JsonObject object, LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (weight().isPresent())
                object.addProperty("weight", weight().getAsInt());
            if (quality().isPresent())
                object.addProperty("quality", quality().getAsInt());
            LootEntry.super.addDefaultEntries(object, generator, version);
            if (functions().isPresent()) {
                JsonArray functions = new JsonArray();
                functions().get().forEach(function -> functions.add(function.getJson(generator, version)));
                if (version.getDataPackVersion() < 111)
                    object.add("functions", functions);
                else
                    object.add("modifier", functions);
            }
        }
    }

    public record GroupLootEntry(Optional<LootCondition> condition, LootEntry... children) implements LootEntry {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("group", version));
            JsonArray children = new JsonArray();
            Arrays.stream(this.children).forEach(entry -> children.add(entry.getJson(generator, version)));
            object.add("children", children);
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public record AlternativesLootEntry(Optional<LootCondition> condition, LootEntry... children) implements LootEntry {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("alternatives", version));
            JsonArray children = new JsonArray();
            Arrays.stream(this.children).forEach(entry -> children.add(entry.getJson(generator, version)));
            object.add("children", children);
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public record ItemLootEntry(Items.VersionId item, OptionalInt weight, OptionalInt quality,
                                Optional<List<LootFunction>> functions, Optional<LootCondition> condition)
            implements SingletonLootEntry {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("item", version));
            object.addProperty("name", generator.identifier(item, version));
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public record LootTableLootEntry(Items.VersionId lootTable, OptionalInt weight, OptionalInt quality,
                                     Optional<List<LootFunction>> functions, Optional<LootCondition> condition)
            implements SingletonLootEntry {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            SingletonLootEntry.super.registerOverlayVersions(generator);
            generator.registerOverlay(33);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("loot_table", version));
            object.addProperty(version.getDataPackVersion() < 33 ? "name" : "value", generator.identifier(lootTable, version));
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public record EmptyLootEntry(OptionalInt weight, OptionalInt quality, Optional<List<LootFunction>> functions,
                                 Optional<LootCondition> condition) implements SingletonLootEntry {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("empty", version));
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public record TagLootEntry(Items.VersionId name, boolean expand, OptionalInt weight, OptionalInt quality,
                               Optional<List<LootFunction>> functions,
                               Optional<LootCondition> condition) implements SingletonLootEntry {
        @Override
        public void registerOverlayVersions(OverlayAccess generator) {
            SingletonLootEntry.super.registerOverlayVersions(generator);
            generator.registerOverlay(111);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("tag", version));
            if (version.getDataPackVersion() < 111)
                object.addProperty("name", generator.identifier(name, version));
            else
                object.addProperty("items", "#" + generator.identifier(name, version));
            object.addProperty("expand", expand);
            addDefaultEntries(object, generator, version);
            return object;
        }
    }

    public interface LootCondition {
        default void registerOverlayVersion(OverlayAccess access) {
            access.registerOverlay(111);
        }

        JsonElement getJson(LootTableGenerator generator, OverlayAccess.Overlay version);
    }

    public record AllOfLootCondition(LootCondition... conditions) implements LootCondition {
        @Override
        public JsonElement getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.index() < 111) {
                if (Arrays.stream(conditions).anyMatch(c -> c instanceof AllOfLootCondition))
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

    public record AnyOfLootCondition(LootCondition... conditions) implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type",
                    generator.identifier(v -> v < 15 ? "alternative" : "any_of", version));
            JsonArray terms = new JsonArray();
            Arrays.stream(conditions).forEach(condition -> terms.add(condition.getJson(generator, version)));
            object.add("terms", terms);
            return object;
        }
    }

    public record Inverted(LootCondition condition) implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("inverted", version));
            object.add("term", condition.getJson(generator, version));
            return object;
        }
    }

    public record DamageSourceProperties(DamageTypePredicate predicate) implements LootCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("damage_source_properties", version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record EntityProperties(Entity entity, EntityPredicate predicate) implements LootCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            entity.registerOverlays(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("entity_properties", version));
            object.addProperty("entity", entity.getVersionId(generator.type).id(version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record KilledByPlayer() implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("killed_by_player", version));
            return object;
        }
    }

    public record LocationCheck(OptionalInt offsetX, OptionalInt offsetY, OptionalInt offsetZ, LocationPredicate predicate) implements LootCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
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

    public record MatchTool(ItemPredicate predicate) implements LootCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootCondition.super.registerOverlayVersion(access);
            predicate.registerOverlays(access);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("match_tool", version));
            object.add("predicate", predicate.getJson(generator, version));
            return object;
        }
    }

    public record RandomChance(NumberProvider<Float> chance) implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("random_chance", version));
            object.add("chance", chance.getJson(generator, version, true));
            return object;
        }
    }

    public record RandomChanceWithLooting(float chance, float lootingMultiplier) implements LootCondition {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootCondition.super.registerOverlayVersion(access);
            access.registerOverlay(42);
            access.registerOverlay(46);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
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

    public record SurvivesExplosion() implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("survives_explosion", version));
            return object;
        }
    }

    public record TableBonus(Items.VersionId enchantment, float... chances) implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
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

    public record WeatherCheck(boolean raining, boolean thundering) implements LootCondition {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "condition" : "type", generator.identifier("weather_check", version));
            object.addProperty("raining", raining);
            object.addProperty("thundering", thundering);
            return object;
        }
    }

    public interface LootFunction {
        default void registerOverlayVersion(OverlayAccess access) {
            access.registerOverlay(111);
        }

        JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version);

        LootCondition[] condition();

        default void addDefaultFields(JsonObject object, LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (condition().length > 0) {
                if (version.getDataPackVersion() < 111) {
                    JsonArray conditions = new JsonArray();
                    conditions.add(condition()[0].getJson(generator, version));
                    object.add("conditions", conditions);
                } else
                    object.add("condition", condition()[0].getJson(generator, version));
            }
        }
    }

    public record ApplyBonus(Items.VersionId enchantment, Formula formula,
                             LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("apply_bonus", version));
            object.addProperty("formula", formula.getType(generator, version));
            formula.getParameters(generator, version).ifPresent(json -> object.add("formula", json));
            addDefaultFields(object, generator, version);
            return object;
        }

        public interface Formula {
            String getType(LootTableGenerator generator, OverlayAccess.Overlay version);

            Optional<JsonObject> getParameters(LootTableGenerator generator, OverlayAccess.Overlay version);
        }

        public record OreDropsFormula() implements Formula {
            @Override
            public String getType(LootTableGenerator generator, OverlayAccess.Overlay version) {
                return generator.identifier("ore_drops", version);
            }

            @Override
            public Optional<JsonObject> getParameters(LootTableGenerator generator, OverlayAccess.Overlay version) {
                return Optional.empty();
            }
        }

        public record BinomialWithBonusCountFormula(int extra, float probability) implements Formula {
            @Override
            public String getType(LootTableGenerator generator, OverlayAccess.Overlay version) {
                return "minecraft:binomial_with_bonus_count";
            }

            @Override
            public Optional<JsonObject> getParameters(LootTableGenerator generator, OverlayAccess.Overlay version) {
                JsonObject parameters = new JsonObject();
                parameters.addProperty("extra", extra);
                parameters.addProperty("probability", probability);
                return Optional.of(parameters);
            }
        }

        public record UniformBonusCountFormula(float bonusMultiplier) implements Formula {
            @Override
            public String getType(LootTableGenerator generator, OverlayAccess.Overlay version) {
                return "minecraft:uniform_bonus_count";
            }

            @Override
            public Optional<JsonObject> getParameters(LootTableGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("bonus_multiplier", bonusMultiplier);
                return Optional.of(object);
            }
        }
    }

    public record CopyBlockEntityComponents(LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(111);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 33)
                throw new IllegalArgumentException("Copy Components cannot be used before 33");
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("copy_components", version));
            object.addProperty("source", "block_entity");
            return object;
        }
    }

    public record EnchantRandomly(boolean onlyCompatible, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("enchant_randomly", version));
            object.addProperty("only_compatible", onlyCompatible);
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record EnchantWithLevels(NumberProvider<Integer> levels, boolean treasure, LootCondition... condition) implements LootFunction {
        public EnchantWithLevels(NumberProvider<Integer> levels, LootCondition... condition) {
            this(levels, true, condition);
        }

        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(42);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("enchant_with_levels", version));
            object.add("levels", levels.getJson(generator, version, true));
            if (treasure && version.getDataPackVersion() < 42)
                object.addProperty("treasure", true);
            else if (!treasure && version.getDataPackVersion() >= 42)
                object.addProperty("options", "#minecraft:all");
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record ExplorationMapDiscard(LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 115)
                throw new IllegalArgumentException("Exploration map discard only seems to be used in 26.3+");
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("filtered", version));
            JsonObject itemFilter = new JsonObject();
            JsonObject predicates = new JsonObject();
            predicates.add(generator.identifier("map_id", version), new JsonObject());
            itemFilter.add("predicates", predicates);
            object.add("item_filter", itemFilter);
            JsonObject onFail = new JsonObject();
            onFail.addProperty("type", generator.identifier("discard", version));
            object.add("on_fail", onFail);
            return object;
        }
    }

    public record ExplorationMap(Items.VersionId destination, Decoration decoration, OptionalInt zoom,
                                 OptionalInt searchRadius, OptionalBoolean skipExistingChunks,
                                 LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("exploration_map", version));
            object.addProperty("destination", (version.getDataPackVersion() < 111 ? "" : "#") + generator.identifier(destination, version));
            object.addProperty("decoration", decoration.getName());
            if (zoom.isPresent())
                object.addProperty("zoom", zoom.getAsInt());
            if (searchRadius.isPresent())
                object.addProperty("search_radius", searchRadius.getAsInt());
            if (skipExistingChunks.isPresent())
                object.addProperty("skip_existing_chunks", skipExistingChunks.getAsBoolean());
            addDefaultFields(object, generator, version);
            return object;
        }

        public enum Decoration {
            MANSION, MONUMENT, RED_X, ABANDONED_CAMP, ANCIENT_CITY, TRIAL_CHAMBERS, MINESHAFT, DESERT_PYRAMID, JUNGLE_TEMPLE, OCEAN_RUIN_WARM,
            BANNER_MAGENTA, BANNER_YELLOW;

            public String getName() {
                return name().toLowerCase();
            }
        }
    }

    public record ExplosionDecay(LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("explosion_decay", version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record FillPlayerHead(Entity entity, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("fill_player_head", version));
            object.addProperty("entity", entity.getVersionId(generator.type).id(version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record CustomMobHead(Items.VersionId name, String texture, Items.VersionId noteBlockSound,
                                LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(33);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            if (version.getDataPackVersion() < 33) {
                object.addProperty("function", generator.identifier("set_nbt", version));
                object.addProperty("tag", "{SkullOwner:{Id:[I;0,0,0,0],Name:\"" + name.id(version) +
                        "\",Properties:{textures:[{Value:\"" + texture + "\"}]}}," +
                        "BlockEntityTag:{note_block_sound:\"" + generator.identifier(noteBlockSound, version) + "\"}}");
            } else {
                object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_components", version));
                JsonObject components = new JsonObject();
                components.addProperty(generator.identifier("note_block_sound", version), generator.identifier(noteBlockSound, version));
                components.addProperty(generator.identifier("item_name", version), version.getDataPackVersion() < 111 ? "\"" + name.id(version) + "\"" : name.id(version));
                JsonObject profile = new JsonObject();
                JsonArray properties = new JsonArray();
                JsonObject property = new JsonObject();
                property.addProperty("name", "textures");
                property.addProperty("value", texture);
                properties.add(property);
                profile.add("properties", properties);
                components.add(generator.identifier("profile", version), profile);
                object.add("components", components);
            }
            return object;
        }
    }

    public record FurnaceSmelt(LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("furnace_smelt", version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record LimitCount(NumberProvider<Integer> limit, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.add("limit", limit.getJson(generator, version, true));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record LootingEnchant(NumberProvider<Integer> count, OptionalInt limit, LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(42);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", version.getDataPackVersion() < 42 ? "looting_enchant" : "enchanted_count_increase");
            object.add("count", count.getJson(generator, version, true));
            if (limit.isPresent())
                object.addProperty("limit", limit.getAsInt());
            if (version.getDataPackVersion() >= 42)
                object.addProperty("enchantment", generator.identifier("looting", version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetAttributes(List<AttributeModifier> modifiers, boolean replace, LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(33);
            access.registerOverlay(44);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_attributes", version));
            JsonArray modifiers = new JsonArray();
            for (AttributeModifier modifier : this.modifiers)
                modifiers.add(modifier.getJson(generator, version));
            object.add("modifiers", modifiers);
            object.addProperty("replace", replace);
            addDefaultFields(object, generator, version);
            return object;
        }

        public record AttributeModifier(Items.VersionId attribute, Items.VersionId id, NumberProvider<Float> amount, Operation operation, Slot... slots) {
            public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
                JsonObject object = new JsonObject();
                object.addProperty("attribute", generator.identifier(attribute, version));
                object.addProperty(version.getDataPackVersion() < 44 ? "Name" : "id", generator.identifier(id, version));
                object.add("amount", amount.getJson(generator, version, true));
                object.addProperty("operation", operation.id(version));
                if (slots.length == 1)
                    object.addProperty("slot", slots[0].id(version));
                else if (slots.length > 1) {
                    JsonArray array = new JsonArray();
                    for (Slot slot : slots)
                        array.add(slot.id(version));
                    object.add("slot", array);
                }
                return object;
            }

            public enum Operation implements Items.VersionId {
                ADDITION {
                    @Override
                    public String id(int version) {
                        return "addition";
                    }
                },
                MULTIPLY_BASE {
                    @Override
                    public String id(int version) {
                        return version < 33 ? "multiply_base" : "add_multiplied_base";
                    }
                },
                MULTIPLY_TOTAL {
                    @Override
                    public String id(int version) {
                        return version < 33 ? "multiply_total" : "add_multiplied_total";
                    }
                }
            }
        }
    }

    public record SetCount(NumberProvider<Integer> count, boolean add, LootCondition... condition) implements LootFunction {
        public SetCount(NumberProvider<Integer> count, LootCondition... condition) {
            this(count, false, condition);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_count", version));
            object.add("count", count.getJson(generator, version, true));
            object.addProperty("add", add);
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetNbt(Items.VersionId tag, LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(33);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier(v -> v < 33 ? "set_nbt" : "set_custom_data", version));
            object.addProperty("tag", tag.id(version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetOminousBottleAmplifier(NumberProvider<Integer> amplifier, LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(37);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.getDataPackVersion() < 37)
                throw new IllegalArgumentException("Set Ominous Bottle Amplifier cannot be used before 37");
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_ominous_bottle_amplifier", version));
            object.add("amplifier", amplifier.getJson(generator, version, true));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetDamage(NumberProvider<Float> damage, boolean add, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_damage", version));
            object.add("damage", damage.getJson(generator, version, true));
            object.addProperty("add", add);
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetEnchantments(List<EnchantmentEntry> enchantments, boolean add, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_enchantments", version));
            JsonObject enchantments = new JsonObject();
            for (EnchantmentEntry entry : this.enchantments)
                enchantments.add(generator.identifier(entry.enchantment, version), entry.level.getJson(generator, version, true));
            object.add("enchantments", enchantments);
            object.addProperty("add", add);
            addDefaultFields(object, generator, version);
            return object;
        }

        public record EnchantmentEntry(Items.VersionId enchantment, NumberProvider<Integer> level) {}
    }

    public record SetInstrument(Items.VersionId tag, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_instrument", version));
            object.addProperty("options", generator.identifier(tag, version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetLootTable(Items.VersionId type, Items.VersionId lootTable, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_loot_table", version));
            object.addProperty("type", generator.identifier(type, version));
            object.addProperty("name", generator.identifier(lootTable, version));
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetPlayerHeadLore(LootCondition... condition) implements LootFunction {
        @Override
        public void registerOverlayVersion(OverlayAccess access) {
            LootFunction.super.registerOverlayVersion(access);
            access.registerOverlay(36);
        }

        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.index() < 3)
                throw new IllegalArgumentException("Player head lore requires 1.14");
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_lore", version));
            object.addProperty("entity", Entity.KILLER_PLAYER.getVersionId(generator.type).id(version));
            JsonArray lore = new JsonArray();
            JsonObject firstLore = new JsonObject();
            firstLore.addProperty("text", "Killed by ");
            firstLore.addProperty("color", "gold");
            firstLore.addProperty("italic", false);
            lore.add(firstLore);
            JsonObject secondLore = new JsonObject();
            secondLore.addProperty("selector", "@s");
            secondLore.addProperty("color", "yellow");
            lore.add(secondLore);
            object.add("lore", lore);
            if (version.getDataPackVersion() < 36)
                object.addProperty("replace", true);
            else
                object.addProperty("mode", "replace_all");
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetTranslatedName(Items.VersionId translationKey, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_name", version));
            JsonObject name = new JsonObject();
            name.addProperty("translate", translationKey.id(version));
            object.add("name", name);
            object.addProperty("target", "item_name");
            addDefaultFields(object, generator, version);
            return object;
        }
    }

    public record SetPotion(Items.VersionId potion, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            if (version.index() <= 8) {
                JsonObject object = new JsonObject();
                object.addProperty("function", generator.identifier("set_nbt", version));
                object.addProperty("tag", "{Potion:\"" + generator.identifier(potion, version) + "\"}");
                return object;
            } else {
                JsonObject object = new JsonObject();
                object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_potion", version));
                object.addProperty("id", generator.identifier(potion, version));
                addDefaultFields(object, generator, version);
                return object;
            }
        }
    }

    public record SetStewEffect(List<EffectInstance> effects, LootCondition... condition) implements LootFunction {
        @Override
        public JsonObject getJson(LootTableGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty(version.getDataPackVersion() < 111 ? "function" : "type", generator.identifier("set_stew_effect", version));
            JsonArray effects = new JsonArray();
            for (EffectInstance effectInstance : this.effects) {
                JsonObject instance = new JsonObject();
                instance.addProperty("type", generator.identifier(effectInstance.effect, version));
                instance.add("duration", effectInstance.duration.getJson(generator, version, true));
                effects.add(instance);
            }
            object.add("effects", effects);
            addDefaultFields(object, generator, version);
            return object;
        }

        public record EffectInstance(Items.VersionId effect, NumberProvider<Integer> duration) {}
    }
}