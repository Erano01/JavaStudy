package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

public class Door implements MapSite {

    private Room room1;
    private Room room2;
    private boolean open;

    public Door() {
    }

    protected Door(Door other) {
        this.room1 = other.room1;
        this.room2 = other.room2;
        this.open = other.open;
    }

    public Door copy() {
        return new Door(this);
    }

    // Kapının bağladığı odalar prototype'ta bilinemez, kopyalandıktan sonra verilir.
    public void initialize(Room room1, Room room2) {
        this.room1 = room1;
        this.room2 = room2;
    }

    public Room otherSideFrom(Room room) {
        return room == room1 ? room2 : room1;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    // Kapı açıksa geçilir, kapalıysa burnunu çarparsın
    @Override
    public void enter() {
        System.out.println(open ? "You pass through the door" : "The door is closed, you hurt your nose");
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " (" + room1.getRoomNumber() + "-" + room2.getRoomNumber() + ")";
    }
}
