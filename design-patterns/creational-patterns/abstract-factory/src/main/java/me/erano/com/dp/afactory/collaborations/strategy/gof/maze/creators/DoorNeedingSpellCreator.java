package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.DoorNeedingSpell;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;

// ConcreteStrategy
public class DoorNeedingSpellCreator implements DoorCreator {

    @Override
    public Door create(Room room1, Room room2) {
        return new DoorNeedingSpell(room1, room2);
    }
}
