package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.pool;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.creators.PooledObjectFactory;
import me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products.PooledObject;

// org.apache.commons.pool2.impl.GenericObjectPool -> Creator değil, Creator'ın client'ıdır
// Hangi nesnenin yaratıldığını bilmez: yaratmayı ve temizlemeyi factory'ye bırakır.
// libGDX Pool'dan farkı: kalıtımla değil, constructor'dan verilen factory nesnesiyle çalışır.
// Sadeleştirme: thread-safe değildir. Gerçekte LinkedBlockingDeque kullanır, havuz tükenince bekler,
// boşta kalan nesneleri arka planda temizler. Burada tükenince hemen hata fırlatır.
public class GenericObjectPool<T> implements ObjectPool<T> {

    public static final int DEFAULT_MAX_TOTAL = 8;
    public static final int DEFAULT_MAX_IDLE = 8;

    private final PooledObjectFactory<T> factory;
    private final int maxTotal;
    private final int maxIdle;
    private final Deque<PooledObject<T>> idleObjects = new ArrayDeque<>();
    // Geri verilen nesnenin sarmalayıcısını bulmak için. equals() değil, nesnenin kimliği kullanılır:
    // içi aynı olan iki StringBuffer farklı nesnelerdir. Gerçekte IdentityWrapper anahtarlı ConcurrentHashMap'tir.
    private final Map<T, PooledObject<T>> allObjects = new IdentityHashMap<>();

    public GenericObjectPool(PooledObjectFactory<T> factory) {
        this(factory, DEFAULT_MAX_TOTAL, DEFAULT_MAX_IDLE);
    }

    public GenericObjectPool(PooledObjectFactory<T> factory, int maxTotal, int maxIdle) {
        this.factory = factory;
        this.maxTotal = maxTotal;
        this.maxIdle = maxIdle;
    }

    @Override
    public T borrowObject() throws Exception {
        PooledObject<T> pooledObject = idleObjects.pollFirst();
        if (pooledObject == null) {
            pooledObject = create();
            if (pooledObject == null) {
                throw new NoSuchElementException("Pool exhausted");
            }
        }
        pooledObject.allocate();
        factory.activateObject(pooledObject);
        return pooledObject.getObject();
    }

    @Override
    public void returnObject(T object) throws Exception {
        PooledObject<T> pooledObject = allObjects.get(object);
        if (pooledObject == null) {
            throw new IllegalStateException("Returned object not currently part of this pool");
        }
        factory.passivateObject(pooledObject);
        if (!pooledObject.deallocate()) {
            throw new IllegalStateException("Object has already been returned to this pool or is invalid");
        }
        if (idleObjects.size() >= maxIdle) {
            destroy(pooledObject);
        } else {
            idleObjects.addFirst(pooledObject); // LIFO: en son dönen ilk verilir (gerçekte lifo ayarına bağlı)
        }
    }

    @Override
    public void addObject() throws Exception {
        PooledObject<T> pooledObject = create();
        if (pooledObject != null) {
            factory.passivateObject(pooledObject);
            idleObjects.addFirst(pooledObject);
        }
    }

    // Yaratma işini factory'ye devreder, sınırı kendisi kontrol eder
    private PooledObject<T> create() throws Exception {
        if (allObjects.size() >= maxTotal) {
            return null;
        }
        PooledObject<T> pooledObject = factory.makeObject();
        allObjects.put(pooledObject.getObject(), pooledObject);
        return pooledObject;
    }

    private void destroy(PooledObject<T> pooledObject) throws Exception {
        idleObjects.remove(pooledObject);
        allObjects.remove(pooledObject.getObject());
        factory.destroyObject(pooledObject);
    }

    @Override
    public int getNumIdle() {
        return idleObjects.size();
    }

    @Override
    public int getNumActive() {
        return allObjects.size() - idleObjects.size();
    }
}
