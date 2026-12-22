package me.erano.com.builder.classic.gof.maze;

// Builder -> operasyonlar bilerek boş, alt sınıflar yalnızca ilgilendiklerini override eder
public abstract class MazeBuilder {

    public void buildMaze() {
    }

    public void buildRoom(int room) {
    }

    public void buildDoor(int roomFrom, int roomTo) {
    }

    public Maze getMaze() {
        return null;
    }
}
