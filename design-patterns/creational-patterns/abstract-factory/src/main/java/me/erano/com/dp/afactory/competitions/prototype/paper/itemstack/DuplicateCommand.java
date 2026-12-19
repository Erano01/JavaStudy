package me.erano.com.dp.afactory.competitions.prototype.paper.itemstack;

import java.util.List;

// Client -> yöneticinin elindeki eşyayı çoğaltan bir /duplicate komutu
// Eşyanın ne olduğunu ve hangi özellikleri taşıdığını bilmesi gerekmez.
public class DuplicateCommand {

    public ItemStack execute(List<ItemStack> inventory, int heldSlot) {
        ItemStack copy = inventory.get(heldSlot).clone();
        inventory.add(copy);
        return copy;
    }
}
