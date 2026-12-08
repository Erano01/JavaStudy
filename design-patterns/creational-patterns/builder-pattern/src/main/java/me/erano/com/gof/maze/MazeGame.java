package me.erano.com.gof.maze;

// Director -> duvarların varlığından bile haberi yok, onları builder gizler
public class MazeGame {

    public Maze createMaze(MazeBuilder builder) {
        builder.buildMaze();
        builder.buildRoom(1);
        builder.buildRoom(2);
        builder.buildDoor(1, 2);
        return builder.getMaze();
    }
}
