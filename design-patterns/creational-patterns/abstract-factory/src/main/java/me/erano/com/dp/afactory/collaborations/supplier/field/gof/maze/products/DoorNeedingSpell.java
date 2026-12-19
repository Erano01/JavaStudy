package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products;

// Yalnızca büyüyle açılan kapı
public class DoorNeedingSpell extends Door {

    public DoorNeedingSpell(Room room1, Room room2) {
        super(room1, room2);
    }

    public void open(Spell spell) {
        setOpen(spell != null);
    }
}
