package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products;

// Bomba patlarsa hasar gören duvar
public class BombedWall extends Wall {

    private boolean damaged;

    public boolean isDamaged() {
        return damaged;
    }

    public void damage() {
        damaged = true;
    }
}
