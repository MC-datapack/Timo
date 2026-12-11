package github.mcdatapack.minecraft.api;

import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FunctionGenerator extends Generator.TypedGenerator {
    private final List<Command> commands = new ArrayList<>();

    protected FunctionGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
        generator.registerOverlay(45);
    }

    public FunctionGenerator addCommand(Command command) {
        commands.add(command);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return version.getDataPackVersion() < 45 ? "functions" : "function";
    }

    @Override
    protected File getFile(OverlayAccess.Overlay version) {
        File dict = new File(generator.resourceDict(), version.getPrefix() + namespace + "/" + getTypeInfix(version));
        return new File(dict, fileName + ".mcfunction");
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        return null;
    }

    @Override
    protected String getFileContent(OverlayAccess.Overlay version) {
        StringBuilder content = new StringBuilder();
        for (Command command : commands) {
            content.append(command.getCommand(this, version)).append("\n");
        }
        return content.toString();
    }

    public interface Command {
        String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version);
    }

    public record TellrawCommand(String addressant, Text... texts) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            StringBuilder builder = new StringBuilder();
            builder.append("tellraw ").append(addressant).append(" ");
            if (texts.length == 1) {
                Text text = texts[0];
                builder.append("{");
                for (Map.Entry<String, String> property : text.properties.entrySet())
                    builder.append("\"").append(property.getKey()).append("\":\"").append(property.getValue()).append("\",");
                builder.deleteCharAt(builder.length() - 1);
                builder.append("}");
            } else {
                builder.append("[");
                for (Text text : texts) {
                    builder.append("{");
                    for (Map.Entry<String, String> property : text.properties.entrySet())
                        builder.append("\"").append(property.getKey()).append("\":\"").append(property.getValue()).append("\",");
                    builder.deleteCharAt(builder.length() - 1);
                    builder.append("}");
                }
                builder.deleteCharAt(builder.length() - 1);
                builder.append("]");
            }
            return builder.toString();
        }

        public static class Text {
            private final HashMap<String, String> properties = new HashMap<>();

            public Text text(String text) {
                properties.put("translate", text);
                return this;
            }

            public Text color(String color) {
                properties.put("color", color);
                return this;
            }

            public Text openModrinthUrl(String url) {
                properties.put("click_event", "{\"action\":\"open_url\",\"url\":\"" + url + "\"}");
                return this;
            }
        }
    }

    public record TagCommand(boolean add, String tag) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            StringBuilder builder = new StringBuilder();
            builder.append("tag @p ");
            if (add)
                builder.append("add");
            else
                builder.append("remove");
            builder.append(" ").append(tag);
            return builder.toString();
        }
    }

    public record TeleportCommand(String x, String y, String z) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "tp @p " + x + " " + y + " " + z;
        }
    }

    public record LootGiveCommand(Items.VersionId lootTable) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "loot give @p loot " + generator.identifier(lootTable, version);
        }
    }

    public record ExecuteIfPlayerCommand(Pair<String, String> condition, Command execute) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "execute if entity @p[" + condition.first() + "=" + condition.second() + "]" + " run " + execute.getCommand(generator, version);
        }
    }

    public record ExecuteInCommand(Items.VersionId dimension, Command execute) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "execute in " + generator.identifier(dimension, version) + " run " + execute.getCommand(generator, version);
        }
    }

    public record GiveCommand(Items.VersionId item, int count) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "give @p " + generator.identifier(item, version) + " " + count;
        }
    }

    public record AdvancementGrantCommand(Items.VersionId advancement) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "advancement grant @p only " + generator.identifier(advancement, version);
        }
    }

    public record ExperienceAddCommand(int levels) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            return "experience add @p " + levels + " levels";
        }
    }

    public record SetBlockCommand(String x, String y, String z, Items.VersionId block,
                                  Map<Items.VersionId, Items.VersionId> blockEntityProperties) implements Command {
        @Override
        public String getCommand(FunctionGenerator generator, OverlayAccess.Overlay version) {
            StringBuilder properties = new StringBuilder();
            for (Map.Entry<Items.VersionId, Items.VersionId> entry : blockEntityProperties.entrySet())
                properties.append(entry.getKey().id(version)).append(":").append(entry.getValue().id(version));
            return "setblock " + x + " " + y + " " + z + " " + generator.identifier(block, version) + "{" + properties + "}";
        }
    }
}