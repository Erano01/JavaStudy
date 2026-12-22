package me.erano.com.dp.fmethod.collaborations.objectpool.libgdx.pool.creators;

import java.util.ArrayDeque;
import java.util.Deque;

// Creator -> com.badlogic.gdx.utils.Pool
// Havuzun kendisi Creator'dır: saklama ve tekrar kullanma mantığı burada, yaratma alt sınıfta.
// Oyunlarda her karede new yapmak garbage collector'ı tetikler ve takılmaya yol açar, havuz bunu önler.
// Sadeleştirme: gerçekte libGDX'in kendi Array'ini kullanır. freeAll() yoktur.
public abstract class Pool<T> {

    // En fazla kaç boş nesne saklanacağı
    public final int max;
    // Şimdiye kadar görülen en yüksek boş nesne sayısı
    public int peak;

    private final Deque<T> freeObjects = new ArrayDeque<>();

    public Pool() {
        this(Integer.MAX_VALUE);
    }

    public Pool(int max) {
        this.max = max;
    }

    // factory method -> sadece havuzda boş nesne kalmadığında çağrılır
    protected abstract T newObject();

    // Factory method'u kullanan iş mantığı: boş nesne varsa onu verir, yoksa yenisini yarattırır
    public T obtain() {
        return freeObjects.isEmpty() ? newObject() : freeObjects.pop();
    }

    // Nesneyi havuza geri koyar. Havuz doluysa nesne atılır.
    // Aynı nesnenin iki kez geri verilip verilmediğini kontrol etmez.
    public void free(T object) {
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        if (freeObjects.size() < max) {
            freeObjects.push(object);
            peak = Math.max(peak, freeObjects.size());
            reset(object);
        } else {
            discard(object);
        }
    }

    // Factory method'u kullanan iş mantığı: oyun başlarken nesneleri önceden yaratır
    public void fill(int size) {
        for (int i = 0; i < size; i++) {
            if (freeObjects.size() < max) {
                freeObjects.push(newObject());
            }
        }
        peak = Math.max(peak, freeObjects.size());
    }

    // hook -> geri verilen nesneyi temizler
    protected void reset(T object) {
        if (object instanceof Poolable poolable) {
            poolable.reset();
        }
    }

    // hook -> havuz doluyken geri verilen veya clear() ile atılan nesne için
    protected void discard(T object) {
        reset(object);
    }

    public void clear() {
        for (T object : freeObjects) {
            discard(object);
        }
        freeObjects.clear();
    }

    public int getFree() {
        return freeObjects.size();
    }

    // com.badlogic.gdx.utils.Pool.Poolable -> free() edilince reset() çağrılır
    public interface Poolable {
        void reset();
    }
}
