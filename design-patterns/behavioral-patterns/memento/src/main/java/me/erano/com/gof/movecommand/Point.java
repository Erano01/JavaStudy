package me.erano.com.gof.movecommand;

public class Point {

    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Point plus(Point other) {
        return new Point(x + other.x, y + other.y);
    }

    public Point negate() {
        return new Point(-x, -y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
