package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.NoSuchElementException;

// Link ailesinin ortak gezinme mantığı -> org.apache.commons.collections4.map.AbstractLinkedMap.LinkIterator
// Kovalara hiç bakmaz, header'dan başlayıp after bağlarını izler: ekleme sırası korunur, geriye de gidilebilir.
// header boş bir nöbetçi (sentinel) entry'dir: listenin hem başı hem sonudur.
// Sadeleştirme: gerçekte parent'ı alır. remove(), reset() ve modCount kontrolü yoktur.
public abstract class LinkIterator<K, V> {

    private final LinkEntry<K, V> header;
    private LinkEntry<K, V> last;
    private LinkEntry<K, V> next;

    protected LinkIterator(LinkEntry<K, V> header) {
        this.header = header;
        this.next = header.after;
    }

    public boolean hasNext() {
        return next != header;
    }

    public boolean hasPrevious() {
        return next.before != header;
    }

    protected LinkEntry<K, V> nextEntry() {
        if (next == header) {
            throw new NoSuchElementException("No next() entry in the iteration");
        }
        last = next;
        next = next.after;
        return last;
    }

    protected LinkEntry<K, V> previousEntry() {
        LinkEntry<K, V> previous = next.before;
        if (previous == header) {
            throw new NoSuchElementException("No previous() entry in the iteration");
        }
        next = previous;
        last = previous;
        return last;
    }

    protected LinkEntry<K, V> currentEntry() {
        return last;
    }
}
