package github.mcdatapack.minecraft.api;

import java.io.File;
import java.util.Objects;

public interface OverlayAccess {
    void registerOverlay(Overlay version);
    default void registerOverlay(int dataPackVersion) {
        registerOverlay(Overlay.byIndex(dataPackVersion));
    }

    Overlay minVersion();
    Overlay maxVersion();
    File resourceDict();

    interface Overlay {
        String getPrefix(String namespace);
        int getDataPackVersion();
        int index();

        default Overlay add(int i) {
            return byIndex(index() + i);
        }

        default Overlay sub(int i) {
            return byIndex(index() - i);
        }

        static Overlay byIndex(int index) {
            if (index >= 15)
                return new DataPackVersionOverlay(index);
            return switch (index) {
                case 14 -> new MinecraftVersionOverlay("23w16a");
                case 13 -> new MinecraftVersionOverlay("23w12a");
                case 12 -> new MinecraftVersionOverlay("1.19.4");
                case 11 -> new MinecraftVersionOverlay("23w03a");
                case 10 -> new MinecraftVersionOverlay("1.19");
                case 9 -> new MinecraftVersionOverlay("1.18.2");
                case 8 -> new MinecraftVersionOverlay("1.18");
                case 7 -> new MinecraftVersionOverlay("1.17");
                case 6 -> new MinecraftVersionOverlay("1.16.2");
                case 5 -> new MinecraftVersionOverlay("1.16");
                case 4 -> new MinecraftVersionOverlay("1.15");
                case 3 -> new MinecraftVersionOverlay("1.14");
                case 2 -> new MinecraftVersionOverlay("1.13");
                default -> throw new IllegalArgumentException();
            };
        }
    }

    record DataPackVersionOverlay(int version) implements Overlay {
        public DataPackVersionOverlay {
            if (version < 15)
                throw new IllegalArgumentException();
        }

        @Override
        public String getPrefix(String namespace) {
            return (version == 15 ? "1.20/data/" : "1.20/overlay_" + version + "/data/") + namespace + "/";
        }

        @Override
        public int getDataPackVersion() {
            return version;
        }

        @Override
        public int index() {
            return version;
        }
    }

    record MinecraftVersionOverlay(String minecraftVersion) implements Overlay {
        @Override
        public String getPrefix(String namespace) {
            return minecraftVersion + "/data/" + namespace + "/";
        }

        @Override
        public int getDataPackVersion() {
            return switch (minecraftVersion) {
                case "23w16a" -> 14;
                case "23w12a" -> 13;
                case "1.19.4" -> 12;
                case "23w03a" -> 11;
                case "1.19" -> 10;
                case "1.18.2" -> 9;
                case "1.18" -> 8;
                case "1.17" -> 7;
                case "1.16.2" -> 6;
                case "1.16", "1.15" -> 5;
                case "1.14", "1.13" -> 4;
                default -> throw new IllegalStateException("Unexpected value: " + minecraftVersion);
            };
        }

        @Override
        public int index() {
            return switch (minecraftVersion) {
                case "23w16a" -> 14;
                case "23w12a" -> 13;
                case "1.19.4" -> 12;
                case "23w03a" -> 11;
                case "1.19" -> 10;
                case "1.18.2" -> 9;
                case "1.18" -> 8;
                case "1.17" -> 7;
                case "1.16.2" -> 6;
                case "1.16" -> 5;
                case "1.15" -> 4;
                case "1.14" -> 3;
                case "1.13" -> 2;
                default -> throw new IllegalStateException("Unexpected value: " + minecraftVersion);
            };
        }
    }
}