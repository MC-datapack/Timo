package github.mcdatapack.minecraft.api;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public record ConstantNumber<T extends Number>(T constant) implements NumberProvider<T> {
    @Override
    public JsonElement getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version, boolean addType) {
        return new JsonPrimitive(constant);
    }
}
