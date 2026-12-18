package me.erano.com.dp.afactory.enums.guavacache;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.enums.guavacache.factories.Strength;
import me.erano.com.dp.afactory.enums.guavacache.products.Equivalence;
import me.erano.com.dp.afactory.enums.guavacache.products.ValueReference;

// Client -> com.google.common.cache.LocalCache'in sadeleştirilmiş hali
// Hangi referans türüyle çalıştığını bilmez, sadece Strength'in verdiği product'ları kullanır.
public class LocalCache<K, V> {

    private final Map<K, ValueReference<V>> entries = new HashMap<>();
    private final Strength valueStrength;
    private final Equivalence valueEquivalence;

    public LocalCache(Strength valueStrength) {
        this.valueStrength = valueStrength;
        this.valueEquivalence = valueStrength.defaultEquivalence();
    }

    public void put(K key, V value) {
        entries.put(key, valueStrength.referenceValue(value));
    }

    // Değer yoksa ya da garbage collector topladıysa null döner.
    public V getIfPresent(K key) {
        ValueReference<V> reference = entries.get(key);
        return reference == null ? null : reference.get();
    }

    public boolean containsValue(Object value) {
        for (ValueReference<V> reference : entries.values()) {
            V cached = reference.get();
            if (cached != null && valueEquivalence.equivalent(cached, value)) {
                return true;
            }
        }
        return false;
    }
}
