package me.erano.com.dp.afactory.collaborations.builder.gof.maze.builders;

import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Maze;

// Builder -> GoF Builder, Sample Code (MazeBuilder)
// Labirentin hangi adımlarla kurulduğunu tanımlar, duvarlardan hiç söz etmez.
public interface MazeBuilder {

    MazeBuilder buildRoom(int number);

    MazeBuilder buildDoor(int roomFrom, int roomTo);

    Maze getMaze();
}
