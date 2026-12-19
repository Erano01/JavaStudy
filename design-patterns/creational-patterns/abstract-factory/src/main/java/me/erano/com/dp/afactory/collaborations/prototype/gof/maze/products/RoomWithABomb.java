package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

// İçinde bomba olabilen oda
public class RoomWithABomb extends Room {

    public RoomWithABomb() {
    }

    protected RoomWithABomb(RoomWithABomb other) {
        super(other);
    }

    @Override
    public RoomWithABomb copy() {
        return new RoomWithABomb(this);
    }
}
