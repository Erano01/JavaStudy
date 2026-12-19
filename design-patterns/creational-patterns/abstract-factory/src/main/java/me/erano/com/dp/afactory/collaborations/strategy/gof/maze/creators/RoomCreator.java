package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;

// Strategy -> odanın nasıl yaratılacağı
public interface RoomCreator {

    Room create(int number);
}
