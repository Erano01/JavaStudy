package me.erano.com.dp.afactory.collaborations.singleton.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products.Wall;

// GoF Singleton, Sample Code (MazeFactory::Instance)
// Uygulama genelinde tek factory vardır, hangi aile olduğuna ilk erişimde karar verilir.
// Singleton olan factory'dir: product'lar yine her çağrıda yeni yaratılır.
//
// State tutmadığı için tek örneğin her yerde paylaşılması güvenlidir.
// Bedeli: yeni bir aile eklemek için createInstance() de değişmelidir.
public class MazeFactory {

    // Lazy holder: Holder sınıfı instance() ilk çağrıldığında yüklenir.
    // JVM bir sınıfı tek kez yüklediği için synchronized yazmadan thread-safe'tir.
    private static class Holder {
        private static final MazeFactory INSTANCE = createInstance();
    }

    // Alt sınıflar aynı pakettedir. Dışarıdan new yapılamaz.
    MazeFactory() {
    }

    public static MazeFactory instance() {
        return Holder.INSTANCE;
    }

    // Aile, GoF'taki gibi MAZESTYLE ortam değişkeninden okunur.
    private static MazeFactory createInstance() {
        String mazeStyle = System.getenv("MAZESTYLE");
        if ("bombed".equals(mazeStyle)) {
            return new BombedMazeFactory();
        }
        if ("enchanted".equals(mazeStyle)) {
            return new EnchantedMazeFactory();
        }
        return new MazeFactory();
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
