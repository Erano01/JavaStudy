package me.erano.com.dp.fmethod.enums.guavacache;

import me.erano.com.dp.fmethod.enums.guavacache.creators.EntryFactory;
import me.erano.com.dp.fmethod.enums.guavacache.products.ReferenceEntry;

// Client -> com.google.common.cache.LocalCache.Segment
// Sadeleştirme: tek bucket vardır, kilit ve value yoktur, saat yerine sayaç kullanılır.
public class Segment<K> {

    private final EntryFactory entryFactory;
    private final boolean weakKeys;
    private final boolean recordsAccess;
    private ReferenceEntry<K> first;
    private long clock;

    public Segment(boolean weakKeys, boolean recordsAccess) {
        this.weakKeys = weakKeys;
        this.recordsAccess = recordsAccess;
        this.entryFactory = EntryFactory.getFactory(weakKeys, recordsAccess);
    }

    // Yeni kayıt zincirin başına eklenir
    public void put(K key) {
        ReferenceEntry<K> entry = find(key);
        if (entry == null) {
            entry = entryFactory.newEntry(key, key.hashCode(), first);
            first = entry;
        }
        recordAccess(entry);
    }

    public boolean contains(K key) {
        ReferenceEntry<K> entry = find(key);
        if (entry == null) {
            return false;
        }
        recordAccess(entry);
        return true;
    }

    // next alanı final olduğu için zincirin ortasından kayıt çıkarılamaz:
    // silinenden önceki kayıtlar kopyalanır, sonrakiler aynen kullanılır.
    public void remove(K key) {
        ReferenceEntry<K> removed = find(key);
        if (removed == null) {
            return;
        }
        ReferenceEntry<K> newFirst = removed.getNext();
        for (ReferenceEntry<K> entry = first; entry != removed; entry = entry.getNext()) {
            K entryKey = entry.getKey();
            if (entryKey != null) { // weak key toplanmış olabilir
                newFirst = entryFactory.copyEntry(entry, newFirst, entryKey);
            }
        }
        first = newFirst;
    }

    // Weak key'ler == ile, strong key'ler equals() ile karşılaştırılır
    private ReferenceEntry<K> find(K key) {
        for (ReferenceEntry<K> entry = first; entry != null; entry = entry.getNext()) {
            if (weakKeys ? entry.getKey() == key : key.equals(entry.getKey())) {
                return entry;
            }
        }
        return null;
    }

    private void recordAccess(ReferenceEntry<K> entry) {
        if (recordsAccess) {
            entry.setAccessTime(++clock);
        }
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder(entryFactory + ":");
        for (ReferenceEntry<K> entry = first; entry != null; entry = entry.getNext()) {
            text.append(" ").append(entry.getClass().getSimpleName()).append("(").append(entry.getKey());
            if (recordsAccess) {
                text.append(", accessTime=").append(entry.getAccessTime());
            }
            text.append(")");
        }
        return text.toString();
    }
}
