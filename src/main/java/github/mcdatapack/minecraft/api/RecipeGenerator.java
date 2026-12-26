package github.mcdatapack.minecraft.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import github.mcdatapack.minecraft.Items;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public abstract class RecipeGenerator<T extends RecipeGenerator<T>> extends Generator.TypedGenerator {
    protected final Generator.Range range;
    protected final AdvancementGenerator advancement;
    protected boolean addedAdvancementGenerator = false;
    protected boolean manualCriterions = false;

    protected RecipeGenerator(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
        super(generator, fileName, namespace);
        this.range = range;
        this.advancement = new AdvancementGenerator(generator, "recipes/" + fileName, namespace);
        generator.registerOverlay(45);
    }

    //must be before ingredients
    public T manualCriterions() {
        manualCriterions = true;
        return (T) this;
    }

    public T unlockedBy(Items.VersionId... items) {
        return unlockedBy("has_" + Arrays.stream(items[0].id(15).split(":")).toList().getLast(),
                new AdvancementGenerator.InventoryChanged(Optional.of(Arrays.stream(items)
                        .map(id -> new ItemPredicate()
                                .item(id))
                        .toList()), Optional.empty()));
    }

    public T unlockedBy(String name, AdvancementGenerator.Criterion trigger) {
        advancement.parent(_ -> "recipes/root");
        advancement.criterion(name, trigger);
        advancement.rewardRecipe(_ -> namespace + ":" + fileName);
        if (!addedAdvancementGenerator) {
            ((Generator) generator).generators.add(Pair.of(range, advancement));
            addedAdvancementGenerator = true;
        }
        return (T) this;
    }

    @Override
    protected JsonObject createJson(OverlayAccess.Overlay version) {
        if (!addedAdvancementGenerator)
            throw new RuntimeException("Unlocked by is missing for: " + namespace + ":" + fileName);
        return null;
    }

    @Override
    protected String getTypeInfix(OverlayAccess.Overlay version) {
        if (version.getDataPackVersion() < 45)
            return "recipes";
        else
            return "recipe";
    }

    public enum IngredientType {
        ITEM,
        TAG,
        LIST;
    }

    public static class Shapeless extends RecipeGenerator<Shapeless> {
        private final List<Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>>> ingredients = new ArrayList<>();
        private Items.VersionId result;
        private int count = 1;

        protected Shapeless(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            generator.registerOverlay(34);
            generator.registerOverlay(49);
        }

        public Shapeless ingredient(IngredientType type, Items.VersionId ingredient) {
            ingredients.add(Pair.of(type, Either.left(ingredient)));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return this;
        }

        public Shapeless ingredient(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.ingredients.add(Pair.of(IngredientType.LIST, Either.right(list)));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return this;
        }

        public Shapeless ingredient(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return ingredient(IngredientType.ITEM, ingredients[0]);
            return ingredient(list -> list.addAll(List.of(ingredients)));
        }

        public Shapeless result(Items.VersionId result) {
            this.result = result;
            return this;
        }

        public Shapeless result(Items.VersionId result, int count) {
            this.result = result;
            this.count = count;
            return this;
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            super.createJson(version);
            JsonObject recipe = new JsonObject();
            if (version.getDataPackVersion() <= 33) {
                recipe.addProperty("type", identifier("crafting_shapeless", version));
                JsonArray ingredients = new JsonArray();
                for (Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.ingredients) {
                    JsonElement ingredient = null;
                    switch (entry.first()) {
                        case ITEM -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("item", identifier(entry.second().a().orElseThrow(), version));
                        }
                        case TAG -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("tag", identifier(entry.second().a().orElseThrow(), version));
                        }
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.second().b().orElseThrow()) {
                                JsonObject listIngredient = new JsonObject();
                                listIngredient.addProperty("item", identifier(listEntry, version));
                                ((JsonArray) ingredient).add(listIngredient);
                            }
                        }
                    }
                    ingredients.add(ingredient);
                }
                recipe.add("ingredients", ingredients);
                JsonObject result = new JsonObject();
                result.addProperty("item", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            } else if (version.getDataPackVersion() <= 48) {
                recipe.addProperty("type", identifier("crafting_shapeless", version));
                JsonArray ingredients = new JsonArray();
                for (Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.ingredients) {
                    JsonElement ingredient = null;
                    switch (entry.first()) {
                        case ITEM -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("item", identifier(entry.second().a().orElseThrow(), version));
                        }
                        case TAG -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("tag", identifier(entry.second().a().orElseThrow(), version));
                        }
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.second().b().orElseThrow()) {
                                JsonObject listIngredient = new JsonObject();
                                listIngredient.addProperty("item", identifier(listEntry, version));
                                ((JsonArray) ingredient).add(listIngredient);
                            }
                        }
                    }
                    ingredients.add(ingredient);
                }
                recipe.add("ingredients", ingredients);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            } else {
                recipe.addProperty("type", identifier("crafting_shapeless", version));
                JsonArray ingredients = new JsonArray();
                for (Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.ingredients) {
                    JsonElement ingredient = null;
                    switch (entry.first()) {
                        case ITEM ->
                                ingredient = new JsonPrimitive(identifier(entry.second().a().orElseThrow(), version));
                        case TAG ->
                                ingredient = new JsonPrimitive("#" + identifier(entry.second().a().orElseThrow(), version));
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.second().b().orElseThrow()) {
                                ((JsonArray) ingredient).add(identifier(listEntry, version));
                            }
                        }
                    }
                    ingredients.add(ingredient);
                }
                recipe.add("ingredients", ingredients);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            }
            return recipe;
        }
    }

    public static class Shaped extends RecipeGenerator<Shaped> {
        private final List<Pair.BiPair<Character, IngredientType, Either<Items.VersionId, List<Items.VersionId>>>> keys = new ArrayList<>();
        private final List<String> pattern = new ArrayList<>();
        private Items.VersionId result;
        private int count = 1;

        protected Shaped(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            generator.registerOverlay(34);
            generator.registerOverlay(49);
        }

        public Shaped key(char c, IngredientType type, Items.VersionId ingredient) {
            keys.add(Pair.BiPair.of(c, type, Either.left(ingredient)));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return this;
        }

        public Shaped key(char c, Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.keys.add(Pair.BiPair.of(c, IngredientType.LIST, Either.right(list)));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return this;
        }

        public Shaped key(char c, Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return key(c, IngredientType.ITEM, ingredients[0]);
            return key(c, list -> list.addAll(List.of(ingredients)));
        }

        public Shaped pattern(String s) {
            pattern.add(s);
            return this;
        }

        public Shaped result(Items.VersionId result) {
            this.result = result;
            return this;
        }

        public Shaped result(Items.VersionId result, int count) {
            this.result = result;
            this.count = count;
            return this;
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            super.createJson(version);
            JsonObject recipe = new JsonObject();
            if (version.getDataPackVersion() <= 33) {
                recipe.addProperty("type", identifier("crafting_shaped", version));
                JsonObject keys = new JsonObject();
                for (Pair.BiPair<Character, IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.keys) {
                    JsonElement ingredient = null;
                    switch (entry.second()) {
                        case ITEM -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("item", identifier(entry.third().a().orElseThrow(), version));
                        }
                        case TAG -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("tag", identifier(entry.third().a().orElseThrow(), version));
                        }
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.third().b().orElseThrow()) {
                                JsonObject listIngredient = new JsonObject();
                                listIngredient.addProperty("item", identifier(listEntry, version));
                                ((JsonArray) ingredient).add(listIngredient);
                            }
                        }
                    }
                    keys.add(String.valueOf(entry.first()), ingredient);
                }
                recipe.add("key", keys);
                JsonArray pattern = new JsonArray();
                for (String s : this.pattern)
                    pattern.add(s);
                recipe.add("pattern", pattern);
                JsonObject result = new JsonObject();
                result.addProperty("item", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            } else if (version.getDataPackVersion() <= 48) {
                recipe.addProperty("type", identifier("crafting_shaped", version));
                JsonObject keys = new JsonObject();
                for (Pair.BiPair<Character, IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.keys) {
                    JsonElement ingredient = null;
                    switch (entry.second()) {
                        case ITEM -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("item", identifier(entry.third().a().orElseThrow(), version));
                        }
                        case TAG -> {
                            ingredient = new JsonObject();
                            ((JsonObject) ingredient).addProperty("tag", identifier(entry.third().a().orElseThrow(), version));
                        }
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.third().b().orElseThrow()) {
                                JsonObject listIngredient = new JsonObject();
                                listIngredient.addProperty("item", identifier(listEntry, version));
                                ((JsonArray) ingredient).add(listIngredient);
                            }
                        }
                    }
                    keys.add(String.valueOf(entry.first()), ingredient);
                }
                recipe.add("key", keys);
                JsonArray pattern = new JsonArray();
                for (String s : this.pattern)
                    pattern.add(s);
                recipe.add("pattern", pattern);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            } else {
                recipe.addProperty("type", identifier("crafting_shaped", version));
                JsonObject keys = new JsonObject();
                for (Pair.BiPair<Character, IngredientType, Either<Items.VersionId, List<Items.VersionId>>> entry : this.keys) {
                    JsonElement ingredient = null;
                    switch (entry.second()) {
                        case ITEM ->
                                ingredient = new JsonPrimitive(identifier(entry.third().a().orElseThrow(), version));
                        case TAG ->
                                ingredient = new JsonPrimitive("#" + identifier(entry.third().a().orElseThrow(), version));
                        case LIST -> {
                            ingredient = new JsonArray();
                            for (Items.VersionId listEntry : entry.third().b().orElseThrow()) {
                                ((JsonArray) ingredient).add(identifier(listEntry, version));
                            }
                        }
                    }
                    keys.add(String.valueOf(entry.first()), ingredient);
                }
                recipe.add("key", keys);
                JsonArray pattern = new JsonArray();
                for (String s : this.pattern)
                    pattern.add(s);
                recipe.add("pattern", pattern);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            }
            return recipe;
        }
    }

    public static class Stonecutting extends RecipeGenerator<Stonecutting> {
        private Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> ingredient;
        private Items.VersionId result;
        private int count = 1;

        protected Stonecutting(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            generator.registerOverlay(34);
            generator.registerOverlay(49);
        }

        public Stonecutting ingredient(IngredientType type, Items.VersionId ingredient) {
            this.ingredient = Pair.of(type, Either.left(ingredient));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return this;
        }

        public Stonecutting ingredient(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.ingredient = new Pair<>(IngredientType.LIST, Either.right(list));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return this;
        }

        public Stonecutting ingredient(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return ingredient(IngredientType.ITEM, ingredients[0]);
            return ingredient(list -> list.addAll(List.of(ingredients)));
        }

        public Stonecutting result(Items.VersionId result) {
            this.result = result;
            return this;
        }

        public Stonecutting result(Items.VersionId result, int count) {
            this.result = result;
            this.count = count;
            return this;
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            if (version.index() < 3)
                throw new IllegalArgumentException("Stonecutting requires 1.14");
            super.createJson(version);
            JsonObject recipe = new JsonObject();
            if (version.getDataPackVersion() <= 33) {
                recipe.addProperty("type", identifier("stonecutting", version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("item", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("tag", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) ingredient).add(listIngredient);
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                recipe.addProperty("result", identifier(this.result, version));
                recipe.addProperty("count", count);
            } else if (version.getDataPackVersion() <= 48) {
                recipe.addProperty("type", identifier("stonecutting", version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("item", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("tag", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) ingredient).add(listIngredient);
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            } else {
                recipe.addProperty("type", identifier("stonecutting", version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM ->
                            ingredient = new JsonPrimitive(identifier(this.ingredient.second().a().orElseThrow(), version));
                    case TAG ->
                            ingredient = new JsonPrimitive("#" + identifier(this.ingredient.second().a().orElseThrow(), version));
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            ((JsonArray) ingredient).add(identifier(listEntry, version));
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                if (count > 1)
                    result.addProperty("count", count);
                recipe.add("result", result);
            }
            return recipe;
        }
    }

    public abstract static class AbstractFurnace<T extends AbstractFurnace<T>> extends RecipeGenerator<T> {
        private Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> ingredient;
        private Items.VersionId result;
        protected int cookingTime;
        private float experience;

        protected AbstractFurnace(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            generator.registerOverlay(34);
            generator.registerOverlay(49);
        }

        public T ingredient(IngredientType type, Items.VersionId ingredient) {
            this.ingredient = Pair.of(type, Either.left(ingredient));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return (T) this;
        }

        public T ingredient(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.ingredient = new Pair<>(IngredientType.LIST, Either.right(list));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return (T) this;
        }

        public T ingredient(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return ingredient(IngredientType.ITEM, ingredients[0]);
            return ingredient(list -> list.addAll(List.of(ingredients)));
        }

        public T expereience(float xp) {
            experience = xp;
            return (T) this;
        }

        public T cookingTime(int cookingTime) {
            this.cookingTime = cookingTime;
            return (T) this;
        }

        public T result(Items.VersionId result) {
            this.result = result;
            return (T) this;
        }

        protected abstract String getId();

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            super.createJson(version);
            JsonObject recipe = new JsonObject();
            if (version.getDataPackVersion() <= 33) {
                recipe.addProperty("type", identifier(getId(), version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("item", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("tag", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) ingredient).add(listIngredient);
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                recipe.addProperty("result", identifier(this.result, version));
                recipe.addProperty("experience", experience);
                recipe.addProperty("cookingtime", cookingTime);
            } else if (version.getDataPackVersion() <= 48) {
                recipe.addProperty("type", identifier(getId(), version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("item", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        ingredient = new JsonObject();
                        ((JsonObject) ingredient).addProperty("tag", identifier(this.ingredient.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) ingredient).add(listIngredient);
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                recipe.add("result", result);
                recipe.addProperty("experience", experience);
                recipe.addProperty("cookingtime", cookingTime);
            } else {
                recipe.addProperty("type", identifier(getId(), version));
                JsonElement ingredient = null;
                switch (this.ingredient.first()) {
                    case ITEM ->
                            ingredient = new JsonPrimitive(identifier(this.ingredient.second().a().orElseThrow(), version));
                    case TAG ->
                            ingredient = new JsonPrimitive("#" + identifier(this.ingredient.second().a().orElseThrow(), version));
                    case LIST -> {
                        ingredient = new JsonArray();
                        for (Items.VersionId listEntry : this.ingredient.second().b().orElseThrow()) {
                            ((JsonArray) ingredient).add(identifier(listEntry, version));
                        }
                    }
                }
                recipe.add("ingredient", ingredient);
                JsonObject result = new JsonObject();
                result.addProperty("id", identifier(this.result, version));
                recipe.add("result", result);
                recipe.addProperty("experience", experience);
                recipe.addProperty("cookingtime", cookingTime);
            }
            return recipe;
        }
    }

    public static class Smelting extends AbstractFurnace<Smelting> {
        protected Smelting(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            cookingTime = 200;
        }

        @Override
        protected String getId() {
            return "smelting";
        }
    }

    public static class Blasting extends AbstractFurnace<Blasting> {
        protected Blasting(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            cookingTime = 100;
        }

        @Override
        protected String getId() {
            return "blasting";
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            if (version.index() < 3)
                throw new IllegalArgumentException("Blasting recipes require 1.14");
            return super.createJson(version);
        }
    }

    public static class Smoking extends AbstractFurnace<Smoking> {
        protected Smoking(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            cookingTime = 100;
        }

        @Override
        protected String getId() {
            return "smoking";
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            if (version.index() < 3)
                throw new IllegalArgumentException("Smoking recipes require 1.14");
            return super.createJson(version);
        }
    }

    public static class CampfireCooking extends AbstractFurnace<CampfireCooking> {
        protected CampfireCooking(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            cookingTime = 600;
        }

        @Override
        protected String getId() {
            return "campfire_cooking";
        }

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            if (version.index() < 3)
                throw new IllegalArgumentException("Campfire recipes require 1.14");
            return super.createJson(version);
        }
    }

    public abstract static class AbstractSmithing<T extends AbstractSmithing<T>> extends RecipeGenerator<T> {
        private Pair<IngredientType, Either<Items.VersionId, List<Items.VersionId>>> base, addition, template;
        private Items.VersionId result;

        protected AbstractSmithing(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
            generator.registerOverlay(34);
            generator.registerOverlay(49);
        }

        public T base(IngredientType type, Items.VersionId ingredient) {
            this.base = Pair.of(type, Either.left(ingredient));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return (T) this;
        }

        public T base(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.base = new Pair<>(IngredientType.LIST, Either.right(list));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return (T) this;
        }

        public T base(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return base(IngredientType.ITEM, ingredients[0]);
            return base(list -> list.addAll(List.of(ingredients)));
        }

        public T addition(IngredientType type, Items.VersionId ingredient) {
            this.addition = Pair.of(type, Either.left(ingredient));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return (T) this;
        }

        public T addition(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.addition = new Pair<>(IngredientType.LIST, Either.right(list));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return (T) this;
        }

        public T addition(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return addition(IngredientType.ITEM, ingredients[0]);
            return addition(list -> list.addAll(List.of(ingredients)));
        }

        public T template(IngredientType type, Items.VersionId ingredient) {
            this.template = Pair.of(type, Either.left(ingredient));
            switch (type) {
                case ITEM -> {
                    if (!manualCriterions)
                        unlockedBy(ingredient);
                }
                case TAG -> {
                    if (!manualCriterions)
                        unlockedBy("has" + Arrays.stream(ingredient.id(15).split(":")).toList().getLast(),
                                new AdvancementGenerator.InventoryChanged(
                                        Optional.of(List.of(
                                                new ItemPredicate()
                                                        .tag(ingredient)
                                        )),
                                        Optional.empty()
                                ));
                }
            }
            return (T) this;
        }

        public T template(Consumer<List<Items.VersionId>> ingredients) {
            List<Items.VersionId> list = new ArrayList<>();
            ingredients.accept(list);
            this.template = new Pair<>(IngredientType.LIST, Either.right(list));
            if (!manualCriterions)
                unlockedBy(list.toArray(Items.VersionId[]::new));
            return (T) this;
        }

        public T template(Items.VersionId... ingredients) {
            if (ingredients.length == 1)
                return template(IngredientType.ITEM, ingredients[0]);
            return template(list -> list.addAll(List.of(ingredients)));
        }

        public T result(Items.VersionId result) {
            this.result = result;
            return (T) this;
        }

        protected abstract String getId(OverlayAccess.Overlay overlay);

        protected abstract boolean hasResult();

        @Override
        protected JsonObject createJson(OverlayAccess.Overlay version) {
            super.createJson(version);
            JsonObject recipe = new JsonObject();
            if (version.getDataPackVersion() <= 33) {
                recipe.addProperty("type", identifier(getId(version), version));
                JsonElement base = null;
                switch (this.base.first()) {
                    case ITEM -> {
                        base = new JsonObject();
                        ((JsonObject) base).addProperty("item", identifier(this.base.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        base = new JsonObject();
                        ((JsonObject) base).addProperty("tag", identifier(this.base.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        base = new JsonArray();
                        for (Items.VersionId listEntry : this.base.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) base).add(listIngredient);
                        }
                    }
                }
                recipe.add("base", base);
                JsonElement addition = null;
                switch (this.addition.first()) {
                    case ITEM -> {
                        addition = new JsonObject();
                        ((JsonObject) addition).addProperty("item", identifier(this.addition.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        addition = new JsonObject();
                        ((JsonObject) addition).addProperty("tag", identifier(this.addition.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        addition = new JsonArray();
                        for (Items.VersionId listEntry : this.addition.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) addition).add(listIngredient);
                        }
                    }
                }
                recipe.add("addition", addition);
                JsonElement template = null;
                switch (this.template.first()) {
                    case ITEM -> {
                        template = new JsonObject();
                        ((JsonObject) template).addProperty("item", identifier(this.template.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        template = new JsonObject();
                        ((JsonObject) template).addProperty("tag", identifier(this.template.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        template = new JsonArray();
                        for (Items.VersionId listEntry : this.template.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) template).add(listIngredient);
                        }
                    }
                }
                recipe.add("template", template);
                if (hasResult()) {
                    JsonObject result = new JsonObject();
                    result.addProperty("item", identifier(this.result, version));
                    recipe.add("result", result);
                }
            } else if (version.getDataPackVersion() <= 48) {
                recipe.addProperty("type", identifier(getId(version), version));
                JsonElement base = null;
                switch (this.base.first()) {
                    case ITEM -> {
                        base = new JsonObject();
                        ((JsonObject) base).addProperty("item", identifier(this.base.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        base = new JsonObject();
                        ((JsonObject) base).addProperty("tag", identifier(this.base.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        base = new JsonArray();
                        for (Items.VersionId listEntry : this.base.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) base).add(listIngredient);
                        }
                    }
                }
                recipe.add("base", base);
                JsonElement addition = null;
                switch (this.addition.first()) {
                    case ITEM -> {
                        addition = new JsonObject();
                        ((JsonObject) addition).addProperty("item", identifier(this.addition.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        addition = new JsonObject();
                        ((JsonObject) addition).addProperty("tag", identifier(this.addition.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        addition = new JsonArray();
                        for (Items.VersionId listEntry : this.addition.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) addition).add(listIngredient);
                        }
                    }
                }
                recipe.add("addition", addition);
                JsonElement template = null;
                switch (this.template.first()) {
                    case ITEM -> {
                        template = new JsonObject();
                        ((JsonObject) template).addProperty("item", identifier(this.template.second().a().orElseThrow(), version));
                    }
                    case TAG -> {
                        template = new JsonObject();
                        ((JsonObject) template).addProperty("tag", identifier(this.template.second().a().orElseThrow(), version));
                    }
                    case LIST -> {
                        template = new JsonArray();
                        for (Items.VersionId listEntry : this.template.second().b().orElseThrow()) {
                            JsonObject listIngredient = new JsonObject();
                            listIngredient.addProperty("item", identifier(listEntry, version));
                            ((JsonArray) template).add(listIngredient);
                        }
                    }
                }
                recipe.add("template", template);
                if (hasResult()) {
                    JsonObject result = new JsonObject();
                    result.addProperty("id", identifier(this.result, version));
                    recipe.add("result", result);
                }
            } else  {
                recipe.addProperty("type", identifier(getId(version), version));
                JsonElement base = null;
                switch (this.base.first()) {
                    case ITEM ->
                            base = new JsonPrimitive(identifier(this.base.second().a().orElseThrow(), version));
                    case TAG ->
                            base = new JsonPrimitive("#" + identifier(this.base.second().a().orElseThrow(), version));
                    case LIST -> {
                        base = new JsonArray();
                        for (Items.VersionId listEntry : this.base.second().b().orElseThrow()) {
                            ((JsonArray) base).add(identifier(listEntry, version));
                        }
                    }
                }
                recipe.add("base", base);
                JsonElement addition = null;
                switch (this.addition.first()) {
                    case ITEM ->
                            addition = new JsonPrimitive(identifier(this.addition.second().a().orElseThrow(), version));
                    case TAG ->
                            addition = new JsonPrimitive("#" + identifier(this.addition.second().a().orElseThrow(), version));
                    case LIST -> {
                        addition = new JsonArray();
                        for (Items.VersionId listEntry : this.addition.second().b().orElseThrow()) {
                            ((JsonArray) addition).add(identifier(listEntry, version));
                        }
                    }
                }
                recipe.add("addition", addition);
                JsonElement template = null;
                switch (this.template.first()) {
                    case ITEM ->
                            template = new JsonPrimitive(identifier(this.template.second().a().orElseThrow(), version));
                    case TAG ->
                            template = new JsonPrimitive("#" + identifier(this.template.second().a().orElseThrow(), version));
                    case LIST -> {
                        template = new JsonArray();
                        for (Items.VersionId listEntry : this.template.second().b().orElseThrow()) {
                            ((JsonArray) template).add(identifier(listEntry, version));
                        }
                    }
                }
                recipe.add("template", template);
                if (hasResult()) {
                    JsonObject result = new JsonObject();
                    result.addProperty("id", identifier(this.result, version));
                    recipe.add("result", result);
                }
            }
            return recipe;
        }
    }

    public static class SmithingTransform extends AbstractSmithing<SmithingTransform> {
        protected SmithingTransform(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
        }

        @Override
        protected String getId(OverlayAccess.Overlay overlay) {
            return overlay.getDataPackVersion() < 12 ? "smithing" : "smithing_transform";
        }

        @Override
        protected boolean hasResult() {
            return true;
        }
    }

    public static class SmithingTrim extends AbstractSmithing<SmithingTransform> {
        protected SmithingTrim(OverlayAccess generator, String fileName, String namespace, Generator.Range range) {
            super(generator, fileName, namespace, range);
        }

        @Override
        protected String getId(OverlayAccess.Overlay overlay) {
            return overlay.getDataPackVersion() < 12 ? "smithing" : "smithing_trim";
        }

        @Override
        protected boolean hasResult() {
            return false;
        }
    }
}
