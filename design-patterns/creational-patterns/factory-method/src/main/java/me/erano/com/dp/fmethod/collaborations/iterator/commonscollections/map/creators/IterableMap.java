package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.creators;

import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products.MapIterator;

// org.apache.commons.collections4.IterableMap (mapIterator() gerçekte üst arayüzü IterableGet'tedir)
public interface IterableMap<K, V> extends Map<K, V> {

    MapIterator<K, V> mapIterator();
}
