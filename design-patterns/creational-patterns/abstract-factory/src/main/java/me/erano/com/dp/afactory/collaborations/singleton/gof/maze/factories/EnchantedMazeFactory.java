package me.erano.com.dp.afactory.collaborations.singleton.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.DoorNeedingSpell;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.EnchantedRoom;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Spell;

// ConcreteFactory
public class EnchantedMazeFactory extends MazeFactory {

    EnchantedMazeFactory() {
    }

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
