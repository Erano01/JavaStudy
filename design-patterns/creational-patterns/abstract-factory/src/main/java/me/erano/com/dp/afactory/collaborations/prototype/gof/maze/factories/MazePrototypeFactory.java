package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products.Wall;

// Tek factory sınıfı: aileyi subclass değil, constructor'a verilen prototype'lar belirler.
// classic.gof.maze'de her aile için ayrı sınıf gerekirdi (BombedMazeFactory, EnchantedMazeFactory).
// Not: GoF'ta bu sınıf MazeFactory'den türer, burada örnek kendi içinde kalsın diye bağımsızdır.
public class MazePrototypeFactory {

    private final Maze prototypeMaze;
    private final Wall prototypeWall;
    private final Room prototypeRoom;
    private final Door prototypeDoor;

    public MazePrototypeFactory(Maze maze, Wall wall, Room room, Door door) {
        this.prototypeMaze = maze;
        this.prototypeWall = wall;
        this.prototypeRoom = room;
        this.prototypeDoor = door;
    }

    public Maze makeMaze() {
        return prototypeMaze.copy();
    }

    public Wall makeWall() {
        return prototypeWall.copy();
    }

    public Room makeRoom(int number) {
        Room room = prototypeRoom.copy();
        room.initialize(number);
        return room;
    }

    public Door makeDoor(Room room1, Room room2) {
        Door door = prototypeDoor.copy();
        door.initialize(room1, room2);
        return door;
    }
}
