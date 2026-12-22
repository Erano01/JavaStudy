package me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.creators;

import java.util.ArrayDeque;
import java.util.Deque;

// Creator -> com.badlogic.gdx.utils.Pool (ayrıntılı hali: collaborations.objectpool.libgdx.pool)
public abstract class Pool<T> {

    private final Deque<T> freeObjects = new ArrayDeque<>();

    // factory method
    protected abstract T newObject();

    // Factory method'u kullanan iş mantığı
    public T obtain() {
        return freeObjects.isEmpty() ? newObject() : freeObjects.pop();
    }

    public void free(T object) {
        freeObjects.push(object);
    }

    public int getFree() {
        return freeObjects.size();
    }
}
