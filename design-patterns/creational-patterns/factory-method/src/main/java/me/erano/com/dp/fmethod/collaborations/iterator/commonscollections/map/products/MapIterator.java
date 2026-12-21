package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.Iterator;

// Product (mapIterator) -> org.apache.commons.collections4.MapIterator
// Map.Entry nesnesi istemeden anahtarı ve değeri verir: next() anahtarı döner, getValue() o anahtarın değerini.
// Sadeleştirme: gerçekte setValue() de vardır.
public interface MapIterator<K, V> extends Iterator<K> {

    K getKey();

    V getValue();
}
