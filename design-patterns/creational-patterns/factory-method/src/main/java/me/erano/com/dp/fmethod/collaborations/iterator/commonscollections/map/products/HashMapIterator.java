package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

// ConcreteProduct (mapIterator) -> org.apache.commons.collections4.map.AbstractHashedMap.HashMapIterator
public class HashMapIterator<K, V> extends HashIterator<K, V> implements MapIterator<K, V> {

    public HashMapIterator(HashEntry<K, V>[] data) {
        super(data);
    }

    @Override
    public K next() {
        return nextEntry().getKey();
    }

    @Override
    public K getKey() {
        return current().getKey();
    }

    @Override
    public V getValue() {
        return current().getValue();
    }

    private HashEntry<K, V> current() {
        HashEntry<K, V> current = currentEntry();
        if (current == null) {
            throw new IllegalStateException("next() must be called before getKey()/getValue()");
        }
        return current;
    }
}
