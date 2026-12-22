package me.erano.com.builder.classic.gof.maze;

// Director -> duvarların varlığından bile haberi yok, onları builder gizler
public class MazeGame {

    public Maze createMaze(MazeBuilder builder) {
        builder.buildMaze();
        builder.buildRoom(1);
        builder.buildRoom(2);
        builder.buildDoor(1, 2);
        return builder.getMaze();
    }

    // Kitapta 1001 oda tek tek yazılıp arası "// ..." ile geçilir
    public Maze createComplexMaze(MazeBuilder builder) {
        builder.buildMaze();
        for (int room = 1; room <= 1001; room++) {
            builder.buildRoom(room);
        }
        return builder.getMaze();
    }
}
