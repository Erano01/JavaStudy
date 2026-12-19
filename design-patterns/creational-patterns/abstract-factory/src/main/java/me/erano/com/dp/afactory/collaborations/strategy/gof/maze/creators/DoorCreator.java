package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;

// Strategy -> kapının nasıl yaratılacağı
public interface DoorCreator {

    Door create(Room room1, Room room2);
}
