package me.erano.com.dp.af.gof.maze;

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
