package me.erano.com.gof.list;

// Aggregate -> createIterator() bir factory method'dur, her liste kendi iterator'ını üretir
public interface AbstractList<T> {

    int count();

    void add(T item);

    Iterator<T> createIterator();
}
