package github.mcdatapack.minecraft;

import github.mcdatapack.minecraft.api.Generator;
import github.mcdatapack.minecraft.api.ProcessorListGenerator;

import java.util.Map;

import static github.mcdatapack.minecraft.Items.*;
import static github.mcdatapack.minecraft.Main.*;

public class ProcessorLists {
    public static void generateProcessorLists(Generator generator) {
        generator.processorList("patrick", "shulker/white", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.white())
                ));
        generator.processorList("patrick", "shulker/orange", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.orange())
                ));
        generator.processorList("patrick", "shulker/magenta", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.magenta())
                ));
        generator.processorList("patrick", "shulker/light_blue", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.lightBlue())
                ));
        generator.processorList("patrick", "shulker/yellow", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.yellow())
                ));
        generator.processorList("patrick", "shulker/lime", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.lime())
                ));
        generator.processorList("patrick", "shulker/pink", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.pink())
                ));
        generator.processorList("patrick", "shulker/gray", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.gray())
                ));
        generator.processorList("patrick", "shulker/light_gray", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.lightGray())
                ));
        generator.processorList("patrick", "shulker/cyan", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.cyan())
                ));
        generator.processorList("patrick", "shulker/purple", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.purple())
                ));
        generator.processorList("patrick", "shulker/blue", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.blue())
                ));
        generator.processorList("patrick", "shulker/brown", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.brown())
                ));
        generator.processorList("patrick", "shulker/green", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.green())
                ));
        generator.processorList("patrick", "shulker/red", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.red())
                ));
        generator.processorList("patrick", "shulker/black", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(SHULKER_BOX))
                                .block(DYED_SHULKER_BOX.black())
                ));
        generator.processorList("patrick", "airplane", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "north"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "north"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "east"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "east"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "south"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "south"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "west"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "west"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "up"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "up"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "down"), 0.2f
                                ))
                                .block(DYED_SHULKER_BOX.white())
                                .addBlockProperty(_ -> "facing", _ -> "down")
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "north"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "north"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "east"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "east"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "south"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "south"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "west"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "west"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "up"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "up"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "down"), 0.25f
                                ))
                                .block(DYED_SHULKER_BOX.lightGray())
                                .addBlockProperty(_ -> "facing", _ -> "down")
                )).addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "north"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "north"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "east"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "east"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "south"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "south"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "west"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "west"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "up"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "up"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "down"), 0.3333f
                                ))
                                .block(DYED_SHULKER_BOX.gray())
                                .addBlockProperty(_ -> "facing", _ -> "down")
                )).addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "north"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "north"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "east"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "east"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "south"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "south"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "west"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "west"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "up"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "up"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "down"), 0.5f
                                ))
                                .block(DYED_SHULKER_BOX.brown())
                                .addBlockProperty(_ -> "facing", _ -> "down")
                )).addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "north")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "north"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "east")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "east"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "south")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "south"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "west")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "west"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "up")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "up"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.BlockStateMatch(
                                        SHULKER_BOX, Map.of(_ -> "facing", _ -> "down")
                                ))
                                .block(DYED_SHULKER_BOX.black())
                                .addBlockProperty(_ -> "facing", _ -> "down")
                ));
        generator.processorList("patrick", "swamp/houses", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockMatch(
                                        COBBLESTONE, 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE)
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_SLAB, Map.of(_ -> "type", _ -> "top"), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_SLAB)
                                .addBlockProperty(_ -> "type", _ -> "top"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_SLAB, Map.of(_ -> "type", _ -> "bottom"), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_SLAB)
                                .addBlockProperty(_ -> "type", _ -> "bottom"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_SLAB, Map.of(_ -> "type", _ -> "double"), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_SLAB)
                                .addBlockProperty(_ -> "type", _ -> "double")
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                        COBBLESTONE_STAIRS, Map.of(
                        _ -> "facing", _ -> "north",
                        _ -> "half", _ -> "top",
                        _ -> "shape", _ -> "straight"
                ), 0.75f
                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "north",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "north")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "east",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "east")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "south",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "south")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "top",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "top")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "straight"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "straight"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "inner_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "inner_right"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_left"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_left"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_STAIRS, Map.of(
                                        _ -> "facing", _ -> "west",
                                        _ -> "half", _ -> "bottom",
                                        _ -> "shape", _ -> "outer_right"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_STAIRS)
                                .addBlockProperty(_ -> "facing", _ -> "west")
                                .addBlockProperty(_ -> "half", _ -> "bottom")
                                .addBlockProperty(_ -> "shape", _ -> "outer_right")
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                                _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "none",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "none")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "low",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "low")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "none",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "none")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "low",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "low")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "none",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "none")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "low",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "low")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "none",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "none")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "low",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "low")
                                .addBlockProperty(_ -> "up", _ -> "tall"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "none"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "none"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "low"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "low"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        COBBLESTONE_WALL, Map.of(
                                        _ -> "east", _ -> "tall",
                                        _ -> "south", _ -> "tall",
                                        _ -> "north", _ -> "tall",
                                        _ -> "west", _ -> "tall",
                                        _ -> "up", _ -> "tall"
                                ), 0.75f
                                ))
                                .block(MOSSY_COBBLESTONE_WALL)
                                .addBlockProperty(_ -> "east", _ -> "tall")
                                .addBlockProperty(_ -> "south", _ -> "tall")
                                .addBlockProperty(_ -> "north", _ -> "tall")
                                .addBlockProperty(_ -> "west", _ -> "tall")
                                .addBlockProperty(_ -> "up", _ -> "tall")
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockMatch(STAINED_GLASS.green(), 0.35f))
                                .block(STAINED_GLASS.brown())
                ))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                                _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "false",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "false")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "false",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "false")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "false",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "false")
                                .addBlockProperty(_ -> "south", _ -> "true"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "false"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "false"),
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .inputPredicate(new ProcessorListGenerator.RandomBlockStateMatch(
                                        STAINED_GLASS_PANE.green(), Map.of(
                                        _ -> "east", _ -> "true",
                                        _ -> "west", _ -> "true",
                                        _ -> "north", _ -> "true",
                                        _ -> "south", _ -> "true"
                                ), 0.35f
                                ))
                                .block(STAINED_GLASS_PANE.brown())
                                .addBlockProperty(_ -> "east", _ -> "true")
                                .addBlockProperty(_ -> "west", _ -> "true")
                                .addBlockProperty(_ -> "north", _ -> "true")
                                .addBlockProperty(_ -> "south", _ -> "true")
                ));
        generator.processorList("patrick", "cherry/streets", Generator.Range.from(CHERRY))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .locationPredicate(new ProcessorListGenerator.BlockMatch(WATER))
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(DIRT_PATH))
                                .block(CHERRY_PLANKS)
                ));
        generator.processorList("patrick", "swamp/streets", Generator.Range.from(STRUCTURE))
                .addProcessor(new ProcessorListGenerator.RuleProcessor(
                        new ProcessorListGenerator.RuleProcessor.Rule()
                                .locationPredicate(new ProcessorListGenerator.BlockMatch(WATER))
                                .inputPredicate(new ProcessorListGenerator.BlockMatch(DIRT_PATH))
                                .block(OAK_PLANKS)
                ));
    }
}
