package me.erano.com.gof.maze;

// Singleton -> tek instance ilk istendiğinde oluşturulur.
// Alt sınıf, kitaptaki gibi MAZESTYLE ortam değişkenine göre seçilir.
public class MazeFactory {

    private static MazeFactory instance;

    protected MazeFactory() {
    }

    // synchronized kitapta yok: lazy initialization Java'da thread-safe olsun diye
    public static synchronized MazeFactory getInstance() {
        if (instance == null) {
            String mazeStyle = System.getenv("MAZESTYLE");
            if ("bombed".equals(mazeStyle)) {
                instance = new BombedMazeFactory();
            } else if ("enchanted".equals(mazeStyle)) {
                instance = new EnchantedMazeFactory();
            } else {
                instance = new MazeFactory();
            }
        }
        return instance;
    }

    public Maze makeMaze() {
        return new Maze();
    }

    public Wall makeWall() {
        return new Wall();
    }

    public Room makeRoom(int number) {
        return new Room(number);
    }

    public Door makeDoor(Room room1, Room room2) {
        return new Door(room1, room2);
    }
}
