package me.erano.com.builder.step.sponge.shapedcrafting;

import java.util.Set;
import java.util.function.Predicate;

// org.spongepowered.api.item.recipe.crafting.Ingredient
// Tarifteki bir hücreye hangi eşyaların konabileceğini söyler.
// Sadeleştirme: gerçekte interface'tir, kendi builder'ı vardır ve ItemType yerine ItemStack test eder.
public final class Ingredient implements Predicate<ItemType> {

    private static final Ingredient EMPTY = new Ingredient(Set.of(ItemType.AIR));

    private final Set<ItemType> itemTypes;

    private Ingredient(Set<ItemType> itemTypes) {
        this.itemTypes = itemTypes;
    }

    public static Ingredient empty() {
        return EMPTY;
    }

    public static Ingredient of(ItemType... itemTypes) {
        return itemTypes.length == 0 ? EMPTY : new Ingredient(Set.of(itemTypes));
    }

    @Override
    public boolean test(ItemType itemType) {
        return itemTypes.contains(itemType);
    }
}
