package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Wall;

// ConcreteStrategy
public class StandardWallCreator implements WallCreator {

    @Override
    public Wall create() {
        return new Wall();
    }
}
