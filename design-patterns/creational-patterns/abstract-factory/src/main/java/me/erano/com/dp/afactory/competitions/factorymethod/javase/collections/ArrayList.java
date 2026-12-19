package me.erano.com.dp.afactory.competitions.factorymethod.javase.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

// ConcreteCreator -> java.util.ArrayList
public class ArrayList<E> extends AbstractCollection<E> {

    private Object[] elements = new Object[2];
    private int size;

    public void add(E element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, size * 2);
        }
        elements[size++] = element;
    }

    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }

    // ConcreteProduct: index ile ilerler.
    // Listenin iç yapısını bilmek zorundadır, bu yüzden dışarıdaki bir factory'ye taşınması anlamsızdır.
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
