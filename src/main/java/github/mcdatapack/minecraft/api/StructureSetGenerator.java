package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.List;

public class StructureSetGenerator extends Generator.TypedGenerator {
    private List<Pair<Integer, Items.VersionId>> structures = new ArrayList<>();
    private int salt = 0x1234567;
    private float frequency = 1;
    private int spacing, separation;

    protected StructureSetGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public StructureSetGenerator addStructure(int weight, Items.VersionId structure) {
        structures.add(Pair.of(weight, structure));
        return this;
    }

    public StructureSetGenerator salt(int salt) {
        this.salt = salt;
        return this;
    }

    public StructureSetGenerator frequency(float frequency) {
        this.frequency = frequency;
        return this;
    }

    public StructureSetGenerator spacing(int spacing) {
        this.spacing = spacing;
        return this;
    }

    public StructureSetGenerator separation(int separation) {
        this.separation = separation;
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/structure_set";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        JsonArray structures = new JsonArray();
        for (Pair<Integer, Items.VersionId> pair : this.structures) {
            JsonObject entry = new JsonObject();
            entry.addProperty("structure", identifier(pair.second(), version));
            entry.addProperty("weight", pair.first());
            structures.add(entry);
        }
        object.add("structures", structures);
        JsonObject placement = new JsonObject();
        placement.addProperty("type", identifier("random_spread", version));
        placement.addProperty("salt", salt);
        placement.addProperty("frequency_reduction_method", "default");
        placement.addProperty("frequency", frequency);
        placement.addProperty("spread_type", "linear");
        placement.addProperty("spacing", spacing);
        placement.addProperty("separation", separation);
        object.add("placement", placement);
        return object;
    }
}