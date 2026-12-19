package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

import java.util.LinkedHashMap;
import java.util.Map;

// Odaların koleksiyonu
public class Maze {

    private final Map<Integer, Room> rooms = new LinkedHashMap<>();

    public Maze() {
    }

    protected Maze(Maze other) {
        this.rooms.putAll(other.rooms);
    }

    public Maze copy() {
        return new Maze(this);
    }

    public void addRoom(Room room) {
        rooms.put(room.getRoomNumber(), room);
    }

    // Oda yoksa null döner
    public Room roomNo(int number) {
        return rooms.get(number);
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        for (Room room : rooms.values()) {
            text.append(room).append(":");
            for (Direction direction : Direction.values()) {
                text.append(" ").append(direction).append("=").append(room.getSide(direction));
            }
            text.append(System.lineSeparator());
        }
        return text.toString();
    }
}
