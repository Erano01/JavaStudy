package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

// ConcreteProduct (createEntry) -> org.apache.commons.collections4.map.AbstractLinkedMap.LinkEntry
// Kovadaki listeye ek olarak bütün entry'leri ekleme sırasıyla çift yönlü listeye bağlar.
public class LinkEntry<K, V> extends HashEntry<K, V> {

    public LinkEntry<K, V> before;
    public LinkEntry<K, V> after;

    public LinkEntry(HashEntry<K, V> next, int hashCode, K key, V value) {
        super(next, hashCode, key, value);
    }
}
