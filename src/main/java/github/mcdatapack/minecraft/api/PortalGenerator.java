package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.Optional;

public class PortalGenerator extends Generator.TypedGenerator {
    private Items.VersionId block;
    private Items.VersionId dim;
    private int r, g, b;
    private Optional<IgnitionType> ignitionType = Optional.empty();
    private Optional<Items.VersionId> ignitionBlock = Optional.empty();
    private Optional<Items.VersionId> returnDim = Optional.empty();

    protected PortalGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public PortalGenerator block(Items.VersionId block) {
        this.block = block;
        return this;
    }

    public PortalGenerator dim(Items.VersionId dim) {
        this.dim = dim;
        return this;
    }

    public PortalGenerator r(int r) {
        this.r = r;
        return this;
    }

    public PortalGenerator g(int g) {
        this.g = g;
        return this;
    }

    public PortalGenerator b(int b) {
        this.b = b;
        return this;
    }

    public PortalGenerator ignitionType(IgnitionType type) {
        ignitionType = Optional.of(type);
        return this;
    }

    public PortalGenerator ignitionBlock(Items.VersionId block) {
        ignitionBlock = Optional.of(block);
        return this;
    }

    public PortalGenerator returnDim(Items.VersionId returnDim) {
        this.returnDim = Optional.of(returnDim);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "portals";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        object.addProperty("block", identifier(block, version));
        object.addProperty("dim", identifier(dim, version));
        object.addProperty("r", r);
        object.addProperty("g", g);
        object.addProperty("b", b);
        if (ignitionType.isPresent())
            object.addProperty("ignitionType", ignitionType.get().name());
        if (ignitionBlock.isPresent())
            object.addProperty("ignitionBlock", identifier(ignitionBlock.get(), version));
        if (returnDim.isPresent())
            object.addProperty("returnDim", identifier(returnDim.get(), version));
        return object;
    }

    public enum IgnitionType {
        BLOCK, FLUID, ITEM
    }
}