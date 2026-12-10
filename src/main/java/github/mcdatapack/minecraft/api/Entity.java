package github.mcdatapack.minecraft.api;

import com.google.common.collect.ImmutableMap;
import github.mcdatapack.minecraft.Items;

import java.util.Map;

public enum Entity {
    THIS(ImmutableMap.<LootTableGenerator.LootContext, Items.VersionId>builder()
            .put(LootTableGenerator.LootContext.CHEST, _ -> "this")
            .put(LootTableGenerator.LootContext.FISHING, _ -> "this")
            .put(LootTableGenerator.LootContext.ENTITY, _ -> "this")
            .put(LootTableGenerator.LootContext.EQUIPMENT, _ -> "this")
            .put(LootTableGenerator.LootContext.VAULT, _ -> "this")
            .put(LootTableGenerator.LootContext.GIFT, _ -> "this")
            .put(LootTableGenerator.LootContext.BARTER, _ -> "this")
            .put(LootTableGenerator.LootContext.ADVANCEMENT_REWARD, _ -> "this")
            .put(LootTableGenerator.LootContext.BLOCK, _ -> "this")
            .put(LootTableGenerator.LootContext.SHEARING, _ -> "this")
            .build()) {
        @Override
        public void registerOverlays(OverlayAccess generator) {}
    },
    KILLER(ImmutableMap.<LootTableGenerator.LootContext, Items.VersionId>builder()
            .put(LootTableGenerator.LootContext.ENTITY, v -> v < 42 ? "killer" : "attacker")
            .build()) {
        @Override
        public void registerOverlays(OverlayAccess generator) {
            generator.registerOverlay(42);
        }
    },
    DIRECT_KILLER(ImmutableMap.<LootTableGenerator.LootContext, Items.VersionId>builder()
            .put(LootTableGenerator.LootContext.ENTITY, v ->  v < 42 ? "direct_killer" : "direct_attacker")
            .build()) {
        @Override
        public void registerOverlays(OverlayAccess generator) {
            generator.registerOverlay(42);
        }
    },
    KILLER_PLAYER(ImmutableMap.<LootTableGenerator.LootContext, Items.VersionId>builder()
            .put(LootTableGenerator.LootContext.ENTITY, v -> v < 42 ? "killer_player" : "attacking_player")
            .build()) {
        @Override
        public void registerOverlays(OverlayAccess generator) {
            generator.registerOverlay(42);
        }
    };

    private final Map<LootTableGenerator.LootContext, Items.VersionId> names;

    Entity(Map<LootTableGenerator.LootContext, Items.VersionId> names) {
        this.names = names;
    }

    public abstract void registerOverlays(OverlayAccess generator);

    public Items.VersionId getVersionId(LootTableGenerator.LootContext context) {
        if (!names.containsKey(context))
            throw new UnsupportedOperationException("Type " + context + " does not provide " + name());
        return names.get(context);
    }
}