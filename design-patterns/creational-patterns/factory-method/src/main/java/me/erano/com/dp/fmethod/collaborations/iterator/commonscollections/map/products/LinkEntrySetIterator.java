package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.Iterator;
import java.util.Map;

// ConcreteProduct (createEntrySetIterator) -> org.apache.commons.collections4.map.AbstractLinkedMap.EntrySetIterator
public class LinkEntrySetIterator<K, V> extends LinkIterator<K, V> implements Iterator<Map.Entry<K, V>> {

    public LinkEntrySetIterator(LinkEntry<K, V> header) {
        super(header);
    }

    @Override
    public Map.Entry<K, V> next() {
        return nextEntry();
    }
}
