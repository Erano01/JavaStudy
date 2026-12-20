package me.erano.com.dp.fmethod.enums.guavacache.products;

// ConcreteProduct -> WeakEntry + son erişim zamanı (expireAfterAccess için)
public class WeakAccessEntry<K> extends WeakEntry<K> {

    private long accessTime;

    public WeakAccessEntry(K key, int hash, ReferenceEntry<K> next) {
        super(key, hash, next);
    }

    @Override
    public long getAccessTime() {
        return accessTime;
    }

    @Override
    public void setAccessTime(long time) {
        accessTime = time;
    }
}
