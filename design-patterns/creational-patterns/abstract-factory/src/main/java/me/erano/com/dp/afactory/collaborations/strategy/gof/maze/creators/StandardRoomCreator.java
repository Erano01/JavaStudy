package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;

// ConcreteStrategy
public class StandardRoomCreator implements RoomCreator {

    @Override
    public Room create(int number) {
        return new Room(number);
    }
}
