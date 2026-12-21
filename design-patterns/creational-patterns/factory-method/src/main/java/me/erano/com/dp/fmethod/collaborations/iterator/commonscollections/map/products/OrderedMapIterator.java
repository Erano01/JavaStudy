package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

// Product (mapIterator, daraltılmış) -> org.apache.commons.collections4.OrderedMapIterator
// Sıralı map'ler geriye de gidebilir.
public interface OrderedMapIterator<K, V> extends MapIterator<K, V> {

    boolean hasPrevious();

    K previous();
}
