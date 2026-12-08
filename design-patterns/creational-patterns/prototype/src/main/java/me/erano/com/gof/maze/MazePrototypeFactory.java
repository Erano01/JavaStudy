package me.erano.com.gof.maze;

// Parçaları new ile değil, verilen prototipleri klonlayarak üretir.
// Farklı bir labirent için alt sınıf yazmak yerine farklı prototipler vermek yeterlidir.
public class MazePrototypeFactory extends MazeFactory {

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

    @Override
    public Maze makeMaze() {
        return prototypeMaze.clone();
    }

    @Override
    public Wall makeWall() {
        return prototypeWall.clone();
    }

    @Override
    public Room makeRoom(int number) {
        Room room = prototypeRoom.clone();
        room.initialize(number);
        return room;
    }

    @Override
    public Door makeDoor(Room room1, Room room2) {
        Door door = prototypeDoor.clone();
        door.initialize(room1, room2);
        return door;
    }
}
