package me.erano.com.dp.fmethod.classic.gof.maze.creators;

import me.erano.com.dp.fmethod.classic.gof.maze.products.BombedWall;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Room;
import me.erano.com.dp.fmethod.classic.gof.maze.products.RoomWithABomb;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Wall;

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
