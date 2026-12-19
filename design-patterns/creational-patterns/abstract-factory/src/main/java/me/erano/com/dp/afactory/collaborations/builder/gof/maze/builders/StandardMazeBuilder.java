package me.erano.com.dp.afactory.collaborations.builder.gof.maze.builders;

import me.erano.com.dp.afactory.collaborations.builder.gof.maze.factories.MazeFactory;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Direction;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Room;

// ConcreteBuilder
// İş bölümü: builder parçaların nasıl birleştirileceğini, factory hangi parçaların kullanılacağını bilir.
// Bu yüzden her aile için ayrı builder gerekmez (BombedMazeBuilder, EnchantedMazeBuilder...).
//
// Not: GoF'ta StandardMazeBuilder parçaları doğrudan new ile yaratır, factory alması bizim uyarlamamız.
public class StandardMazeBuilder implements MazeBuilder {

    private final MazeFactory factory;
    private final Maze maze;

    public StandardMazeBuilder(MazeFactory factory) {
        this.factory = factory;
        this.maze = factory.makeMaze();
    }

    // Oda dört duvarla kapalı başlar.
    @Override
    public MazeBuilder buildRoom(int number) {
        if (maze.roomNo(number) == null) {
            Room room = factory.makeRoom(number);
            for (Direction direction : Direction.values()) {
                room.setSide(direction, factory.makeWall());
            }
            maze.addRoom(room);
        }
        return this;
    }

    // Kapı, iki odanın ortak duvarının yerine konur.
    // Sadeleştirme: roomTo'nun hep roomFrom'un doğusunda olduğu varsayılır.
    @Override
    public MazeBuilder buildDoor(int roomFrom, int roomTo) {
        Room room1 = existingRoom(roomFrom);
        Room room2 = existingRoom(roomTo);
        Door door = factory.makeDoor(room1, room2);
        room1.setSide(Direction.EAST, door);
        room2.setSide(Direction.WEST, door);
        return this;
    }

    @Override
    public Maze getMaze() {
        return maze;
    }

    private Room existingRoom(int number) {
        Room room = maze.roomNo(number);
        if (room == null) {
            throw new IllegalStateException("Room " + number + " must be built before its door");
        }
        return room;
    }
}
