package me.erano.com.gof.movecommand;

// Editördeki grafik nesne
public class Graphic {

    private final String name;
    private Point position;

    public Graphic(String name, Point position) {
        this.name = name;
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public void move(Point delta) {
        position = position.plus(delta);
    }

    @Override
    public String toString() {
        return name + position;
    }
}
