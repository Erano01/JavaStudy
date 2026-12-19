package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

// Bomba patlarsa hasar gören duvar
public class BombedWall extends Wall {

    private boolean damaged;

    public BombedWall() {
    }

    protected BombedWall(BombedWall other) {
        super(other);
        this.damaged = other.damaged;
    }

    @Override
    public BombedWall copy() {
        return new BombedWall(this);
    }

    public boolean isDamaged() {
        return damaged;
    }

    public void damage() {
        damaged = true;
    }
}
