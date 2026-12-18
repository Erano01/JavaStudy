package me.erano.com.dp.afactory.inheritance.gof.maze;

public class Wall implements MapSite {

    @Override
    public void enter() {
        System.out.println("You hit a wall");
    }

    @Override
    public String toString() {
        return getClass().getSimpleName();
    }
}
