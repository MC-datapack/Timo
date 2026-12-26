package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import github.mcdatapack.minecraft.Items;

import java.util.*;

public class ProcessorListGenerator extends Generator.TypedGenerator {
    private final List<Processor> processors = new ArrayList<>();

    protected ProcessorListGenerator(OverlayAccess generator, String fileName, String namespace) {
        super(generator, fileName, namespace);
    }

    public ProcessorListGenerator addProcessor(Processor processor) {
        processors.add(processor);
        return this;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        return "worldgen/processor_list";
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        JsonObject object = new JsonObject();
        JsonArray processors = new JsonArray();
        for (Processor processor : this.processors)
            processors.add(processor.createJson(version, this));
        object.add("processors", processors);
        return object;
    }

    public interface Processor {
        JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator);
    }

    public record RuleProcessor(Rule... rules) implements Processor {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("processor_type", generator.identifier("rule", overlay));
            JsonArray rules = new JsonArray();
            for (Rule rule : this.rules) {
                JsonObject oRule = new JsonObject();
                if (rule.positionPredicate.isPresent())
                    oRule.add("position_predicate", rule.positionPredicate.get().createJson(overlay, generator));
                oRule.add("input_predicate", rule.inputPredicate.createJson(overlay, generator));
                oRule.add("location_predicate", rule.locationPredicate.createJson(overlay, generator));
                JsonObject output = new JsonObject();
                output.addProperty(overlay.index() < 115 ? "Name" : "id", generator.identifier(rule.block, overlay));
                JsonObject properties = new JsonObject();
                rule.blockProperties.forEach((key, value) ->
                        properties.addProperty(key.id(overlay), value.id(overlay)));
                output.add(overlay.index() < 115 ? "Properties" : "properties", properties);
                oRule.add("output_state", output);
                rules.add(oRule);
            }
            object.add("rules", rules);
            return object;
        }

        public static class Rule {
            private Optional<PositionRuleTest> positionPredicate = Optional.empty();
            private RuleTest inputPredicate;
            private RuleTest locationPredicate = new AlwaysTrue();
            private Items.VersionId block;
            private final Map<Items.VersionId, Items.VersionId> blockProperties = new HashMap<>();

            public Rule positionPredicate(PositionRuleTest positionRuleTest) {
                positionPredicate = Optional.of(positionRuleTest);
                return this;
            }

            public Rule inputPredicate(RuleTest inputPredicate) {
                this.inputPredicate = inputPredicate;
                return this;
            }

            public Rule locationPredicate(RuleTest locationPredicate) {
                this.locationPredicate = locationPredicate;
                return this;
            }

            public Rule block(Items.VersionId block) {
                this.block = block;
                return this;
            }

            public Rule addBlockProperty(Items.VersionId key, Items.VersionId value) {
                blockProperties.put(key, value);
                return this;
            }
        }
    }

    public interface RuleTest {
        JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator);
    }

    public record AlwaysTrue() implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("always_true", overlay));
            return object;
        }
    }

    public record BlockMatch(Items.VersionId block) implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("block_match", overlay));
            object.addProperty("block", generator.identifier(block, overlay));
            return object;
        }
    }

    public record BlockStateMatch(Items.VersionId block, Map<Items.VersionId, Items.VersionId> properties) implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("blockstate_match", overlay));
            JsonObject state = new JsonObject();
            state.addProperty(overlay.index() < 115 ? "Name" : "id", generator.identifier(block, overlay));
            JsonObject properties = new JsonObject();
            this.properties.forEach((key, value) ->
                    properties.addProperty(key.id(overlay), value.id(overlay)));
            state.add(overlay.index() < 115 ? "Properties" : "properties", properties);
            object.add("block_state", state);
            return object;
        }
    }

    public record RandomBlockMatch(Items.VersionId block, float chance) implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("random_block_match", overlay));
            object.addProperty("block", generator.identifier(block, overlay));
            object.addProperty("probability", chance);
            return object;
        }
    }

    public record RandomBlockStateMatch(Items.VersionId block, Map<Items.VersionId, Items.VersionId> properties, float chance) implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("random_blockstate_match", overlay));
            JsonObject state = new JsonObject();
            state.addProperty(overlay.index() < 115 ? "Name" : "id", generator.identifier(block, overlay));
            JsonObject properties = new JsonObject();
            this.properties.forEach((key, value) ->
                    properties.addProperty(key.id(overlay), value.id(overlay)));
            state.add(overlay.index() < 115 ? "Properties" : "properties", properties);
            object.add("block_state", state);
            object.addProperty("probability", chance);
            return object;
        }
    }

    public record TagMatch(Items.VersionId tag) implements RuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", generator.identifier("tag_match", overlay));
            object.addProperty("tag", generator.identifier(tag, overlay));
            return object;
        }
    }

    public interface PositionRuleTest {
        JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator);
    }

    public record AlwaysTruePosition() implements PositionRuleTest {
        @Override
        public JsonObject createJson(OverlayAccess.Overlay overlay, ProcessorListGenerator generator) {
            JsonObject object = new JsonObject();
            object.addProperty("predicate_type", "always_true");
            return object;
        }
    }
}
