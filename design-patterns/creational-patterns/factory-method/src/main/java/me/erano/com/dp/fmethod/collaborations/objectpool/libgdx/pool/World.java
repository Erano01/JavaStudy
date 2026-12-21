package me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators.Pool;
import me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.products.Bullet;

// Client -> libGDX wiki'deki Object Pooling örneğinin World sınıfı
// Mermi hangi yolla yaratılıyor bilmez, sadece obtain() ve free() çağırır.
public class World {

    private final List<Bullet> activeBullets = new ArrayList<>();
    private final Pool<Bullet> bulletPool;

    public World(Pool<Bullet> bulletPool) {
        this.bulletPool = bulletPool;
    }

    // libGDX'te en sık görülen kullanım: ConcreteCreator anonim sınıftır, ayrı dosyası yoktur
    public World() {
        this(new Pool<Bullet>() {
            @Override
            protected Bullet newObject() {
                return new Bullet();
            }
        });
    }

    public void fire(float x, float y) {
        Bullet bullet = bulletPool.obtain();
        bullet.init(x, y);
        activeBullets.add(bullet);
    }

    // Ölen mermiler havuza geri döner
    public void update(float delta) {
        Iterator<Bullet> iterator = activeBullets.iterator();
        while (iterator.hasNext()) {
            Bullet bullet = iterator.next();
            bullet.update(delta);
            if (!bullet.alive) {
                iterator.remove();
                bulletPool.free(bullet);
            }
        }
    }

    public List<Bullet> getActiveBullets() {
        return activeBullets;
    }

    public Pool<Bullet> getBulletPool() {
        return bulletPool;
    }
}
