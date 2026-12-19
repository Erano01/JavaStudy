package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

import java.util.EnumMap;
import java.util.Map;

public class Room implements MapSite {

    private final Map<Direction, MapSite> sides = new EnumMap<>(Direction.class);
    private int roomNumber;

    public Room() {
    }

    // sides haritası paylaşılmaz: her kopyanın kendi haritası olur, yoksa bir odaya konan duvar hepsinde görünürdü.
    protected Room(Room other) {
        this.sides.putAll(other.sides);
        this.roomNumber = other.roomNumber;
    }

    public Room copy() {
        return new Room(this);
    }

    // GoF: oda numarası prototype'ta bilinemez, bu yüzden kopyalandıktan sonra initialize ile verilir.
    public void initialize(int roomNumber) {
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
