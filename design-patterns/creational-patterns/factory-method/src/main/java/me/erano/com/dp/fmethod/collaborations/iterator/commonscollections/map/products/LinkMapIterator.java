package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

// ConcreteProduct (mapIterator) -> org.apache.commons.collections4.map.AbstractLinkedMap.LinkMapIterator
public class LinkMapIterator<K, V> extends LinkIterator<K, V> implements OrderedMapIterator<K, V> {

    public LinkMapIterator(LinkEntry<K, V> header) {
        super(header);
    }

    @Override
    public K next() {
        return nextEntry().getKey();
    }

    @Override
    public K previous() {
        return previousEntry().getKey();
    }

    @Override
    public K getKey() {
        return current().getKey();
    }

    @Override
    public V getValue() {
        return current().getValue();
    }

    private LinkEntry<K, V> current() {
        LinkEntry<K, V> current = currentEntry();
        if (current == null) {
            throw new IllegalStateException("next() must be called before getKey()/getValue()");
        }
        return current;
    }
}
