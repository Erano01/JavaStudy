package me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool;

// Product -> oyunun kendi sınıfı
public class Bullet implements Pool.Poolable {

    private int x;

    public void fire(int x) {
        this.x = x;
    }

    @Override
    public void reset() {
        x = 0;
    }

    @Override
    public String toString() {
        return "Bullet(x=" + x + ")";
    }
}
