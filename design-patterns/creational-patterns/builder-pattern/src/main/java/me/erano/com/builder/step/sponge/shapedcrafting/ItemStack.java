package me.erano.com.builder.step.sponge.shapedcrafting;

// org.spongepowered.api.item.inventory.ItemStack
// Sadeleştirme: gerçekte interface'tir ve değiştirilebilir, burada record.
public record ItemStack(ItemType type, int quantity) {

    public static ItemStack of(ItemType type, int quantity) {
        return new ItemStack(type, quantity);
    }
}
