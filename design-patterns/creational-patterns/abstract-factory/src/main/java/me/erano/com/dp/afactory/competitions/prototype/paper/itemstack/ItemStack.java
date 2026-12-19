package me.erano.com.dp.afactory.competitions.prototype.paper.itemstack;

// Prototype -> org.bukkit.inventory.ItemStack
//
// Neden Abstract Factory değil: eşyanın adı, hasarı ve büyüleri oyun sırasında oluştu.
// Factory "yeni bir elmas kılıç" yaratabilir, "oyuncunun elindeki bu kılıcı" yaratamaz.
public class ItemStack implements Cloneable {

    private final String type;
    private ItemMeta meta = new ItemMeta();

    public ItemStack(String type) {
        this.type = type;
    }

    // Sadeleştirme: Bukkit'te getItemMeta() kopya döner, değişiklik setItemMeta() ile geri yazılır.
    public ItemMeta getItemMeta() {
        return meta;
    }

    // super.clone() meta'nın sadece referansını kopyalar. Meta ayrıca kopyalanmazsa
    // kopyaya eklenen büyü oyuncunun asıl eşyasında da görünürdü.
    @Override
    public ItemStack clone() {
        try {
            ItemStack copy = (ItemStack) super.clone();
            copy.meta = new ItemMeta(meta);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return type + " " + meta;
    }
}
