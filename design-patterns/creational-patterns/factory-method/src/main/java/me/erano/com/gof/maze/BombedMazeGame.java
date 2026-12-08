package me.erano.com.gof.maze;

// ConcreteCreator
public class BombedMazeGame extends MazeGame {

    @Override
    public Wall makeWall() {
        return new BombedWall();
    }

    @Override
    public Room makeRoom(int number) {
        return new RoomWithABomb(number);
    }
}
