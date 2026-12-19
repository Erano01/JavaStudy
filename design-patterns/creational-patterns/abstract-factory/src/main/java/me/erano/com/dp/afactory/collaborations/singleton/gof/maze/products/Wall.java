package me.erano.com.dp.afactory.collaborations.singleton.gof.maze.products;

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
