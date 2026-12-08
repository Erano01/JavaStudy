package me.erano.com.gof.list;

// Iterator
public interface Iterator<T> {

    void first();

    void next();

    boolean isDone();

    T currentItem();
}
