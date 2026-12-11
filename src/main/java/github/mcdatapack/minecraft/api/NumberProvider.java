package github.mcdatapack.minecraft.api;

import com.google.gson.JsonElement;

public interface NumberProvider<T extends Number> {
    JsonElement getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version, boolean addType);
}
