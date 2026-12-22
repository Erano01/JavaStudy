package me.erano.com.builder.classic.gof.maze;

// ConcreteBuilder -> basit bir labirent kurar
public class StandardMazeBuilder extends MazeBuilder {

    private Maze currentMaze;

    @Override
    public void buildMaze() {
        currentMaze = new Maze();
    }

    @Override
    public void buildRoom(int number) {
        if (currentMaze.roomNo(number) == null) {
            Room room = new Room(number);
            currentMaze.addRoom(room);
            for (Direction direction : Direction.values()) {
                room.setSide(direction, new Wall());
            }
        }
    }

    @Override
    public void buildDoor(int roomFrom, int roomTo) {
        Room room1 = currentMaze.roomNo(roomFrom);
        Room room2 = currentMaze.roomNo(roomTo);
        Door door = new Door(room1, room2);
        room1.setSide(commonWall(room1, room2), door);
        room2.setSide(commonWall(room2, room1), door);
    }

    @Override
    public Maze getMaze() {
        return currentMaze;
    }

    // Kitap gövdesini vermiyor. Burada odaların batıdan doğuya numara sırasıyla dizildiği varsayılır.
    private Direction commonWall(Room from, Room to) {
        return from.getRoomNumber() < to.getRoomNumber() ? Direction.EAST : Direction.WEST;
    }
}
