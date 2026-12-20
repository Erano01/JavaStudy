package me.erano.com.dp.fmethod.enums.guavacache.products;

// ConcreteProduct -> key'i normal referansla tutar
public class StrongEntry<K> implements ReferenceEntry<K> {

    private final K key;
    private final int hash;
    private final ReferenceEntry<K> next;

    public StrongEntry(K key, int hash, ReferenceEntry<K> next) {
        this.key = key;
        this.hash = hash;
        this.next = next;
    }

    @Override
    public K getKey() {
        return key;
    }

    @Override
    public int getHash() {
        return hash;
    }

    @Override
    public ReferenceEntry<K> getNext() {
        return next;
    }
}
