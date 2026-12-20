package me.erano.com.dp.fmethod.classic.javase.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;

// ConcreteCreator -> java.util.LinkedList
// Sadeleştirme: spliterator()'ın varsayılanını kullanır, gerçekte o da override eder.
public class LinkedList<E> implements Collection<E> {

    private static class Node<E> {
        private final E item;
        private Node<E> next;

        Node(E item) {
            this.item = item;
        }
    }

    private Node<E> first;
    private Node<E> last;

    @Override
    public boolean add(E element) {
        Node<E> node = new Node<>(element);
        if (last == null) {
            first = node;
        } else {
            last.next = node;
        }
        last = node;
        return true;
    }

    @Override
    public Iterator<E> iterator() {
        return new ListItr();
    }

    // ConcreteProduct: düğümden düğüme ilerler
    private class ListItr implements Iterator<E> {

        private Node<E> next = first;

        @Override
        public boolean hasNext() {
            return next != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E item = next.item;
            next = next.next;
            return item;
        }
    }
}
