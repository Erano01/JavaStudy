package me.erano.com.builder.step.sponge.shapedcrafting;

// Product -> org.spongepowered.api.item.recipe.RecipeRegistration
// Tarifi, oyuna kaydedileceği key ile birlikte taşır. build() tarifi değil bunu döner.
// Sadeleştirme: gerçekte interface'tir, key'in tipi ResourceKey'dir ve hangi DataPack'e ait olduğunu da bilir.
public record RecipeRegistration(String key, ShapedCraftingRecipe recipe) {
}
