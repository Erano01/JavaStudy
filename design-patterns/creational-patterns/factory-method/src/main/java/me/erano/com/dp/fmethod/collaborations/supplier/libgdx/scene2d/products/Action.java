package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products;

import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.Actor;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.Pool;

// Product -> com.badlogic.gdx.scenes.scene2d.Action
// Bir actor'a zamanla uygulanan iş: hareket, solma, dönme. Bir oyun karesinde yüzlercesi yaratılabilir, bu yüzden havuzlanır.
// Hangi havuzdan geldiğini kendisi bilir: actor'dan ayrılınca kendini o havuza geri verir.
public abstract class Action implements Pool.Poolable {

    protected Actor actor;
    protected Actor target;
    @SuppressWarnings("rawtypes")
    private Pool pool;

    // true dönerse bitmiştir, actor onu listeden çıkarır
    public abstract boolean act(float delta);

    // Aynı action'ı baştan çalıştırmak için
    public void restart() {
    }

    @SuppressWarnings("unchecked")
    public void setActor(Actor actor) {
        this.actor = actor;
        if (target == null) {
            target = actor;
        }
        if (actor == null && pool != null) {
            pool.free(this);
            pool = null;
        }
    }

    // free() çağırır: bir sonraki obtain() yeni yaratılmış gibi temiz bir action alır
    @Override
    public void reset() {
        actor = null;
        target = null;
        pool = null;
        restart();
    }

    @SuppressWarnings("rawtypes")
    public Pool getPool() {
        return pool;
    }

    @SuppressWarnings("rawtypes")
    public void setPool(Pool pool) {
        this.pool = pool;
    }
}
