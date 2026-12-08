package me.erano.com.gof.list;

import java.util.ArrayList;

// ConcreteAggregate
public class List<T> implements AbstractList<T> {

    private final java.util.List<T> items = new ArrayList<>();

    @Override
    public int count() {
        return items.size();
    }

    public T get(int index) {
        return items.get(index);
    }

    @Override
    public void add(T item) {
        items.add(item);
    }

    @Override
    public Iterator<T> createIterator() {
        return new ListIterator<>(this);
    }
}
