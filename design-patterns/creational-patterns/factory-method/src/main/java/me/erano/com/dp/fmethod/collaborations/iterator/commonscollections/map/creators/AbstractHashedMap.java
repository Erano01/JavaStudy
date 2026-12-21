package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.HashEntry;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.HashEntrySetIterator;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.HashMapIterator;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.MapIterator;

// Creator -> org.apache.commons.collections4.map.AbstractHashedMap
// abstract değildir: factory method'ların varsayılanı vardır, HashedMap onları olduğu gibi kullanır.
// Map mantığı (put, get, toString, hashCode) hangi entry'nin ve hangi iterator'ın geldiğini bilmez.
// Sadeleştirme: kapasite sabittir (yeniden boyutlanma yok), remove ve null anahtar desteği yoktur.
// Gerçekte anahtar ve değer için de ayrı factory method'lar vardır: createKeySetIterator(), createValuesIterator().
public class AbstractHashedMap<K, V> extends AbstractMap<K, V> implements IterableMap<K, V> {

    protected static final int DEFAULT_CAPACITY = 16;

    @SuppressWarnings({ "unchecked", "rawtypes" }) // Java generic dizi yaratmaya izin vermez
    protected final HashEntry<K, V>[] data = (HashEntry<K, V>[]) new HashEntry[DEFAULT_CAPACITY];
    protected int size;
    private EntrySet entrySet;

    // Kullanıcı doğrudan yaratmaz, alt sınıflar içindir
    protected AbstractHashedMap() {
    }

    @Override
    public V put(K key, V value) {
        int hashCode = Objects.hashCode(key);
        int index = hashIndex(hashCode);
        for (HashEntry<K, V> entry = data[index]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && Objects.equals(entry.key, key)) {
                return entry.setValue(value);
            }
        }
        addMapping(index, hashCode, key, value);
        return null;
    }

    @Override
    public V get(Object key) {
        int hashCode = Objects.hashCode(key);
        for (HashEntry<K, V> entry = data[hashIndex(hashCode)]; entry != null; entry = entry.next) {
            if (entry.hashCode == hashCode && Objects.equals(entry.key, key)) {
                return entry.value;
            }
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }

    protected int hashIndex(int hashCode) {
        return hashCode & (data.length - 1);
    }

    // Yaratılan entry'yi kovanın başına koyar
    protected void addMapping(int index, int hashCode, K key, V value) {
        HashEntry<K, V> entry = createEntry(data[index], hashCode, key, value);
        addEntry(entry, index);
        size++;
    }

    // factory method (entry) -> iterator'lar bunun ürettiği entry'leri gezer
    protected HashEntry<K, V> createEntry(HashEntry<K, V> next, int hashCode, K key, V value) {
        return new HashEntry<>(next, hashCode, key, value);
    }

    // hook -> factory method değildir, yaratılan entry'yi yerleştirir
    protected void addEntry(HashEntry<K, V> entry, int index) {
        data[index] = entry;
    }

    // factory method (iterator) -> entrySet().iterator() buraya gelir
    // Boş map'te yeni nesne yaratmaz, paylaşılan boş iterator'ı döner (Null Object).
    protected Iterator<Map.Entry<K, V>> createEntrySetIterator() {
        if (isEmpty()) {
            return Collections.emptyIterator();
        }
        return new HashEntrySetIterator<>(data);
    }

    // factory method (iterator) -> Commons Collections'a özgü, entry nesnesi istemeden gezer
    // Sadeleştirme: gerçekte boş map'te EmptyMapIterator döner.
    @Override
    public MapIterator<K, V> mapIterator() {
        return new HashMapIterator<>(data);
    }

    // Set'in iterator'ını kendisi yaratmaz, map'in factory method'una bırakır.
    // AbstractMap'ten gelen keySet(), values(), containsValue() ve equals() de buradan geçer.
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        if (entrySet == null) {
            entrySet = new EntrySet();
        }
        return entrySet;
    }

    // Factory method'u kullanan iş mantığı
    @Override
    public int hashCode() {
        int total = 0;
        Iterator<Map.Entry<K, V>> iterator = createEntrySetIterator();
        while (iterator.hasNext()) {
            total += iterator.next().hashCode();
        }
        return total;
    }

    // Factory method'u kullanan iş mantığı
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("{");
        MapIterator<K, V> iterator = mapIterator();
        while (iterator.hasNext()) {
            K key = iterator.next();
            builder.append(key).append('=').append(iterator.getValue());
            if (iterator.hasNext()) {
                builder.append(", ");
            }
        }
        return builder.append('}').toString();
    }

    // org.apache.commons.collections4.map.AbstractHashedMap.EntrySet
    // Sadeleştirme: gerçekte static iç sınıftır ve map'i parent alanında tutar.
    private class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        @Override
        public Iterator<Map.Entry<K, V>> iterator() {
            return createEntrySetIterator();
        }

        @Override
        public int size() {
            return size;
        }
    }
}
