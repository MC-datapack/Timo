package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.Optional;

public class JigsawStructureGenerator extends Generator.TypedGenerator {
    private Items.VersionId biome;
    private DecorationStep step;
    private TerrainAdaption adaption;
    private Items.VersionId startPool;
    private int size;
    private Height startHeight;
    private int maxDistanceFromCenter;
    private boolean useExpansionHack = false;
    private LiquidSettings liquidSettings = LiquidSettings.APPLY_WATERLOGGING;
    private Optional<Heightmap> projectStartToHeightmap = Optional.empty();

    protected JigsawStructureGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public JigsawStructureGenerator generatesIn(Items.VersionId biome) {
        this.biome = biome;
        return this;
    }

    public JigsawStructureGenerator step(DecorationStep step) {
        this.step = step;
        return this;
    }

    public JigsawStructureGenerator terrainAdaption(TerrainAdaption adaption) {
        this.adaption = adaption;
        return this;
    }

    public JigsawStructureGenerator startPool(Items.VersionId startPool) {
        this.startPool = startPool;
        return this;
    }

    public JigsawStructureGenerator size(int size) {
        this.size = size;
        return this;
    }

    public JigsawStructureGenerator startHeight(Height height) {
        this.startHeight = height;
        return this;
    }

    public JigsawStructureGenerator maxDistanceFromCenter(int maxDistanceFromCenter) {
        this.maxDistanceFromCenter = maxDistanceFromCenter;
        return this;
    }

    public JigsawStructureGenerator useExpansionHack() {
        useExpansionHack = true;
        return this;
    }

    public JigsawStructureGenerator liquidSettings(LiquidSettings settings) {
        this.liquidSettings = settings;
        return this;
    }

    public JigsawStructureGenerator projectStartToHeightmap(Heightmap heightmap) {
        this.projectStartToHeightmap = Optional.of(heightmap);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/structure";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 10)
            throw new IllegalArgumentException("Structures require 1.19");
        JsonObject object = new JsonObject();
        object.addProperty("type", identifier("jigsaw", version));
        object.addProperty("biomes", identifier(biome, version));
        object.addProperty("step", step.getName());
        object.addProperty("terrain_adaption", adaption.getName());
        object.add("spawn_overrides", new JsonObject());
        object.addProperty("start_pool", identifier(startPool, version));
        object.addProperty("size", size);
        if (projectStartToHeightmap.isPresent())
            object.addProperty("project_start_to_heightmap", projectStartToHeightmap.get().name());
        object.add("start_height", startHeight.getJson(this, version));
        object.addProperty("max_distance_from_center", maxDistanceFromCenter);
        object.addProperty("use_expansion_hack", useExpansionHack);
        object.addProperty("liquid_settings", liquidSettings.getName());
        return object;
    }

    public enum TerrainAdaption {
        NONE, BEARD_THIN, BEARD_BOX, BURY, ENCAPSULATE;

        public String getName() {
            return name().toLowerCase();
        }
    }

    public enum LiquidSettings {
        APPLY_WATERLOGGING, IGNORE_WATERLOGGING;

        public String getName() {
            return name().toLowerCase();
        }
    }

    public interface Height {
        JsonObject getJson(JigsawStructureGenerator generator, OverlayAccess.Overlay version);
    }

    public record AbsoluteHeight(int y) implements Height {
        @Override
        public JsonObject getJson(JigsawStructureGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("absolute", y);
            return object;
        }
    }

    public record UniformHeight(Height min, Height max) implements Height {
        @Override
        public JsonObject getJson(JigsawStructureGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("type", generator.identifier("uniform", version));
            object.add("min_inclusive", min.getJson(generator, version));
            object.add("max_inclusive", max.getJson(generator, version));
            return object;
        }
    }
}