package me.erano.com.dp.fmethod.classic.gof.maze.creators;

import me.erano.com.dp.fmethod.classic.gof.maze.products.Direction;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Door;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Maze;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Room;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Wall;

// Creator -> createMaze() parçaları factory method'larla üretir
public class MazeGame {

    public Maze createMaze() {
        Maze maze = makeMaze();
        Room room1 = makeRoom(1);
        Room room2 = makeRoom(2);
        Door door = makeDoor(room1, room2);

        maze.addRoom(room1);
        maze.addRoom(room2);

        room1.setSide(Direction.NORTH, makeWall());
        room1.setSide(Direction.EAST, door);
        room1.setSide(Direction.SOUTH, makeWall());
        room1.setSide(Direction.WEST, makeWall());

        room2.setSide(Direction.NORTH, makeWall());
        room2.setSide(Direction.EAST, makeWall());
        room2.setSide(Direction.SOUTH, makeWall());
        room2.setSide(Direction.WEST, door);

        return maze;
    }

    // factory method'lar, varsayılan olarak en basit parçaları üretir
    public Maze makeMaze() {
        return new Maze();
    }

    public Wall makeWall() {
        return new Wall();
    }

    public Room makeRoom(int number) {
        return new Room(number);
    }

    public Door makeDoor(Room room1, Room room2) {
        return new Door(room1, room2);
    }
}
