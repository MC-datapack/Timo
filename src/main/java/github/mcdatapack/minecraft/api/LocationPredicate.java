package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class LocationPredicate {
    private Optional<Items.VersionId> biome = Optional.empty();
    private Optional<Items.VersionId[]> biomes = Optional.empty();
    private Optional<Items.VersionId> dimension = Optional.empty();
    private Optional<Items.VersionId> fluid = Optional.empty();
    private Optional<Items.VersionId> fluidTag = Optional.empty();
    private Optional<NumberProvider<Integer>> light = Optional.empty();
    private Optional<NumberProvider<Double>> x = Optional.empty();
    private Optional<NumberProvider<Double>> y = Optional.empty();
    private Optional<NumberProvider<Double>> z = Optional.empty();
    private OptionalBoolean smokey = OptionalBoolean.empty();
    private Optional<Items.VersionId> structure = Optional.empty();
    private Optional<Items.VersionId> blockTag = Optional.empty();
    private List<Items.VersionId> block = new ArrayList<>();

    public LocationPredicate biome(Items.VersionId biome) {
        this.biome = Optional.of(biome);
        return this;
    }

    public LocationPredicate biomes(Items.VersionId... biomes) {
        this.biomes = Optional.of(biomes);
        return this;
    }

    public LocationPredicate dimension(Items.VersionId dimension) {
        this.dimension = Optional.of(dimension);
        return this;
    }

    public LocationPredicate fluid(Items.VersionId fluid) {
        this.fluid = Optional.of(fluid);
        return this;
    }

    public LocationPredicate fluidTag(Items.VersionId fluidTag) {
        this.fluidTag = Optional.of(fluidTag);
        return this;
    }

    public LocationPredicate light(NumberProvider<Integer> light) {
        this.light = Optional.of(light);
        return this;
    }

    public LocationPredicate x(NumberProvider<Double> x) {
        this.x = Optional.of(x);
        return this;
    }

    public LocationPredicate y(NumberProvider<Double> y) {
        this.y = Optional.of(y);
        return this;
    }

    public LocationPredicate z(NumberProvider<Double> z) {
        this.z = Optional.of(z);
        return this;
    }

    public LocationPredicate smokey(boolean smokey) {
        this.smokey = OptionalBoolean.of(smokey);
        return this;
    }

    public LocationPredicate structure(Items.VersionId structure) {
        this.structure = Optional.of(structure);
        return this;
    }

    public LocationPredicate blockTag(Items.VersionId blockTag) {
        this.blockTag = Optional.of(blockTag);
        return this;
    }

    public LocationPredicate addBlock(Items.VersionId block) {
        this.block.add(block);
        return this;
    }

    public void registerOverlays(OverlayAccess generator) {
        generator.registerOverlay(33);
    }

    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (biome.isPresent())
            object.addProperty(version.getDataPackVersion() < 33 ? "biome" : "biomes", generator.identifier(biome.get(), version));
        if (biomes.isPresent()) {
            if (version.getDataPackVersion() < 33)
                throw new IllegalArgumentException("Use single biome conditions in versions before 1.20.5");
            JsonArray array = new JsonArray();
            Arrays.stream(biomes.get()).map(biome -> generator.identifier(biome, version)).forEach(array::add);
            object.add("biomes", array);
        }
        if (dimension.isPresent())
            object.addProperty("dimension", generator.identifier(dimension.get(), version));
        if (fluid.isPresent()) {
            JsonObject fluid = new JsonObject();
            fluid.addProperty(version.getDataPackVersion() < 33 ? "fluid" : "fluids", generator.identifier(this.fluid.get(), version));
            object.add("fluid", fluid);
        } else if (fluidTag.isPresent()) {
            JsonObject fluid = new JsonObject();
            fluid.addProperty(version.getDataPackVersion() < 33 ? "tag" : "fluids", generator.identifier(this.fluidTag.get(), version));
            object.add("fluid", fluid);
        }
        if (light.isPresent())
            object.add("light", light.get().getJson(generator, version, false));
        if (x.or(() -> y).or(() -> z).isPresent()) {
            JsonObject position = new JsonObject();
            x.ifPresent(number -> position.add("x", number.getJson(generator, version, false)));
            y.ifPresent(number -> position.add("y", number.getJson(generator, version, false)));
            z.ifPresent(number -> position.add("z", number.getJson(generator, version, false)));
            object.add("position", position);
        }
        if (smokey.isPresent())
            object.addProperty("smokey", smokey.getAsBoolean());
        if (structure.isPresent())
            object.addProperty(version.getDataPackVersion() < 33 ? "structure" : "structures", generator.identifier(structure.get(), version));
        if (block.size() > 0) {
            JsonObject block = new JsonObject();
            JsonArray blocks = new JsonArray();
            for (Items.VersionId blockId : this.block)
                blocks.add(generator.identifier(blockId, version));
            block.add("blocks", blocks);
            object.add("block", block);
        } else if (blockTag.isPresent()) {
            JsonObject block = new JsonObject();
            block.addProperty(version.getDataPackVersion() < 33 ? "tag" : "blocks", generator.identifier(blockTag.get(), version));
            object.add("block", block);
        }
        return object;
    }
}