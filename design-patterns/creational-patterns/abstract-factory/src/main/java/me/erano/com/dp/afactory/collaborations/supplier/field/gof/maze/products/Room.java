package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products;

import java.util.EnumMap;
import java.util.Map;

public class Room implements MapSite {

    private final Map<Direction, MapSite> sides = new EnumMap<>(Direction.class);
    private final int roomNumber;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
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
