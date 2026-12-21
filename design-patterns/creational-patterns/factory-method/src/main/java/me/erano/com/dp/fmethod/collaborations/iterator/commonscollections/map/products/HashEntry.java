package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.Map;

// Product (createEntry) -> org.apache.commons.collections4.map.AbstractHashedMap.HashEntry
// Aynı kovaya düşen entry'ler next ile tek yönlü liste oluşturur.
public class HashEntry<K, V> implements Map.Entry<K, V> {

    public HashEntry<K, V> next;
    public final int hashCode;
    public final K key;
    public V value;

    public HashEntry(HashEntry<K, V> next, int hashCode, K key, V value) {
        this.next = next;
        this.hashCode = hashCode;
        this.key = key;
        this.value = value;
    }

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public V getValue() {
        return value;
    }

    @Override
    public V setValue(V value) {
        V old = this.value;
        this.value = value;
        return old;
    }

    @Override
    public String toString() {
        return key + "=" + value;
    }
}
