package me.erano.com.gof.maze;

public class Wall implements MapSite {

    public Wall() {
    }

    // Copy constructor
    protected Wall(Wall other) {
    }

    @Override
    public Wall clone() {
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
