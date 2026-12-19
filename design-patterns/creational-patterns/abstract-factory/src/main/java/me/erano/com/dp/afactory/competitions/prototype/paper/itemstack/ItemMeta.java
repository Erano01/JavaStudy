package me.erano.com.dp.afactory.competitions.prototype.paper.itemstack;

import java.util.Map;
import java.util.TreeMap;

// org.bukkit.inventory.meta.ItemMeta -> eşyanın oyun sırasında oluşan özellikleri
public class ItemMeta {

    private String displayName;
    private int damage;
    private final Map<String, Integer> enchants = new TreeMap<>();

    public ItemMeta() {
    }

    ItemMeta(ItemMeta other) {
        this.displayName = other.displayName;
        this.damage = other.damage;
        this.enchants.putAll(other.enchants);
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void addEnchant(String enchantment, int level) {
        enchants.put(enchantment, level);
    }

    @Override
    public String toString() {
        return "'" + displayName + "' damage=" + damage + " " + enchants;
    }
}
