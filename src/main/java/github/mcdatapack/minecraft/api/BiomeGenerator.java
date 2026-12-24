package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

public class BiomeGenerator extends Generator.TypedGenerator {
    private Category category;
    private double temperature, downfall;
    private boolean hasPrecipitation;
    private Effects effects;
    private Spawners spawners;
    private final List<Items.VersionId>[] features = new List[]{
            new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
            new ArrayList<>(), new ArrayList<>(), new ArrayList<>()
    };

    protected BiomeGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(49);
        generator.registerOverlay(90);
        generator.registerOverlay(111);
    }

    public BiomeGenerator category(Category category) {
        this.category = category;
        return this;
    }

    public BiomeGenerator temperature(double temperature) {
        this.temperature = temperature;
        return this;
    }

    public BiomeGenerator downfall(double downfall) {
        this.downfall = downfall;
        return this;
    }

    public BiomeGenerator hasPrecipitation(boolean precipitation) {
        this.hasPrecipitation = precipitation;
        return this;
    }

    public BiomeGenerator effects(Effects effects) {
        this.effects = effects;
        return this;
    }

    public BiomeGenerator spawners(Spawners spawners) {
        this.spawners = spawners;
        return this;
    }

    public BiomeGenerator feature(DecorationStep step, Items.VersionId feature) {
        features[step.ordinal()].add(feature);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/biome";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 6)
            throw new IllegalArgumentException("Biomes require 1.16.2");
        JsonObject object = new JsonObject();
        if (version.getDataPackVersion() < 11) {
            if (version.getDataPackVersion() <= 9)
                object.addProperty("category", category.getName());
            object.addProperty("temperature", temperature);
            object.addProperty("downfall", downfall);
            object.addProperty("precipitation", hasPrecipitation ? (temperature < 0 ? "snow" : "rain") : "none");
            JsonObject effects = new JsonObject();
            effects.addProperty("sky_color", this.effects.skyColor);
            effects.addProperty("fog_color", this.effects.fogColor);
            effects.addProperty("water_color", this.effects.waterColor);
            effects.addProperty("water_fog_color", this.effects.waterFogColor);
            effects.addProperty("grass_color", this.effects.grassColor);
            effects.addProperty("foliage_color", this.effects.foliageColor);
            effects.addProperty("ambient_sound", this.effects.ambientSound);
            object.add("effects", effects);
            JsonObject spawners = new JsonObject();
            JsonArray creatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.creature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                creatureSpawners.add(spawnerObject);
            }
            spawners.add("creature", creatureSpawners);
            JsonArray monsterSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.monster) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                monsterSpawners.add(spawnerObject);
            }
            spawners.add("monster", monsterSpawners);
            JsonArray ambientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.ambient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                ambientSpawners.add(spawnerObject);
            }
            spawners.add("ambient", ambientSpawners);
            JsonArray axolotlSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.axolotl) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                axolotlSpawners.add(spawnerObject);
            }
            spawners.add("axolotls", axolotlSpawners);
            JsonArray undergroundWaterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.undergroundWaterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                undergroundWaterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("underground_water_creature", undergroundWaterCreatureSpawners);
            JsonArray waterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("water_creature", waterCreatureSpawners);
            JsonArray waterAmbientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterAmbient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterAmbientSpawners.add(spawnerObject);
            }
            spawners.add("water_ambient", waterAmbientSpawners);
            JsonArray miscSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.misc) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                miscSpawners.add(spawnerObject);
            }
            spawners.add("misc", miscSpawners);
            object.add("spawners", spawners);
            object.add("spawn_costs", new JsonObject());
            object.add("carvers", new JsonObject());
            JsonArray features = new JsonArray();
            for (List<Items.VersionId> featureSet : this.features) {
                JsonArray setArray = new JsonArray();
                for (Items.VersionId feature : featureSet) {
                    setArray.add(identifier(feature, version));
                }
                features.add(setArray);
            }
            object.add("features", features);
        } else if (version.getDataPackVersion() < 49) {
            object.addProperty("temperature", temperature);
            object.addProperty("downfall", downfall);
            object.addProperty("has_precipitation", hasPrecipitation);
            JsonObject effects = new JsonObject();
            effects.addProperty("sky_color", this.effects.skyColor);
            effects.addProperty("fog_color", this.effects.fogColor);
            effects.addProperty("water_color", this.effects.waterColor);
            effects.addProperty("water_fog_color", this.effects.waterFogColor);
            effects.addProperty("grass_color", this.effects.grassColor);
            effects.addProperty("foliage_color", this.effects.foliageColor);
            effects.addProperty("ambient_sound", this.effects.ambientSound);
            object.add("effects", effects);
            JsonObject spawners = new JsonObject();
            JsonArray creatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.creature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                creatureSpawners.add(spawnerObject);
            }
            spawners.add("creature", creatureSpawners);
            JsonArray monsterSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.monster) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                monsterSpawners.add(spawnerObject);
            }
            spawners.add("monster", monsterSpawners);
            JsonArray ambientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.ambient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                ambientSpawners.add(spawnerObject);
            }
            spawners.add("ambient", ambientSpawners);
            JsonArray axolotlSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.axolotl) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                axolotlSpawners.add(spawnerObject);
            }
            spawners.add("axolotls", axolotlSpawners);
            JsonArray undergroundWaterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.undergroundWaterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                undergroundWaterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("underground_water_creature", undergroundWaterCreatureSpawners);
            JsonArray waterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("water_creature", waterCreatureSpawners);
            JsonArray waterAmbientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterAmbient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterAmbientSpawners.add(spawnerObject);
            }
            spawners.add("water_ambient", waterAmbientSpawners);
            JsonArray miscSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.misc) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                miscSpawners.add(spawnerObject);
            }
            spawners.add("misc", miscSpawners);
            object.add("spawners", spawners);
            object.add("spawn_costs", new JsonObject());
            object.add("carvers", new JsonObject());
            JsonArray features = new JsonArray();
            for (List<Items.VersionId> featureSet : this.features) {
                JsonArray setArray = new JsonArray();
                for (Items.VersionId feature : featureSet) {
                    setArray.add(identifier(feature, version));
                }
                features.add(setArray);
            }
            object.add("features", features);
        } else if (version.getDataPackVersion() < 90) {
            object.addProperty("temperature", temperature);
            object.addProperty("downfall", downfall);
            object.addProperty("has_precipitation", hasPrecipitation);
            JsonObject effects = new JsonObject();
            effects.addProperty("sky_color", this.effects.skyColor);
            effects.addProperty("fog_color", this.effects.fogColor);
            effects.addProperty("water_color", this.effects.waterColor);
            effects.addProperty("water_fog_color", this.effects.waterFogColor);
            effects.addProperty("grass_color", this.effects.grassColor);
            effects.addProperty("foliage_color", this.effects.foliageColor);
            effects.addProperty("ambient_sound", this.effects.ambientSound);
            object.add("effects", effects);
            JsonObject spawners = new JsonObject();
            JsonArray creatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.creature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                creatureSpawners.add(spawnerObject);
            }
            spawners.add("creature", creatureSpawners);
            JsonArray monsterSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.monster) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                monsterSpawners.add(spawnerObject);
            }
            spawners.add("monster", monsterSpawners);
            JsonArray ambientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.ambient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                ambientSpawners.add(spawnerObject);
            }
            spawners.add("ambient", ambientSpawners);
            JsonArray axolotlSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.axolotl) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                axolotlSpawners.add(spawnerObject);
            }
            spawners.add("axolotls", axolotlSpawners);
            JsonArray undergroundWaterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.undergroundWaterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                undergroundWaterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("underground_water_creature", undergroundWaterCreatureSpawners);
            JsonArray waterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("water_creature", waterCreatureSpawners);
            JsonArray waterAmbientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterAmbient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterAmbientSpawners.add(spawnerObject);
            }
            spawners.add("water_ambient", waterAmbientSpawners);
            JsonArray miscSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.misc) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                miscSpawners.add(spawnerObject);
            }
            spawners.add("misc", miscSpawners);
            object.add("spawners", spawners);
            object.add("spawn_costs", new JsonObject());
            object.add("carvers", new JsonArray());
            JsonArray features = new JsonArray();
            for (List<Items.VersionId> featureSet : this.features) {
                JsonArray setArray = new JsonArray();
                for (Items.VersionId feature : featureSet) {
                    setArray.add(identifier(feature, version));
                }
                features.add(setArray);
            }
            object.add("features", features);
        } else if (version.getDataPackVersion() < 111) {
            object.addProperty("temperature", temperature);
            object.addProperty("downfall", downfall);
            object.addProperty("has_precipitation", hasPrecipitation);
            JsonObject attributes = new JsonObject();
            attributes.addProperty("minecraft:visual/fog_color", this.effects.fogColor);
            attributes.addProperty("minecraft:visual/sky_color", this.effects.skyColor);
            attributes.addProperty("minecraft:visual/water_fog_color", this.effects.waterFogColor);
            object.add("attributes", attributes);
            JsonObject effects = new JsonObject();
            effects.addProperty("water_color", this.effects.waterColor);
            effects.addProperty("grass_color", this.effects.grassColor);
            effects.addProperty("foliage_color", this.effects.foliageColor);
            object.add("effects", effects);
            JsonObject spawners = new JsonObject();
            JsonArray creatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.creature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                creatureSpawners.add(spawnerObject);
            }
            spawners.add("creature", creatureSpawners);
            JsonArray monsterSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.monster) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                monsterSpawners.add(spawnerObject);
            }
            spawners.add("monster", monsterSpawners);
            JsonArray ambientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.ambient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                ambientSpawners.add(spawnerObject);
            }
            spawners.add("ambient", ambientSpawners);
            JsonArray axolotlSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.axolotl) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                axolotlSpawners.add(spawnerObject);
            }
            spawners.add("axolotls", axolotlSpawners);
            JsonArray undergroundWaterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.undergroundWaterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                undergroundWaterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("underground_water_creature", undergroundWaterCreatureSpawners);
            JsonArray waterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterCreatureSpawners.add(spawnerObject);
            }
            spawners.add("water_creature", waterCreatureSpawners);
            JsonArray waterAmbientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterAmbient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                waterAmbientSpawners.add(spawnerObject);
            }
            spawners.add("water_ambient", waterAmbientSpawners);
            JsonArray miscSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.misc) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                spawnerObject.addProperty("minCount", spawner.minCount);
                spawnerObject.addProperty("maxCount", spawner.maxCount);
                miscSpawners.add(spawnerObject);
            }
            spawners.add("misc", miscSpawners);
            object.add("spawners", spawners);
            object.add("spawn_costs", new JsonObject());
            object.add("carvers", new JsonArray());
            JsonArray features = new JsonArray();
            for (List<Items.VersionId> featureSet : this.features) {
                JsonArray setArray = new JsonArray();
                for (Items.VersionId feature : featureSet) {
                    setArray.add(identifier(feature, version));
                }
                features.add(setArray);
            }
            object.add("features", features);
        } else {
            object.addProperty("temperature", temperature);
            object.addProperty("downfall", downfall);
            object.addProperty("has_precipitation", hasPrecipitation);
            JsonObject attributes = new JsonObject();
            attributes.addProperty("minecraft:visual/fog_color", this.effects.fogColor);
            attributes.addProperty("minecraft:visual/sky_color", this.effects.skyColor);
            attributes.addProperty("minecraft:visual/water_fog_color", this.effects.waterFogColor);
            JsonObject spawners = new JsonObject();
            spawners.add("spawn_costs", new JsonObject());
            JsonObject spawnersByCategory = new JsonObject();
            JsonArray creatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.creature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                creatureSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("creature", creatureSpawners);
            JsonArray monsterSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.monster) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                monsterSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("monster", monsterSpawners);
            JsonArray ambientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.ambient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                ambientSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("ambient", ambientSpawners);
            JsonArray axolotlSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.axolotl) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                axolotlSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("axolotls", axolotlSpawners);
            JsonArray undergroundWaterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.undergroundWaterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                undergroundWaterCreatureSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("underground_water_creature", undergroundWaterCreatureSpawners);
            JsonArray waterCreatureSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterCreature) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                waterCreatureSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("water_creature", waterCreatureSpawners);
            JsonArray waterAmbientSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.waterAmbient) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                waterAmbientSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("water_ambient", waterAmbientSpawners);
            JsonArray miscSpawners = new JsonArray();
            for (Spawner spawner : this.spawners.misc) {
                JsonObject spawnerObject = new JsonObject();
                spawnerObject.addProperty("type", identifier(spawner.type, version));
                spawnerObject.addProperty("weight", spawner.weight);
                JsonObject count = new JsonObject();
                count.addProperty("type", "minecraft:uniform");
                count.addProperty("min_inclusive", spawner.minCount);
                count.addProperty("max_inclusive", spawner.maxCount);
                spawnerObject.add("count", count);
                miscSpawners.add(spawnerObject);
            }
            spawnersByCategory.add("misc", miscSpawners);
            spawners.add("spawns_by_category", spawnersByCategory);
            attributes.add("minecraft:gameplay/natural_mob_spawns", spawners);
            object.add("attributes", attributes);
            JsonObject effects = new JsonObject();
            effects.addProperty("water_color", this.effects.waterColor);
            effects.addProperty("grass_color", this.effects.grassColor);
            effects.addProperty("foliage_color", this.effects.foliageColor);
            object.add("effects", effects);
            object.add("carvers", new JsonArray());
            JsonArray features = new JsonArray();
            for (List<Items.VersionId> featureSet : this.features) {
                JsonArray setArray = new JsonArray();
                for (Items.VersionId feature : featureSet) {
                    setArray.add(identifier(feature, version));
                }
                features.add(setArray);
            }
            object.add("features", features);
        }
        return object;
    }

    public record Spawner(Items.VersionId type, int weight, int minCount, int maxCount) {}

    public record Spawners(Spawner[] creature, Spawner[] monster, Spawner[] ambient, Spawner[] axolotl,
                           Spawner[] undergroundWaterCreature, Spawner[] waterCreature,
                           Spawner[] waterAmbient, Spawner[] misc) {}

    public record Effects(int skyColor, int fogColor, int waterColor, int waterFogColor, int grassColor,
                          int foliageColor, String ambientSound, OptionalInt dryFoliageColor) {}

    public enum Category {
        BEACH, DESERT, EXTREME_HILLS, FOREST, ICY, JUNGLE, MESA, MUSHROOM, MOUNTAIN, NETHER, NONE, OCEAN, PLAINS, RIVER, SAVANNA, SWAMP, TAIGA, THE_END, UNDERGROUND;

        public String getName() {
            return name().toLowerCase();
        }
    }
}