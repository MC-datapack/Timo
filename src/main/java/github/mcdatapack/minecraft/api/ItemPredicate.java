package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class ItemPredicate {
    private Optional<Either<List<Items.VersionId>, Items.VersionId>> items = Optional.empty();
    private Optional<Items.VersionId> tag = Optional.empty();
    private Optional<NumberProvider<Integer>> count = Optional.empty();
    private Optional<Map<Items.VersionId, Items.VersionId>> components = Optional.empty();
    private Optional<Map<Items.VersionId, NumberProvider<Integer>>> enchantments = Optional.empty();

    public ItemPredicate item(Items.VersionId item) {
        items = Optional.of(Either.right(item));
        return this;
    }

    public ItemPredicate items(Items.VersionId... items) {
        this.items = Optional.of(Either.left(List.of(items)));
        return this;
    }

    public ItemPredicate tag(Items.VersionId tag) {
        this.tag = Optional.of(tag);
        return this;
    }

    public ItemPredicate count(NumberProvider<Integer> count) {
        this.count = Optional.of(count);
        return this;
    }

    public ItemPredicate components(Map<Items.VersionId, Items.VersionId> components) {
        this.components = Optional.of(components);
        return this;
    }

    public ItemPredicate enchantments(Map<Items.VersionId, NumberProvider<Integer>> enchantments) {
        this.enchantments = Optional.of(enchantments);
        return this;
    }

    public void registerOverlays(OverlayAccess generator) {
        generator.registerOverlay(33);
    }

    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (version.getDataPackVersion() < 33) {
            if (items.isPresent()) {
                if (items.get().a().isPresent()) {
                    JsonArray items = new JsonArray();
                    for (Items.VersionId item : this.items.get().a().get())
                        items.add(generator.identifier(item, version));
                    object.add("items", items);
                } else {
                    JsonArray array = new JsonArray();
                    array.add(generator.identifier(items.get().b().get(), version));
                    object.add("items", array);
                }
            }
            if (tag.isPresent())
                object.addProperty("tag", generator.identifier(tag.get(), version));
            if (count.isPresent())
                object.add("count", count.get().getJson(generator, version, false));
            if (components.isPresent()) {
                JsonObject components = new JsonObject();
                for (Map.Entry<Items.VersionId, Items.VersionId> component : this.components.get().entrySet())
                    components.addProperty(generator.identifier(component.getKey(), version), generator.identifier(component.getValue(), version));
                object.add("components", components);
            }
            if (enchantments.isPresent()) {
                JsonArray enchantments = new JsonArray();
                for (Map.Entry<Items.VersionId, NumberProvider<Integer>> entry : this.enchantments.get().entrySet()) {
                    JsonObject enchantment = new JsonObject();
                    enchantment.addProperty("enchantment", generator.identifier(entry.getKey(), version));
                    enchantment.add("levels", entry.getValue().getJson(generator, version, false));
                    enchantments.add(enchantment);
                }
                object.add("enchantments", enchantments);
            }
        } else {
            if (items.isPresent()) {
                if (items.get().a().isPresent()) {
                    JsonArray items = new JsonArray();
                    for (Items.VersionId item : this.items.get().a().get())
                        items.add(generator.identifier(item, version));
                    object.add("items", items);
                } else {
                    JsonArray array = new JsonArray();
                    array.add(generator.identifier(items.get().b().get(), version));
                    object.add("items", array);
                }
            }
            if (tag.isPresent())
                object.addProperty("items", "#" + generator.identifier(tag.get(), version));
            if (count.isPresent())
                object.add("count", count.get().getJson(generator, version, false));
            if (components.isPresent()) {
                JsonObject components = new JsonObject();
                for (Map.Entry<Items.VersionId, Items.VersionId> component : this.components.get().entrySet())
                    components.addProperty(generator.identifier(component.getKey(), version), generator.identifier(component.getValue(), version));
                object.add("components", components);
            }
            if (enchantments.isPresent()) {
                JsonObject components = new JsonObject();
                JsonArray enchantments = new JsonArray();
                for (Map.Entry<Items.VersionId, NumberProvider<Integer>> entry : this.enchantments.get().entrySet()) {
                    JsonObject enchantment = new JsonObject();
                    enchantment.addProperty("enchantment", generator.identifier(entry.getKey(), version));
                    enchantment.add("levels", entry.getValue().getJson(generator, version, false));
                    enchantments.add(enchantment);
                }
                components.add(generator.identifier("enchantments", version), enchantments);
                object.add("predicates", components);
            }
        }
        return object;
    }

    public Optional<Either<List<Items.VersionId>, Items.VersionId>> items() {
        return items;
    }

    public Optional<NumberProvider<Integer>> count() {
        return count;
    }

    public Optional<Map<Items.VersionId, Items.VersionId>> components() {
        return components;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ItemPredicate) obj;
        return Objects.equals(this.items, that.items) &&
                Objects.equals(this.count, that.count) &&
                Objects.equals(this.components, that.components);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, count, components);
    }

    @Override
    public String toString() {
        return "ItemPredicate[" +
                "items=" + items + ", " +
                "count=" + count + ", " +
                "components=" + components + ']';
    }

}