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

    private final Overlay minVersion, maxVersion;
    private final File resourceDict;
    private final Set<Pair<Range, NbtFileCopier>> nbtFileCopiers = new HashSet<>();
    final Set<Pair<Range, TypedGenerator>> generators = new LinkedHashSet<>();
    private final List<Overlay> overlayVersions = new ArrayList<>();

    public Generator(Overlay minVersion, Overlay maxVersion) {
        this.minVersion = minVersion;
        this.maxVersion = maxVersion;
        overlayVersions.add(minVersion);
        resourceDict = new File("src/main/resources");
    }

    @Override
    public void registerOverlay(Overlay overlay) {
        if (overlay.index() <= maxVersion.index() && !overlayVersions.contains(overlay))
            overlayVersions.add(overlay);
        overlayVersions.sort(Comparator.comparingInt(Overlay::index));
    }

    @Override
    public Overlay minVersion() {
        return minVersion;
    }

    @Override
    public Overlay maxVersion() {
        return maxVersion;
    }

    @Override
    public File resourceDict() {
        return resourceDict;
    }

    public NbtFileCopier nbt(String namespace, String name) {
        NbtFileCopier generator = new NbtFileCopier(this, name, namespace);
        nbtFileCopiers.add(Pair.of(Range.create(), generator));
        return generator;
    }

    public NbtFileCopier nbt(String namespace, String name, Range range) {
        NbtFileCopier generator = new NbtFileCopier(this, name, namespace);
        nbtFileCopiers.add(Pair.of(range, generator));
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

    public RecipeGenerator.SmithingTransform smithingTransform(String namespace, String name) {
        return smithingTransform(namespace, name, Range.create());
    }

    public RecipeGenerator.SmithingTrim smithingTrim(String namespace, String name) {
        return smithingTrim(namespace, name, Range.create());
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

    public RecipeGenerator.SmithingTransform smithingTransform(String namespace, String name, Range range) {
        RecipeGenerator.SmithingTransform generator = new RecipeGenerator.SmithingTransform(this, name, namespace, range);
        generators.add(Pair.of(range, generator));
        return generator;
    }

    public RecipeGenerator.SmithingTrim smithingTrim(String namespace, String name, Range range) {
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

    public ProcessorListGenerator processorList(String namespace, String name) {
        return processorList(namespace, name, Range.create());
    }

    public ProcessorListGenerator processorList(String namespace, String name, Range range) {
        ProcessorListGenerator generator = new ProcessorListGenerator(this, name, namespace);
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

    private boolean shouldGenerateFileForOverlay(TypedGenerator generator, Overlay overlay, Overlay minGeneratorVersion) {
        if (overlay.index() <= 15 || overlay.index() == minGeneratorVersion.index())
            return true;
        File file = generator.getFile(overlay);
        String data = generator.getFileContent(overlay);
        Pair<File, String> previous = overlayVersions.stream()
                .filter(i -> i.index() >= minGeneratorVersion.index() && i.index() < overlay.index())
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

        for (Overlay overlay : overlayVersions) {
            for (Pair<Range, TypedGenerator> pair : generators) {
                if (pair.first().contains(overlay)) {
                    File file = pair.second().getFile(overlay);
                    String data = pair.second().getFileContent(overlay);
                    if (shouldGenerateFileForOverlay(pair.second(), overlay, pair.first().from().orElse(minVersion)))
                        write(file, data);
                }
            }

            for (Pair<Range, NbtFileCopier> copier : nbtFileCopiers) {
                if (copier.first().from().isEmpty() && copier.first().to().isEmpty()) {
                    if ((overlay.getDataPackVersion() >= 10 && overlay.getDataPackVersion() <= 15) || overlay.getDataPackVersion() == 45)
                        copier.second().copy(overlay);
                } else {
                    if ((overlay == copier.first().from().get()) || (copier.first().from().get().index() < 45 && overlay.getDataPackVersion() == 45))
                        copier.second().copy(overlay);
                }
            }
        }

        {
            int maxVersion = (int) Math.pow(10, (int) Math.log10(this.maxVersion.getDataPackVersion()) + 1);
            File mcmeta = new File(resourceDict, "1.20/pack.mcmeta");
            JsonObject meta = new JsonObject();
            JsonObject pack = new JsonObject();
            pack.addProperty("pack_format", 15);
            JsonObject versionRange = new JsonObject();
            versionRange.addProperty("min_inclusive", 15);
            versionRange.addProperty("max_inclusive", maxVersion);
            pack.add("supported_formats", versionRange);
            pack.addProperty("min_format", 15);
            pack.addProperty("max_format", maxVersion);
            pack.addProperty("description", "This Data Pack adds many new recipes, advancements and structures. This Data Pack improves many Loot Tables.");
            meta.add("pack", pack);
            JsonObject overlays = new JsonObject();
            JsonArray entries = new JsonArray();
            for (Overlay overlay : overlayVersions) {
                if (overlay.index() <= 15)
                    continue;
                JsonObject entry = new JsonObject();
                JsonArray versions = new JsonArray();
                versions.add(overlay.getDataPackVersion());
                versions.add(maxVersion);
                entry.add("formats", versions);
                entry.addProperty("min_format", overlay.getDataPackVersion());
                entry.addProperty("max_format", maxVersion);
                entry.addProperty("directory", "overlay_" + overlay.getDataPackVersion());
                entries.add(entry);
            }
            overlays.add("entries", entries);
            meta.add("overlays", overlays);
            write(mcmeta, gson.toJson(meta));
        }

        for (MinecraftVersionOverlay overlay : overlayVersions.stream().filter(overlay -> overlay instanceof MinecraftVersionOverlay)
                .map(overlay -> (MinecraftVersionOverlay) overlay)
                .toList()) {
            File mcmeta = new File(resourceDict, overlay.minecraftVersion() + "/pack.mcmeta");
            JsonObject meta = new JsonObject();
            JsonObject pack = new JsonObject();
            pack.addProperty("pack_format", overlay.getDataPackVersion());
            pack.addProperty("description", "This Data Pack adds many new recipes, advancements and structures. This Data Pack improves many Loot Tables.");
            meta.add("pack", pack);
            write(mcmeta, gson.toJson(meta));
        }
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

    public record Range(Optional<Overlay> from, Optional<Overlay> to) {
        public Range(Overlay from, Overlay to) {
            this(Optional.of(from), Optional.of(to));
        }

        public static Range from(Overlay from) {
            return new Range(Optional.of(from), Optional.empty());
        }

        public static Range to(Overlay to) {
            return new Range(Optional.empty(), Optional.of(to));
        }

        public static Range create() {
            return new Range(Optional.empty(), Optional.empty());
        }

        public static Range intersection(Range a, Range b) {
            if (a.to.isPresent() && b.from.isPresent() && a.to.get().index() < b.from.get().index())
                return null;
            return new Range(a.from.isEmpty() ? b.from : (b.from.isEmpty() ? a.from : Optional.of(Overlay.byIndex(Math.max(a.from.get().index(), b.from.get().index())))),
                    a.to.isEmpty() ? b.to : (b.to.isEmpty() ? a.to : Optional.of(Overlay.byIndex(Math.min(a.to.get().index(), b.to.get().index())))));
        }

        public boolean contains(Overlay version) {
            return (from().isEmpty() || version.index() >= from.get().index()) && (to.isEmpty() || version.index() <= to.get().index());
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

        protected File getFile(Overlay overlay) {
            File dict = new File(generator.resourceDict(), overlay.getPrefix(namespace) + getTypeInfix(overlay));
            return new File(dict, fileName + ".json");
        }

        protected abstract String getTypeInfix(Overlay version);

        protected abstract JsonObject createJson(Overlay version);

        protected String getFileContent(Overlay version) {
            return gson.toJson(createJson(version));
        }

        protected final String identifier(String string, Overlay overlay) {
            if (overlay.index() == 2 || string.contains(":"))
                return string;
            else
                return  "minecraft:" + string;
        }

        protected final String identifier(Items.VersionId id, Overlay version) {
            if (id.id(version.index()).contains(":"))
                return id.id(version.index());
            else
                return "minecraft:" + id.id(version.index());
        }
    }
}
