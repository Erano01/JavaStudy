package me.erano.com.builder.classic.gof.maze;

// ConcreteBuilder -> labirent kurmaz, kurulacak parçaları sayar
public class CountingMazeBuilder extends MazeBuilder {

    private int rooms;
    private int doors;

    @Override
    public void buildRoom(int room) {
        rooms++;
    }

    @Override
    public void buildDoor(int roomFrom, int roomTo) {
        doors++;
    }

    public int getRooms() {
        return rooms;
    }

    public int getDoors() {
        return doors;
    }
}
