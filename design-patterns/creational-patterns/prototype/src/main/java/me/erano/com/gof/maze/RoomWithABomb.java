package me.erano.com.gof.maze;

// ConcretePrototype
public class RoomWithABomb extends Room {

    public RoomWithABomb() {
    }

    protected RoomWithABomb(RoomWithABomb other) {
        super(other);
    }

    @Override
    public RoomWithABomb clone() {
        return new RoomWithABomb(this);
    }
}
