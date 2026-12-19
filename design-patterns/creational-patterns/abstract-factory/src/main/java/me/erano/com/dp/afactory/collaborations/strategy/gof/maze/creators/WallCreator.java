package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Wall;

// Strategy -> duvarın nasıl yaratılacağı
public interface WallCreator {

    Wall create();
}
