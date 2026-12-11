package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;

import java.util.Optional;

public final class DamagePredicate {
    private OptionalBoolean blocked = OptionalBoolean.empty();
    private Optional<NumberProvider<Double>> dealt = Optional.empty();
    private Optional<NumberProvider<Double>> taken = Optional.empty();
    private Optional<EntityPredicate> sourceEntity = Optional.empty();
    private Optional<DamageTypePredicate> type = Optional.empty();

    public void registerOverlays(OverlayAccess generator) {
        sourceEntity.ifPresent(entityPredicate -> entityPredicate.registerOverlays(generator));
        type.ifPresent(damageTypePredicate -> damageTypePredicate.registerOverlays(generator));
    }

    public DamagePredicate blocked(boolean blocked) {
        this.blocked = OptionalBoolean.of(blocked);
        return this;
    }

    public DamagePredicate dealt(NumberProvider<Double> dealt) {
        this.dealt = Optional.of(dealt);
        return this;
    }

    public DamagePredicate taken(NumberProvider<Double> taken) {
        this.taken = Optional.of(taken);
        return this;
    }

    public DamagePredicate sourceEntity(EntityPredicate sourceEntity) {
        this.sourceEntity = Optional.of(sourceEntity);
        return this;
    }

    public DamagePredicate type(DamageTypePredicate type) {
        this.type = Optional.of(type);
        return this;
    }

    public JsonObject getJson(Generator.TypedGenerator generator, OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        if (blocked.isPresent())
            object.addProperty("blocked", blocked.getAsBoolean());
        if (dealt.isPresent())
            object.add("dealt", dealt.get().getJson(generator, version, false));
        if (taken.isPresent())
            object.add("taken", taken.get().getJson(generator, version, false));
        if (sourceEntity.isPresent())
            object.add("source_entity", sourceEntity.get().getJson(generator, version));
        if (type.isPresent())
            object.add("type", type.get().getJson(generator, version));
        return object;
    }
}