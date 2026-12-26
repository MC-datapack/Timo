package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.List;

public class TemplatePoolGenerator extends Generator.TypedGenerator {
    private Items.VersionId fallback = _ -> "minecraft:empty";
    private final List<Pair<Integer, SingePoolElement>> elements = new ArrayList<>();

    protected TemplatePoolGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public TemplatePoolGenerator fallback(Items.VersionId fallback) {
        this.fallback = fallback;
        return this;
    }

    public TemplatePoolGenerator addElement(int weight, SingePoolElement element) {
        elements.add(Pair.of(weight, element));
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/template_pool";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        object.addProperty("name", namespace + ":" + fileName);
        object.addProperty("fallback", identifier(fallback, version));
        JsonArray elements = new JsonArray();
        for (Pair<Integer, SingePoolElement> pair : this.elements) {
            JsonObject entry = new JsonObject();
            entry.addProperty("weight", pair.first());
            entry.add("element", pair.second().getJson(this, version));
            elements.add(entry);
        }
        object.add("elements", elements);
        return object;
    }

    public record SingePoolElement(Items.VersionId location, Items.VersionId processors, String projection) {
        public SingePoolElement(Items.VersionId location) {
            this(location, _ -> "minecraft:empty", "rigid");
        }

        public JsonObject getJson(TemplatePoolGenerator generator, OverlayAccess.Overlay version) {
            JsonObject object = new JsonObject();
            object.addProperty("element_type", generator.identifier("single_pool_element", version));
            object.addProperty("projection", projection);
            object.addProperty("location", generator.identifier(location, version));
            object.addProperty("processors", generator.identifier(processors, version));
            return object;
        }
    }
}