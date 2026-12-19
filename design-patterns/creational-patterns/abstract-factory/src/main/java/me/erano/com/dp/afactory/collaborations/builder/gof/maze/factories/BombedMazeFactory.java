package me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.BombedWall;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.RoomWithABomb;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Wall;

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
