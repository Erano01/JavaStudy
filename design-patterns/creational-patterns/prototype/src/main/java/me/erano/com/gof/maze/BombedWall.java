package me.erano.com.gof.maze;

// ConcretePrototype
public class BombedWall extends Wall {

    private final boolean bomb;

    public BombedWall(boolean bomb) {
        this.bomb = bomb;
    }

    protected BombedWall(BombedWall other) {
        super(other);
        this.bomb = other.bomb;
    }

    public boolean hasBomb() {
        return bomb;
    }

    @Override
    public BombedWall clone() {
        return new BombedWall(this);
    }
}
