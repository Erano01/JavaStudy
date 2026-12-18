package me.erano.com.dp.afactory.inheritance.gof.maze;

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
