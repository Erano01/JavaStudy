package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.Iterator;
import java.util.Map;

// ConcreteProduct (createEntrySetIterator) -> org.apache.commons.collections4.map.AbstractHashedMap.EntrySetIterator
public class HashEntrySetIterator<K, V> extends HashIterator<K, V> implements Iterator<Map.Entry<K, V>> {

    public HashEntrySetIterator(HashEntry<K, V>[] data) {
        super(data);
    }

    @Override
    public Map.Entry<K, V> next() {
        return nextEntry();
    }
}
