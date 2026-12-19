package me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Wall;

// Hem AbstractFactory hem ConcreteFactory: varsayılan parçaları üretir, alt sınıflar değiştirir
public class MazeFactory {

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
