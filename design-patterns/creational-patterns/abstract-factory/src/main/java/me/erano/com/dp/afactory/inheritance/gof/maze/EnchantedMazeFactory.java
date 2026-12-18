package me.erano.com.dp.afactory.inheritance.gof.maze;

// ConcreteFactory
public class EnchantedMazeFactory extends MazeFactory {

    @Override
    public Room makeRoom(int number) {
        return new EnchantedRoom(number, castSpell());
    }

    @Override
    public Door makeDoor(Room room1, Room room2) {
        return new DoorNeedingSpell(room1, room2);
    }

    protected Spell castSpell() {
        return new Spell();
    }
}
