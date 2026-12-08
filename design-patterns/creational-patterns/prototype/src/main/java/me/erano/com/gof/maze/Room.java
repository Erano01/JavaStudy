package me.erano.com.gof.maze;

import java.util.EnumMap;
import java.util.Map;

public class Room implements MapSite {

    private final Map<Direction, MapSite> sides = new EnumMap<>(Direction.class);
    private int roomNumber;

    // Prototip olarak kullanılacak oda, numarası initialize() ile verilir
    public Room() {
    }

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    // Copy constructor
    protected Room(Room other) {
        this.roomNumber = other.roomNumber;
        this.sides.putAll(other.sides);
    }

    public void initialize(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public Room clone() {
        return new Room(this);
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public MapSite getSide(Direction direction) {
        return sides.get(direction);
    }

    public void setSide(Direction direction, MapSite site) {
        sides.put(direction, site);
    }

    @Override
    public void enter() {
        System.out.println("Entered room " + roomNumber);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + roomNumber;
    }
}
