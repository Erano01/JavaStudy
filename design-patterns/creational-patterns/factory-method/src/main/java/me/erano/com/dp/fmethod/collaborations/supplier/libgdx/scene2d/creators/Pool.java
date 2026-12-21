package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators;

import java.util.ArrayDeque;
import java.util.Deque;

// Creator -> com.badlogic.gdx.utils.Pool
// objectpool.libgdx.pool'daki Pool'un kısaltılmışı: burada odak havuz değil, factory method'un supplier'a devredilmesi.
public abstract class Pool<T> {

    private final Deque<T> freeObjects = new ArrayDeque<>();

    // factory method
    protected abstract T newObject();

    // Factory method'u kullanan iş mantığı
    public T obtain() {
        return freeObjects.isEmpty() ? newObject() : freeObjects.pop();
    }

    public void free(T object) {
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        freeObjects.push(object);
        if (object instanceof Poolable poolable) {
            poolable.reset();
        }
    }

    public int getFree() {
        return freeObjects.size();
    }

    // com.badlogic.gdx.utils.Pool.Poolable
    public interface Poolable {
        void reset();
    }
}
