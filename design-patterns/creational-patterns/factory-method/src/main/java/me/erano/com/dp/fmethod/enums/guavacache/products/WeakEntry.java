package me.erano.com.dp.fmethod.enums.guavacache.products;

import java.lang.ref.WeakReference;

// ConcreteProduct -> key başka yerde kullanılmıyorsa garbage collector onu toplayabilir
public class WeakEntry<K> extends WeakReference<K> implements ReferenceEntry<K> {

    private final int hash;
    private final ReferenceEntry<K> next;

    public WeakEntry(K key, int hash, ReferenceEntry<K> next) {
        super(key);
        this.hash = hash;
        this.next = next;
    }

    @Override
    public K getKey() {
        return get();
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
