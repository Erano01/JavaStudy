package me.erano.com.dp.afactory.classic.gof.maze.factories;

import me.erano.com.dp.afactory.classic.gof.maze.products.Door;
import me.erano.com.dp.afactory.classic.gof.maze.products.Maze;
import me.erano.com.dp.afactory.classic.gof.maze.products.Room;
import me.erano.com.dp.afactory.classic.gof.maze.products.Wall;

// Hem AbstractFactory hem ConcreteFactory: varsayılan parçaları üretir, alt sınıflar değiştirir
// interface olarak da yapılabilir :
// default method -> optional override, has implementation by default
// signature -> subclassess must be override it.

// abstract class olarak da yapılabilir : buradaki methodları
// final method -> cannot override by subclasses
// abstract method -> subclassess must be override it.
// non final/abstract method -> optional override

// GoF burada somut sınıf seçmiş: alt sınıf sadece değişen parçaları yazar.
// Bedeli: override etmeyi unutursan derleyici uyarmaz, sade parça üretilir.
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
