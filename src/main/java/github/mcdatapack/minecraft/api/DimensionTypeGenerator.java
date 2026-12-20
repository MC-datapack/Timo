package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

public class DimensionTypeGenerator extends Generator.TypedGenerator {
    private boolean ultrawarm = false,
            natural = true,
            piglinSafe = false,
            respawnAnkerWorks = false,
            bedWorks = true,
            hasRaids = true,
            hasSkylight = true,
            hasCeiling = false;
    private int coordinateScale = 1, minY, height, logicalHeight, monsterSpawnLightLevel, monsterSpawnBlockLightLimit;
    private float ambientLight = 0;
    private Items.VersionId infiniburnTag;

    protected DimensionTypeGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(90);
        generator.registerOverlay(93);
    }

    public DimensionTypeGenerator ultrawarm() {
        ultrawarm = true;
        return this;
    }

    public DimensionTypeGenerator unnatural() {
        natural = false;
        return this;
    }

    public DimensionTypeGenerator piglinSafe() {
        piglinSafe = true;
        return this;
    }

    public DimensionTypeGenerator respawnAnchers() {
        respawnAnkerWorks = true;
        return this;
    }

    public DimensionTypeGenerator noBeds() {
        bedWorks = false;
        return this;
    }

    public DimensionTypeGenerator noRaids() {
        hasRaids = false;
        return this;
    }

    public DimensionTypeGenerator noSkylight() {
        hasSkylight = false;
        return this;
    }

    public DimensionTypeGenerator ceiling() {
        hasCeiling = true;
        return this;
    }

    public DimensionTypeGenerator coordinateScale(int scale) {
        coordinateScale = scale;
        return this;
    }

    public DimensionTypeGenerator minY(int min) {
        minY = min;
        return this;
    }

    public DimensionTypeGenerator height(int h) {
        height = h;
        return this;
    }

    public DimensionTypeGenerator logicalHeight(int h) {
        logicalHeight = h;
        return this;
    }

    public DimensionTypeGenerator monsterSpawnLightLevel(int level) {
        monsterSpawnLightLevel = level;
        return this;
    }

    public DimensionTypeGenerator monsterSpawnBlockLightLimit(int level) {
        monsterSpawnBlockLightLimit = level;
        return this;
    }

    public DimensionTypeGenerator ambientLight(float level) {
        ambientLight = level;
        return this;
    }

    public DimensionTypeGenerator infiniburn(Items.VersionId tag) {
        infiniburnTag = tag;
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "dimension_type";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.index() < 5)
            throw new IllegalArgumentException("Dimension Types require 1.16");
        JsonObject object = new JsonObject();
        if (version.getDataPackVersion() < 6) {
            object.addProperty("ultrawarm", ultrawarm);
            object.addProperty("natural", natural);
            object.addProperty("piglin_safe", piglinSafe);
            object.addProperty("respawn_anchor_works", respawnAnkerWorks);
            object.addProperty("bed_works", bedWorks);
            object.addProperty("has_raids", hasRaids);
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
        } else if (version.getDataPackVersion() < 7) {
            object.addProperty("ultrawarm", ultrawarm);
            object.addProperty("natural", natural);
            object.addProperty("piglin_safe", piglinSafe);
            object.addProperty("respawn_anchor_works", respawnAnkerWorks);
            object.addProperty("bed_works", bedWorks);
            object.addProperty("has_raids", hasRaids);
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("coordinate_scale", coordinateScale);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
        } else if (version.getDataPackVersion() < 10) {
            object.addProperty("ultrawarm", ultrawarm);
            object.addProperty("natural", natural);
            object.addProperty("piglin_safe", piglinSafe);
            object.addProperty("respawn_anchor_works", respawnAnkerWorks);
            object.addProperty("bed_works", bedWorks);
            object.addProperty("has_raids", hasRaids);
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("coordinate_scale", coordinateScale);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
            object.addProperty("min_y", minY);
            object.addProperty("height", height);
        } else if (version.getDataPackVersion() < 90) {
            object.addProperty("ultrawarm", ultrawarm);
            object.addProperty("natural", natural);
            object.addProperty("piglin_safe", piglinSafe);
            object.addProperty("respawn_anchor_works", respawnAnkerWorks);
            object.addProperty("bed_works", bedWorks);
            object.addProperty("has_raids", hasRaids);
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("coordinate_scale", coordinateScale);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
            object.addProperty("min_y", minY);
            object.addProperty("height", height);
            object.addProperty("monster_spawn_light_level", monsterSpawnLightLevel);
            object.addProperty("monster_spawn_block_light_limit", monsterSpawnBlockLightLimit);
        } else if (version.getDataPackVersion() < 93) {
            JsonObject attributes = new JsonObject();
            if (ultrawarm) {
                attributes.addProperty("minecraft:gameplay/water_evaporates", true);
                attributes.addProperty("minecraft:gameplay/fast_lava", true);
            }
            if (natural) {
                attributes.addProperty("minecraft:gameplay/nether_portal_spawns_piglin", true);
            }
            if (piglinSafe) {
                attributes.addProperty("minecraft:gameplay/piglins_zombify", false);
            }
            if (respawnAnkerWorks) {
                attributes.addProperty("minecraft:gameplay/respawn_anchor_works", true);
            }
            if (!bedWorks) {
                JsonObject bedRule = new JsonObject();
                bedRule.addProperty("can_set_spawn", "never");
                bedRule.addProperty("can_sleep", "never");
                bedRule.addProperty("explodes", true);
                attributes.add("minecraft:gamerule/bed_rule", bedRule);
            }
            if (!hasRaids) {
                attributes.addProperty("gameplay/can_start_raid", false);
            }
            object.addProperty("natural", natural);
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("has_ender_dragon_fight", false);
            object.addProperty("coordinate_scale", coordinateScale);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
            object.addProperty("min_y", minY);
            object.addProperty("height", height);
            object.addProperty("monster_spawn_light_level", monsterSpawnLightLevel);
            object.addProperty("monster_spawn_block_light_limit", monsterSpawnBlockLightLimit);
        } else {
            JsonObject attributes = new JsonObject();
            if (ultrawarm) {
                attributes.addProperty("minecraft:gameplay/water_evaporates", true);
                attributes.addProperty("minecraft:gameplay/fast_lava", true);
            }
            if (natural) {
                attributes.addProperty("minecraft:gameplay/nether_portal_spawns_piglin", true);
                attributes.addProperty("minecraft:gameplay/creaking_active", true);
                attributes.addProperty("minecraft:gameplay/eyeblossom_open", true);
            }
            if (piglinSafe) {
                attributes.addProperty("minecraft:gameplay/piglins_zombify", false);
            }
            if (respawnAnkerWorks) {
                attributes.addProperty("minecraft:gameplay/respawn_anchor_works", true);
            }
            if (!bedWorks) {
                JsonObject bedRule = new JsonObject();
                bedRule.addProperty("can_set_spawn", "never");
                bedRule.addProperty("can_sleep", "never");
                bedRule.addProperty("explodes", true);
                attributes.add("minecraft:gamerule/bed_rule", bedRule);
            }
            if (!hasRaids) {
                attributes.addProperty("gameplay/can_start_raid", false);
            }
            object.addProperty("has_skylight", hasSkylight);
            object.addProperty("has_ceiling", hasCeiling);
            object.addProperty("has_ender_dragon_fight", false);
            object.addProperty("coordinate_scale", coordinateScale);
            object.addProperty("ambient_light", ambientLight);
            object.addProperty("logical_height", logicalHeight);
            object.addProperty("infiniburn", "#" + identifier(infiniburnTag, version));
            object.addProperty("min_y", minY);
            object.addProperty("height", height);
            object.addProperty("monster_spawn_light_level", monsterSpawnLightLevel);
            object.addProperty("monster_spawn_block_light_limit", monsterSpawnBlockLightLimit);
        }
        return object;
    }
}