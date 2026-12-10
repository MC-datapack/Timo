package github.mcdatapack.minecraft.api;

import com.google.gson.*;
import github.mcdatapack.minecraft.Items;

import java.io.*;
import java.util.*;

public class Generator implements OverlayAccess {
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .disableHtmlEscaping()
            .create();

    private final String version;
    private final int minVersion = 15, maxVersion;
    private final File resourceDict;
    private final Set<NbtFileCopier> nbtFileCopiers = new HashSet<>();
    final Set<Pair<Range, TypedGenerator>> generators = new LinkedHashSet<>();
    private final List<Integer> overlayVersions = new ArrayList<>();

    public Generator(String version, int maxVersion) {
        this.version = version;
        this.maxVersion = maxVersion;
        overlayVersions.add(minVersion);
        resourceDict = new File("src/main/resources");
    }

    @Override
    public void registerOverlay(int overlay) {
        if (overlay <= maxVersion && !overlayVersions.contains(overlay))
            overlayVersions.add(overlay);
        overlayVersions.sort(Comparator.comparingInt(i -> i));
    }

    @Override
    public int minVersion() {
        return minVersion;
    }

    @Override
    public int maxVersion() {
        return maxVersion;
    }

    @Override
    public File resourceDict() {
        return resourceDict;
    }

    public NbtFileCopier nbt(String namespace, String name) {
        NbtFileCopier generator = new NbtFileCopier(this, name, namespace);
        nbtFileCopiers.add(generator);
        return generator;
    }

    public RecipeGenerator.Shapeless shapeless(String namespace, String name) {
        return shapeless(namespace, name, Range.create());
    }

    public RecipeGenerator.Shaped shaped(String namespace, String name) {
        return shaped(namespace, name, Range.create());
    }

    public RecipeGenerator.Stonecutting stonecutting(String namespace, String name) {
        return stonecutting(namespace, name, Range.create());
    }

    public RecipeGenerator.Smelting smelting(String namespace, String name) {
        return smelting(namespace, name, Range.create());
    }

    public RecipeGenerator.Blasting blasting(String namespace, String name) {
        return blasting(namespace, name, Range.create());
    }

    public RecipeGenerator.Smoking smoking(String namespace, String name) {
        return smoking(namespace, name, Range.create());
    }

    public RecipeGenerator.CampfireCooking campfireCooking(String namespace, String name) {
        return campfireCooking(namespace, name, Range.create());
    }

    public RecipeGenerator.SmithingTransform smithing_transform(String namespace, String name) {
        return smithing_transform(namespace, name, Range.create());
    }

    public RecipeGenerator.SmithingTrim smithing_trim(String namespace, String name) {
        return smithing_trim(namespace, name, Range.create());
    }


    public RecipeGenerator.Shapeless shapeless(String namespace, String name, Range range) {
        RecipeGenerator.Shapeless generator = new RecipeGenerator.Shapeless(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.Shaped shaped(String namespace, String name, Range range) {
        RecipeGenerator.Shaped generator = new RecipeGenerator.Shaped(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.Stonecutting stonecutting(String namespace, String name, Range range) {
        RecipeGenerator.Stonecutting generator = new RecipeGenerator.Stonecutting(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.Smelting smelting(String namespace, String name, Range range) {
        RecipeGenerator.Smelting generator = new RecipeGenerator.Smelting(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.Blasting blasting(String namespace, String name, Range range) {
        RecipeGenerator.Blasting generator = new RecipeGenerator.Blasting(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.Smoking smoking(String namespace, String name, Range range) {
        RecipeGenerator.Smoking generator = new RecipeGenerator.Smoking(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.CampfireCooking campfireCooking(String namespace, String name, Range range) {
        RecipeGenerator.CampfireCooking generator = new RecipeGenerator.CampfireCooking(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.SmithingTransform smithing_transform(String namespace, String name, Range range) {
        RecipeGenerator.SmithingTransform generator = new RecipeGenerator.SmithingTransform(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.SmithingTrim smithing_trim(String namespace, String name, Range range) {
        RecipeGenerator.SmithingTrim generator = new RecipeGenerator.SmithingTrim(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public TagGenerator tag(TagGenerator.TagType type, String namespace, String name) {
        return tag(type, namespace, name, Range.create());
    }

    public TagGenerator tag(TagGenerator.TagType type, String namespace, String name, Range range) {
        TagGenerator generator = new TagGenerator(type, this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public TagGenerator blockTag(String namespace, String name) {
        return tag(TagGenerator.TagType.BLOCK, namespace, name);
    }

    public TagGenerator blockTag(String namespace, String name, Range range) {
        return tag(TagGenerator.TagType.BLOCK, namespace, name, range);
    }

    public TagGenerator itemTag(String namespace, String name) {
        return tag(TagGenerator.TagType.ITEM, namespace, name);
    }

    public TagGenerator itemTag(String namespace, String name, Range range) {
        return tag(TagGenerator.TagType.ITEM, namespace, name, range);
    }

    public TagGenerator biomeTag(String namespace, String name) {
        return tag(TagGenerator.TagType.WORLDGEN_BIOME, namespace, name);
    }

    public TagGenerator biomeTag(String namespace, String name, Range range) {
        return tag(TagGenerator.TagType.WORLDGEN_BIOME, namespace, name, range);
    }

    public TagGenerator structureTag(String namespace, String name) {
        return tag(TagGenerator.TagType.WORLDGEN_STRUCTURE, namespace, name);
    }

    public TagGenerator structureTag(String namespace, String name, Range range) {
        return tag(TagGenerator.TagType.WORLDGEN_STRUCTURE, namespace, name, range);
    }

    public DimensionTypeGenerator dimensionType(String namespace, String name) {
        return dimensionType(namespace, name, Range.create());
    }

    public DimensionTypeGenerator dimensionType(String namespace, String name, Range range) {
        DimensionTypeGenerator generator = new DimensionTypeGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public DimensionGenerator dimension(String namespace, String name) {
        return dimension(namespace, name, Range.create());
    }

    public DimensionGenerator dimension(String namespace, String name, Range range) {
        DimensionGenerator generator = new DimensionGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public BiomeGenerator biome(String namespace, String name) {
        return biome(namespace, name, Range.create());
    }

    public BiomeGenerator biome(String namespace, String name, Range range) {
        BiomeGenerator generator = new BiomeGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public PlacedFeatureGenerator placedFeature(String namespace, String name) {
        return placedFeature(namespace, name, Range.create());
    }

    public PlacedFeatureGenerator placedFeature(String namespace, String name, Range range) {
        PlacedFeatureGenerator generator = new PlacedFeatureGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public ConfiguredFeatureGenerator configuredFeature(String namespace, String name) {
        return configuredFeature(namespace, name, Range.create());
    }

    public ConfiguredFeatureGenerator configuredFeature(String namespace, String name, Range range) {
        ConfiguredFeatureGenerator generator = new ConfiguredFeatureGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public JigsawStructureGenerator jigsawStructure(String namespace, String name) {
        return jigsawStructure(namespace, name, Range.create());
    }

    public JigsawStructureGenerator jigsawStructure(String namespace, String name, Range range) {
        JigsawStructureGenerator generator = new JigsawStructureGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public TemplatePoolGenerator templatePool(String namespace, String name) {
        return templatePool(namespace, name, Range.create());
    }

    public TemplatePoolGenerator templatePool(String namespace, String name, Range range) {
        TemplatePoolGenerator generator = new TemplatePoolGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public StructureSetGenerator structureSet(String namespace, String name) {
        return structureSet(namespace, name, Range.create());
    }

    public StructureSetGenerator structureSet(String namespace, String name, Range range) {
        StructureSetGenerator generator = new StructureSetGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public NoiseSettingsGenerator noiseSettings(String namespace, String name) {
        return noiseSettings(namespace, name, Range.create());
    }

    public NoiseSettingsGenerator noiseSettings(String namespace, String name, Range range) {
        NoiseSettingsGenerator generator = new NoiseSettingsGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public FunctionGenerator function(String namespace, String name) {
        return function(namespace, name, Range.create());
    }

    public FunctionGenerator function(String namespace, String name, Range range) {
        FunctionGenerator generator = new FunctionGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public LootTableGenerator lootTable(String namespace, String name) {
        return lootTable(namespace, name, Range.create());
    }

    public LootTableGenerator lootTable(String namespace, String name, Range range) {
        LootTableGenerator generator = new LootTableGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public AdvancementGenerator advancement(String namespace, String name) {
        return advancement(namespace, name, Range.create());
    }

    public AdvancementGenerator advancement(String namespace, String name, Range range) {
        AdvancementGenerator generator = new AdvancementGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public PortalGenerator portal(String namespace, String name) {
        return portal(namespace, name, Range.create());
    }

    public PortalGenerator portal(String namespace, String name, Range range) {
        PortalGenerator generator = new PortalGenerator(this, name, namespace);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    private boolean delete(File dict) {
        boolean b = false;
        for (File file : dict.listFiles()) {
            if (file.isDirectory()) {
                b |= !(delete(file) && file.delete());
            } else
                b |= !file.delete();
        }
        return !b;
    }

    private boolean shouldGenerateFileForOverlay(TypedGenerator generator, int version, int minGeneratorVersion) {
        if (version <= minGeneratorVersion)
            return true;
        File file = generator.getFile(version);
        String data = generator.getFileContent(version);
        Pair<File, String> previous = overlayVersions.stream()
                .filter(i -> i >= minGeneratorVersion && i < version)
                .map(i -> Pair.of(generator.getFile(i), generator.getFileContent(i)))
                .toList()
                .getLast();
        return !previous.first().getAbsolutePath().split("data")[1].equals(file.getAbsolutePath().split("data")[1]) ||
                !data.equals(previous.second());
    }

    public void generate() {
        if (!resourceDict.isDirectory())
            throw new RuntimeException("Resources is not a dictionary");
        if (!delete(resourceDict))
            throw new RuntimeException("Failed to delete Resources dictionary");

        for (int version : overlayVersions) {
            for (Pair<Range, TypedGenerator> pair : generators) {
                if (pair.first().contains(version)) {
                    File file = pair.second().getFile(version);
                    String data = pair.second().getFileContent(version);
                    if (shouldGenerateFileForOverlay(pair.second(), version, pair.first().from()))
                        write(file, data);
                }
            }

            for (NbtFileCopier copier : nbtFileCopiers) {
                if (version == 15 || version == 45)
                    copier.copy(version);
            }
        }

        int maxVersion = (int) Math.pow(10, (int) Math.log10(this.maxVersion) + 1);
        File mcmeta = new File(resourceDict, "pack.mcmeta");
        JsonObject meta = new JsonObject();
        JsonObject pack = new JsonObject();
        pack.addProperty("pack_format", 15);
        JsonObject versionRange = new JsonObject();
        versionRange.addProperty("min_inclusive", minVersion);
        versionRange.addProperty("max_inclusive", maxVersion);
        pack.add("supported_formats", versionRange);
        pack.addProperty("min_format", minVersion);
        pack.addProperty("max_format", maxVersion);
        pack.addProperty("description", "This Data Pack adds many new recipes, advancements and structures. This Data Pack improves many Loot Tables.");
        meta.add("pack", pack);
        JsonObject overlays = new JsonObject();
        JsonArray entries = new JsonArray();
        for (int overlayVersion : overlayVersions) {
            if (overlayVersion == minVersion)
                continue;
            JsonObject entry = new JsonObject();
            JsonArray versions = new JsonArray();
            versions.add(overlayVersion);
            versions.add(maxVersion);
            entry.add("formats", versions);
            entry.addProperty("min_format", overlayVersion);
            entry.addProperty("max_format", maxVersion);
            entry.addProperty("directory", "overlay_" + overlayVersion);
            entries.add(entry);
        }
        overlays.add("entries", entries);
        meta.add("overlays", overlays);
        write(mcmeta, gson.toJson(meta));
    }

    private void write(File file, String object) {
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs())
            throw new RuntimeException("Failed to create Dictionary for File: " + file);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(object);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file", e);
        }
    }

    public record Range(int from, int to) {
        public static Range from(int from) {
            return new Range(from, 1000);
        }

        public static Range to(int to) {
            return new Range(15, to);
        }

        public static Range create() {
            return new Range(15, 1000);
        }

        public static Range intersection(Range a, Range b) {
            if (a.to < b.from)
                return null;
            return new Range(Math.max(a.from, b.from), Math.min(a.to, b.to));
        }

        public boolean contains(int version) {
            return version >= from && version <= to;
        }
    }

    public abstract static class TypedGenerator {
        protected final OverlayAccess generator;
        protected final String namespace, fileName;

        protected TypedGenerator(OverlayAccess generator, String fileName, String namespace) {
            this.generator = generator;
            this.namespace = namespace;
            this.fileName = fileName;
        }

        protected File getFile(int version) {
            File dict;
            if (version == generator.minVersion())
                dict = new File(generator.resourceDict(), "data/" + namespace + "/" + getTypeInfix(version));
            else
                dict = new File(generator.resourceDict(), "overlay_" + version + "/data/" + namespace + "/" + getTypeInfix(version));
            return new File(dict, fileName + ".json");
        }

        protected abstract String getTypeInfix(int version);

        protected abstract JsonObject createJson(int version);

        protected String getFileContent(int version) {
            return gson.toJson(createJson(version));
        }

        protected final String identifier(String string) {
            if (string.contains(":"))
                return string;
            else
                return "minecraft:" + string;
        }

        protected final String identifier(Items.VersionId id, int version) {
            if (id.id(version).contains(":"))
                return id.id(version);
            else
                return "minecraft:" + id.id(version);
        }
    }
}
