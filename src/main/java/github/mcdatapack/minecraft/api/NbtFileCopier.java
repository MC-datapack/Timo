package github.mcdatapack.minecraft.api;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

public class NbtFileCopier {
    private String nbtFile;
    private final OverlayAccess generator;
    private final String fileName, namespace;

    protected NbtFileCopier(OverlayAccess generator, String fileName, String namespace) {
        this.generator = generator;
        this.fileName = fileName;
        this.namespace = namespace;
    }

    public NbtFileCopier nbtFile(String nbtFile) {
        this.nbtFile = nbtFile;
        return this;
    }

    protected String getTypeInfix(int version) {
        return version < 45 ? "structures" : "structure";
    }

    protected File getFile(int version) {
        File dict;
        if (version == generator.minVersion())
            dict = new File(generator.resourceDict(), "data/" + namespace + "/" + getTypeInfix(version));
        else
            dict = new File(generator.resourceDict(), "overlay_" + version + "/data/" + namespace + "/" + getTypeInfix(version));
        return new File(dict, fileName + ".nbt");
    }

    protected void copy(int version) {
        if (version != 15 && version < 45)
            return;
        File original = new File(nbtFile);
        File file = getFile(version);

        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs())
            throw new RuntimeException("Failed to create dictionary");

        try (FileOutputStream os = new FileOutputStream(file)) {
            Files.copy(original.toPath(), os);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}