package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.HashEntry;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.LinkEntry;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.LinkEntrySetIterator;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.LinkMapIterator;
import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.OrderedMapIterator;

// ConcreteCreator -> org.apache.commons.collections4.map.AbstractLinkedMap
// Hash tablosunu olduğu gibi kullanır, ekleme sırasını korumak için üç factory method'u birlikte override eder:
// entry'ler LinkEntry olur, iterator'lar da onların bağlarını izler. Paralel iki aile: HashXxx ve LinkXxx.
// Bir entry ile ona uymayan bir iterator birlikte kullanılamaz, bu yüzden hepsi aynı sınıfta değişir.
public abstract class AbstractLinkedMap<K, V> extends AbstractHashedMap<K, V> {

    // Sadeleştirme: gerçekte init() içinde createEntry(null, -1, null, null) ile yaratılır
    protected final LinkEntry<K, V> header = new LinkEntry<>(null, -1, null, null);

    protected AbstractLinkedMap() {
        header.before = header;
        header.after = header;
    }

    // factory method (entry) -> dönüş tipi daraltılmıştır (covariant return)
    @Override
    protected LinkEntry<K, V> createEntry(HashEntry<K, V> next, int hashCode, K key, V value) {
        return new LinkEntry<>(next, hashCode, key, value);
    }

    // hook -> yeni entry'yi listenin sonuna (header'ın önüne) bağlar, sonra kovaya koyar
    @Override
    protected void addEntry(HashEntry<K, V> entry, int index) {
        LinkEntry<K, V> link = (LinkEntry<K, V>) entry;
        link.after = header;
        link.before = header.before;
        header.before.after = link;
        header.before = link;
        super.addEntry(entry, index);
    }

    // factory method (iterator)
    @Override
    protected Iterator<Map.Entry<K, V>> createEntrySetIterator() {
        if (isEmpty()) {
            return Collections.emptyIterator();
        }
        return new LinkEntrySetIterator<>(header);
    }

    // factory method (iterator) -> dönüş tipi OrderedMapIterator'a daraltılmıştır
    @Override
    public OrderedMapIterator<K, V> mapIterator() {
        return new LinkMapIterator<>(header);
    }

    public K firstKey() {
        if (isEmpty()) {
            throw new NoSuchElementException("Map is empty");
        }
        return header.after.key;
    }

    public K lastKey() {
        if (isEmpty()) {
            throw new NoSuchElementException("Map is empty");
        }
        return header.before.key;
    }
}
