package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.EnchantedRoom;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Spell;

// ConcreteStrategy
public class EnchantedRoomCreator implements RoomCreator {

    @Override
    public Room create(int number) {
        return new EnchantedRoom(number, new Spell());
    }
}
