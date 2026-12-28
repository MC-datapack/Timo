package github.mcdatapack.timo.api;

import github.mcdatapack.timo.Items;

public enum Slot implements Items.VersionId {
    MAINHAND, OFFHAND, HEAD, CHEST, LEGS, FEET, BODY;

    @Override
    public String id(int version) {
        return name().toLowerCase();
    }
}