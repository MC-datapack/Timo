package github.mcdatapack.minecraft.api;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Optional;

public record UniformNumber<T extends Number>(Optional<T> min, Optional<T> max) implements NumberProvider<T> {
    public UniformNumber(T min, T max) {
        this(Optional.of(min), Optional.of(max));
    }

    @Override
    public JsonElement getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version, boolean addType) {
        JsonObject object = new JsonObject();
        if (addType)
            object.addProperty("type", generator.identifier("uniform", version));
        min.ifPresent(t -> object.addProperty("min", t));
        max.ifPresent(t -> object.addProperty("max", t));
        return object;
    }
}
