package me.erano.com.builder.step.sponge.shapedcrafting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

// ConcreteBuilder -> org.spongepowered.common.item.recipe.crafting.shaped.SpongeShapedCraftingRecipeBuilder
// Bütün adımları tek sınıf uygular ve her metot this döner. Adımlar ayrı nesneler değil,
// aynı nesneye farklı arayüzlerden bakmaktır. Client bu sınıfı değil sadece arayüzleri görür.
public final class SpongeShapedCraftingRecipeBuilder implements
        ShapedCraftingRecipe.Builder,
        ShapedCraftingRecipe.Builder.AisleStep.ResultStep,
        ShapedCraftingRecipe.Builder.RowsStep.ResultStep,
        ShapedCraftingRecipe.Builder.EndStep {

    private final List<String> aisle = new ArrayList<>();
    private final Map<Character, Ingredient> ingredientMap = new HashMap<>();
    private final Map<Ingredient, Character> reverseIngredientMap = new IdentityHashMap<>();
    private ItemStack result;
    private String group;
    private String key;

    @Override
    public AisleStep aisle(String... aisle) {
        Objects.requireNonNull(aisle, "aisle");
        this.aisle.clear();
        this.ingredientMap.clear();
        this.reverseIngredientMap.clear();
        Collections.addAll(this.aisle, aisle);
        return this;
    }

    // Derleyici sırayı denetler, değeri denetleyemez: harfin desende olup olmadığına burada bakılır
    @Override
    public AisleStep.ResultStep where(char symbol, Ingredient ingredient) {
        if (aisle.stream().noneMatch(row -> row.indexOf(symbol) >= 0)) {
            throw new IllegalArgumentException("The symbol '" + symbol + "' is not defined in the aisle pattern.");
        }
        ingredientMap.put(symbol, ingredient == null ? Ingredient.empty() : ingredient);
        reverseIngredientMap.put(ingredient, symbol);
        return this;
    }

    @Override
    public RowsStep rows() {
        aisle.clear();
        ingredientMap.clear();
        return this;
    }

    // Satırı aisle desenine çevirir: her malzemeye bir harf verir. İki yol da aynı alanları doldurur,
    // build() hangisinin kullanıldığını bilmez.
    @Override
    public RowsStep.ResultStep row(int skip, Ingredient... ingredients) {
        int columns = ingredients.length + skip;
        if (!aisle.isEmpty()) {
            checkState(aisle.get(0).length() == columns, "The rows have an inconsistent width.");
        }
        StringBuilder row = new StringBuilder(" ".repeat(skip));
        int nextSymbol = 'A' + (columns * aisle.size());
        for (Ingredient ingredient : ingredients) {
            Character symbol = reverseIngredientMap.get(ingredient);
            if (symbol == null) {
                symbol = (char) nextSymbol;
                nextSymbol++;
            }
            row.append(symbol);
            ingredientMap.put(symbol, ingredient);
            reverseIngredientMap.put(ingredient, symbol);
        }
        aisle.add(row.toString());
        return this;
    }

    @Override
    public EndStep result(ItemStack result) {
        this.result = Objects.requireNonNull(result, "result");
        return this;
    }

    @Override
    public EndStep group(String name) {
        this.group = name;
        return this;
    }

    // Gerçekte key() ve key kontrolü AbstractResourceKeyedBuilder'dadır, geri kalanı build0() yapar
    @Override
    public ShapedCraftingRecipe.Builder key(String key) {
        this.key = Objects.requireNonNull(key, "key");
        return this;
    }

    @Override
    public RecipeRegistration build() {
        Objects.requireNonNull(key, "key");
        checkState(!aisle.isEmpty(), "aisle has not been set");
        checkState(!ingredientMap.isEmpty(), "no ingredients set");
        checkState(result != null, "no result set");
        int width = aisle.get(0).length();
        checkState(width > 0, "The aisle cannot be empty.");
        for (String row : aisle) {
            checkState(row.length() == width, "The aisle has an inconsistent width.");
        }
        return new RecipeRegistration(key,
                new ShapedCraftingRecipe(width, aisle.size(), resolvePattern(), result, group));
    }

    // Sadeleştirme: gerçekte bu işi Minecraft'ın ShapedRecipePattern.of(...) metodu yapar, hata metni bize aittir.
    private List<Ingredient> resolvePattern() {
        List<Ingredient> cells = new ArrayList<>();
        for (String row : aisle) {
            for (char symbol : row.toCharArray()) {
                Ingredient ingredient = symbol == ' ' ? Ingredient.empty() : ingredientMap.get(symbol);
                checkState(ingredient != null, "The symbol '" + symbol + "' has no ingredient.");
                cells.add(ingredient);
            }
        }
        return cells;
    }

    // Gerçekte Guava Preconditions.checkState
    private static void checkState(boolean expression, String message) {
        if (!expression) {
            throw new IllegalStateException(message);
        }
    }
}
