package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.RoomWithABomb;

// ConcreteStrategy
public class RoomWithABombCreator implements RoomCreator {

    @Override
    public Room create(int number) {
        return new RoomWithABomb(number);
    }
}
