package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products;

// İçinde büyü bulunan oda
public class EnchantedRoom extends Room {

    private final Spell spell;

    public EnchantedRoom(int roomNumber, Spell spell) {
        super(roomNumber);
        this.spell = spell;
    }

    public Spell getSpell() {
        return spell;
    }
}
