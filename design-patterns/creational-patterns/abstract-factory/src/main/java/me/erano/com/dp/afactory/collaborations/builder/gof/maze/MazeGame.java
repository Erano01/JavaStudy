package me.erano.com.dp.afactory.collaborations.builder.gof.maze;

import me.erano.com.dp.afactory.collaborations.builder.gof.maze.builders.MazeBuilder;
import me.erano.com.dp.afactory.collaborations.builder.gof.maze.products.Maze;

// Client (Builder'daki adıyla Director) -> sadece labirentin planını bilir.
// classic.gof.maze'deki MazeGame ile karşılaştır: orada duvarlar da tek tek burada konuyordu.
public class MazeGame {

    public Maze createMaze(MazeBuilder builder) {
        return builder
                .buildRoom(1)
                .buildRoom(2)
                .buildDoor(1, 2)
                .getMaze();
    }
}
