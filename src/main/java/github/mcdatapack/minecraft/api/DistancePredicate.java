package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;

public record DistancePredicate(OptionalFloat x, OptionalFloat y, OptionalFloat z, OptionalFloat absolute, OptionalFloat horizontal) {
    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (x.isPresent())
            object.addProperty("x", x.getAsFloat());
        if (y.isPresent())
            object.addProperty("y", y.getAsFloat());
        if (z.isPresent())
            object.addProperty("z", z.getAsFloat());
        if (absolute.isPresent())
            object.addProperty("absolute", absolute.getAsFloat());
        if (horizontal.isPresent())
            object.addProperty("horizontal", horizontal.getAsFloat());
        return object;
    }
}