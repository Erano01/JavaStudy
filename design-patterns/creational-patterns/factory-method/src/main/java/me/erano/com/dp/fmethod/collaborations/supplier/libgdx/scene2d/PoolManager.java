package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.DefaultPool;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.DefaultPool.PoolSupplier;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.Pool;

// com.badlogic.gdx.utils.PoolManager -> deprecated olan Pools'un yerine geldi
// Türe göre havuz tutar. Pools bilinmeyen bir tür için sessizce ReflectionPool yaratırdı,
// PoolManager ise kayıt ister: türün nasıl yaratılacağı baştan supplier ile söylenmelidir.
// Sadeleştirme: gerçekte libGDX'in ObjectMap'ini kullanır, hata tipi GdxRuntimeException'dır.
public class PoolManager {

    private final Map<Class<?>, Pool<?>> typePools = new HashMap<>();

    // Supplier'dan ConcreteCreator yaratır
    public <T> void addPool(Class<T> poolClass, PoolSupplier<T> poolSupplier) {
        addPool(poolClass, new DefaultPool<>(poolSupplier));
    }

    // Kendi Pool alt sınıfını yazan da kaydedebilir
    public <T> void addPool(Class<T> poolClass, Pool<T> pool) {
        Pool<?> oldPool = typePools.put(poolClass, pool);
        if (oldPool != null) {
            throw new IllegalStateException("Attempt to add pool with already existing class: " + poolClass);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> Pool<T> getPool(Class<T> type) {
        Pool<T> pool = (Pool<T>) typePools.get(type);
        if (pool == null) {
            throw new IllegalStateException("Attempt to get pool with unknown class: " + type
                    + ", register using PoolManager#addPool(" + type.getSimpleName() + "::new)");
        }
        return pool;
    }

    @SuppressWarnings("unchecked")
    public <T> Pool<T> getPoolOrNull(Class<T> type) {
        return (Pool<T>) typePools.get(type);
    }
}
