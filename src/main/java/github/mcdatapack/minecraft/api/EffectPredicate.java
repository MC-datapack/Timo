package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;

import java.util.Optional;

public record EffectPredicate(OptionalBoolean ambient, Optional<NumberProvider<Integer>> amplifier, Optional<NumberProvider<Integer>> duration, OptionalBoolean visible) {
    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (ambient.isPresent())
            object.addProperty("ambient", ambient.getAsBoolean());
        if (amplifier.isPresent())
            object.add("amplifier", amplifier.get().getJson(generator, version, false));
        if (duration.isPresent())
            object.add("duration", duration.get().getJson(generator, version, false));
        if (visible.isPresent())
            object.addProperty("visible", visible.getAsBoolean());
        return object;
    }
}