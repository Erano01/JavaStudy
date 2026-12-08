package me.erano.com.gof.maze;

public class BombedMazeFactory extends MazeFactory {

    protected BombedMazeFactory() {
    }

    @Override
    public Wall makeWall() {
        return new BombedWall();
    }

    @Override
    public Room makeRoom(int number) {
        return new RoomWithABomb(number);
    }
}
