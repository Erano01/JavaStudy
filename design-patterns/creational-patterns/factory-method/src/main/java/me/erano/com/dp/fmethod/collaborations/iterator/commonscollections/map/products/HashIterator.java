package me.erano.com.dp.fmethod.collaborations.iterator.commonscollections.map.products;

import java.util.NoSuchElementException;

// Hash ailesinin ortak gezinme mantığı -> org.apache.commons.collections4.map.AbstractHashedMap.HashIterator
// Kovaları dizinin sonundan başına doğru gezer, sıra hash değerine bağlıdır: ekleme sırası korunmaz.
// Sadeleştirme: gerçekte map'in kendisini (parent) alır ve alanlarına doğrudan erişir, çünkü map'in iç sınıfıdır.
// remove() ve aynı anda değişikliği yakalayan modCount kontrolü yoktur.
public abstract class HashIterator<K, V> {

    private final HashEntry<K, V>[] data;
    private int hashIndex;
    private HashEntry<K, V> last;
    private HashEntry<K, V> next;

    protected HashIterator(HashEntry<K, V>[] data) {
        this.data = data;
        int i = data.length;
        HashEntry<K, V> n = null;
        while (i > 0 && n == null) {
            n = data[--i];
        }
        next = n;
        hashIndex = i;
    }

    public boolean hasNext() {
        return next != null;
    }

    protected HashEntry<K, V> nextEntry() {
        HashEntry<K, V> newCurrent = next;
        if (newCurrent == null) {
            throw new NoSuchElementException("No next() entry in the iteration");
        }
        HashEntry<K, V> n = newCurrent.next;
        int i = hashIndex;
        while (n == null && i > 0) {
            n = data[--i];
        }
        next = n;
        hashIndex = i;
        last = newCurrent;
        return newCurrent;
    }

    protected HashEntry<K, V> currentEntry() {
        return last;
    }
}
