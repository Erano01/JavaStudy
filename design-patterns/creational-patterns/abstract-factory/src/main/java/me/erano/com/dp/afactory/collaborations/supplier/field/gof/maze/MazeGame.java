package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze;

import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.factories.MazeSupplierFactory;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Direction;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Room;

// Client -> hangi somut sınıfların üretildiğini bilmez
public class MazeGame {

    public Maze createMaze(MazeSupplierFactory factory) {
        Maze maze = factory.makeMaze();
        Room room1 = factory.makeRoom(1);
        Room room2 = factory.makeRoom(2);
        Door door = factory.makeDoor(room1, room2);

        maze.addRoom(room1);
        maze.addRoom(room2);

        room1.setSide(Direction.NORTH, factory.makeWall());
        room1.setSide(Direction.EAST, door);
        room1.setSide(Direction.SOUTH, factory.makeWall());
        room1.setSide(Direction.WEST, factory.makeWall());

        room2.setSide(Direction.NORTH, factory.makeWall());
        room2.setSide(Direction.EAST, factory.makeWall());
        room2.setSide(Direction.SOUTH, factory.makeWall());
        room2.setSide(Direction.WEST, door);

        return maze;
    }
}
