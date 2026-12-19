package me.erano.com.dp.afactory.collaborations.strategy.gof.maze.factories;

import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.DoorCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.RoomCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.creators.WallCreator;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Door;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Maze;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Room;
import me.erano.com.dp.afactory.collaborations.strategy.gof.maze.products.Wall;

// Tek factory sınıfı: aileyi subclass değil, constructor'a verilen creator nesneleri belirler.
// MazeSupplierFactory ile aynı fikir, farkı hazır Supplier / BiFunction yerine kendi interface'lerimizin olması.
//
// Kazancı: RoomCreator adı IntFunction<Room>'dan daha çok şey anlatır,
// creator'ın kendi alanları ve birden fazla metodu olabilir.
// Bedeli: her product için bir interface, her çeşit için bir sınıf.
// Yaratma işi tek satırlık new ise Supplier yeterlidir.
public class MazeStrategyFactory {

    private final WallCreator wallCreator;
    private final RoomCreator roomCreator;
    private final DoorCreator doorCreator;

    public MazeStrategyFactory(WallCreator wallCreator, RoomCreator roomCreator, DoorCreator doorCreator) {
        this.wallCreator = wallCreator;
        this.roomCreator = roomCreator;
        this.doorCreator = doorCreator;
    }

    // Maze hiçbir ailede değişmediği için ona strategy yazılmadı.
    public Maze makeMaze() {
        return new Maze();
    }

    public Wall makeWall() {
        return wallCreator.create();
    }

    public Room makeRoom(int number) {
        return roomCreator.create(number);
    }

    public Door makeDoor(Room room1, Room room2) {
        return doorCreator.create(room1, room2);
    }
}
