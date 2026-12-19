package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;

// ConcreteStrategy
public class StandardDoorCreator implements DoorCreator {

    @Override
    public Door create(Room room1, Room room2) {
        return new Door(room1, room2);
    }
}
