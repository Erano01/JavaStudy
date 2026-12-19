package me.erano.com.dp.afactory.competitions.factorymethod.javase.collections;

import java.util.Iterator;

// Creator -> java.util.AbstractCollection
// contains() ve toString() burada bir kez yazılır, hangi iterator'la gezileceğini alt sınıf belirler.
//
// Neden Abstract Factory değil: tek product var (Iterator). Onunla uyumlu olması gereken ikinci bir
// product olmadığı için ayrı bir factory hiyerarşisi gereksizdir, koleksiyonun kendi metodu yeter.
public abstract class AbstractCollection<E> implements Iterable<E> {

    // Factory Method. Her çağrıda yeni nesne döner: aynı liste iç içe iki döngüde gezilebilir.
    @Override
    public abstract Iterator<E> iterator();

    public boolean contains(Object searched) {
        for (E element : this) {
            if (element.equals(searched)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (Iterator<E> iterator = iterator(); iterator.hasNext();) {
            text.append(iterator.next()).append(iterator.hasNext() ? ", " : "");
        }
        return text.append("]").toString();
    }
}
