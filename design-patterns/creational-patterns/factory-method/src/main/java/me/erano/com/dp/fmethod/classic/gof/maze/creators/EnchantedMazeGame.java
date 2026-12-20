package me.erano.com.dp.fmethod.classic.gof.maze.creators;

import me.erano.com.dp.fmethod.classic.gof.maze.products.Door;
import me.erano.com.dp.fmethod.classic.gof.maze.products.DoorNeedingSpell;
import me.erano.com.dp.fmethod.classic.gof.maze.products.EnchantedRoom;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Room;
import me.erano.com.dp.fmethod.classic.gof.maze.products.Spell;

// ConcreteCreator
public class EnchantedMazeGame extends MazeGame {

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
