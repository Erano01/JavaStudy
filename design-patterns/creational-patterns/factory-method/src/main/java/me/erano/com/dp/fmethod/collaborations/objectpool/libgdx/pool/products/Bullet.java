package me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.products;

import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators.Pool;

// Product -> libGDX wiki'deki Object Pooling örneğinin Bullet sınıfı
// Sadeleştirme: konum Vector2 yerine iki float'tır. id sadece yeniden kullanımı görmek içindir.
public class Bullet implements Pool.Poolable {

    private static int created;

    public final int id = ++created;
    public float x;
    public float y;
    public boolean alive;

    // Havuz nesneyi parametresiz yaratır, asıl başlangıç değerleri init() ile verilir
    public Bullet() {
    }

    public void init(float x, float y) {
        this.x = x;
        this.y = y;
        alive = true;
    }

    public void update(float delta) {
        x += 60 * delta;
        if (x > 100) {
            alive = false;
        }
    }

    // free() edilince çağrılır: bir sonraki obtain() eski değerleri görmesin
    @Override
    public void reset() {
        x = 0;
        y = 0;
        alive = false;
    }

    @Override
    public String toString() {
        return "Bullet#" + id;
    }
}
