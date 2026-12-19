package me.erano.com.dp.afactory.collaborations.prototype.gof.maze.products;

// Prototype: copy() kendi sınıfından yeni bir nesne döner, factory somut sınıfı bilmek zorunda kalmaz.
public class Wall implements MapSite {

    public Wall() {
    }

    protected Wall(Wall other) {
    }

    public Wall copy() {
        return new Wall(this);
    }

    @Override
    public void enter() {
        System.out.println("You hit a wall");
    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
