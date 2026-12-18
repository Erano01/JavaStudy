package me.erano.com.dp.afactory.classic.gof.maze;

// ConcreteFactory
public class BombedMazeFactory extends MazeFactory {

    @Override
    public Wall makeWall() {
        return new BombedWall();
    }

    @Override
    public Room makeRoom(int number) {
        return new RoomWithABomb(number);
    }
}
