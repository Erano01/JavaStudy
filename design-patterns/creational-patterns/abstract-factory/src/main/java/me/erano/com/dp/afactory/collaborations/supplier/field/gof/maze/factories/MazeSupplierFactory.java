package me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.factories;

import java.util.function.BiFunction;
import java.util.function.IntFunction;
import java.util.function.Supplier;

import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.supplier.field.gof.maze.products.Wall;

// Tek factory sınıfı: aileyi subclass değil, constructor'a verilen fonksiyonlar belirler.
// MazePrototypeFactory'den farkı: hazır nesne kopyalanmaz, fonksiyon her çağrıda constructor'ı çalıştırır.
// Bu yüzden product'larda copy() ve initialize() gerekmez, alanlar final kalabilir.
//
// Parametre alan product'lar için Supplier yetmez, onun parametreli karşılıkları kullanılır.
// Her product'ın imzası farklı olduğu için Map (registry) yerine ayrı alanlar seçildi.
public class MazeSupplierFactory {

    private final Supplier<? extends Maze> mazeSupplier;
    private final Supplier<? extends Wall> wallSupplier;
    private final IntFunction<? extends Room> roomFunction;
    private final BiFunction<Room, Room, ? extends Door> doorFunction;

    public MazeSupplierFactory(Supplier<? extends Maze> mazeSupplier,
            Supplier<? extends Wall> wallSupplier,
            IntFunction<? extends Room> roomFunction,
            BiFunction<Room, Room, ? extends Door> doorFunction) {
        this.mazeSupplier = mazeSupplier;
        this.wallSupplier = wallSupplier;
        this.roomFunction = roomFunction;
        this.doorFunction = doorFunction;
    }

    public Maze makeMaze() {
        return mazeSupplier.get();
    }

    public Wall makeWall() {
        return wallSupplier.get();
    }

    public Room makeRoom(int number) {
        return roomFunction.apply(number);
    }

    public Door makeDoor(Room room1, Room room2) {
        return doorFunction.apply(room1, room2);
    }
}
