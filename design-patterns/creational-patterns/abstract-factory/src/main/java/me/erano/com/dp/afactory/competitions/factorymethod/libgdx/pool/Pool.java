package me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool;

import java.util.ArrayDeque;
import java.util.Deque;

// Creator -> com.badlogic.gdx.utils.Pool
// Saniyede onlarca kez yaratılan nesneler (mermi, efekt) çöpe atılmaz, tekrar kullanılır.
// Böylece garbage collector oyunu takılmaya uğratmaz.
//
// Neden Abstract Factory değil: her havuz tek bir product üretir. Ortak olan yaratma değil, saklama mantığıdır.
public abstract class Pool<T> {

    private final Deque<T> freeObjects = new ArrayDeque<>();

    // Factory Method: havuz boşsa yeni nesneyi alt sınıf yaratır.
    protected abstract T newObject();

    public T obtain() {
        return freeObjects.isEmpty() ? newObject() : freeObjects.pop();
    }

    public void free(T object) {
        freeObjects.push(object);
        if (object instanceof Poolable) {
            ((Poolable) object).reset();
        }
    }

    // Havuza dönen nesnenin eski durumu temizlenir.
    public interface Poolable {
        void reset();
    }
}
