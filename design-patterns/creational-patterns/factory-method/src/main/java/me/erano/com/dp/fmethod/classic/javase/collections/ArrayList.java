package me.erano.com.dp.fmethod.classic.javase.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;

// ConcreteCreator -> java.util.ArrayList
public class ArrayList<E> implements Collection<E> {

    private Object[] elements = new Object[2];
    private int size;

    @Override
    public boolean add(E element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, size * 2);
        }
        elements[size++] = element;
        return true;
    }

    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }

    // Varsayılanı değiştirir: diziyi doğrudan gezer ve eleman sayısını bilir
    // Gerçekte kendi ArrayListSpliterator sınıfını döner.
    @Override
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(elements, 0, size, Spliterator.ORDERED);
    }

    // ConcreteProduct: index ile ilerler
    private class Itr implements Iterator<E> {

        private int cursor;

        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        @SuppressWarnings("unchecked")
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return (E) elements[cursor++];
        }
    }
}
