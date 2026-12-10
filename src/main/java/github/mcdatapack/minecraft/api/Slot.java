package github.mcdatapack.minecraft.api;

import github.mcdatapack.minecraft.Items;

public enum Slot implements Items.VersionId {
    MAINHAND, OFFHAND, HEAD, CHEST, LEGS, FEET, BODY;

    @Override
    public String id(int version) {
        return name().toLowerCase();
    }
}