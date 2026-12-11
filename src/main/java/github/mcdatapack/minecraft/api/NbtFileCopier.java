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

    protected String getTypeInfix(Generator.Overlay overlay) {
        return overlay.getDataPackVersion() < 45 ? "structures" : "structure";
    }

    protected File getFile(Generator.Overlay overlay) {
        File dict = new File(generator.resourceDict(), overlay.getPrefix() + "data/" + namespace + "/" + getTypeInfix(overlay));
        return new File(dict, fileName + ".nbt");
    }

    protected void copy(Generator.Overlay overlay) {
        if (overlay.getDataPackVersion() != 15 && overlay.getDataPackVersion() < 45)
            return;
        File original = new File(nbtFile);
        File file = getFile(overlay);

        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs())
            throw new RuntimeException("Failed to create dictionary");

        try (FileOutputStream os = new FileOutputStream(file)) {
            Files.copy(original.toPath(), os);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}