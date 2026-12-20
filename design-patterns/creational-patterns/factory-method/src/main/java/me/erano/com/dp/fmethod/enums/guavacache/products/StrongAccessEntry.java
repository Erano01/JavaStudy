package me.erano.com.dp.fmethod.enums.guavacache.products;

// ConcreteProduct -> StrongEntry + son erişim zamanı (expireAfterAccess için)
public class StrongAccessEntry<K> extends StrongEntry<K> {

    private long accessTime;

    public StrongAccessEntry(K key, int hash, ReferenceEntry<K> next) {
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
