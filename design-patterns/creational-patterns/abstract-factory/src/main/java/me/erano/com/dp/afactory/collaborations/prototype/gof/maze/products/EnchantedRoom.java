package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

// İçinde büyü bulunan oda
public class EnchantedRoom extends Room {

    private final Spell spell;

    public EnchantedRoom(Spell spell) {
        this.spell = spell;
    }

    protected EnchantedRoom(EnchantedRoom other) {
        super(other);
        this.spell = other.spell;
    }

    @Override
    public EnchantedRoom copy() {
        return new EnchantedRoom(this);
    }

    public Spell getSpell() {
        return spell;
    }
}
