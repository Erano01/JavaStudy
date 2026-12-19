package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

// Yalnızca büyüyle açılan kapı
public class DoorNeedingSpell extends Door {

    public DoorNeedingSpell() {
    }

    protected DoorNeedingSpell(DoorNeedingSpell other) {
        super(other);
    }

    @Override
    public DoorNeedingSpell copy() {
        return new DoorNeedingSpell(this);
    }

    public void open(Spell spell) {
        setOpen(spell != null);
    }
}
