package me.erano.com.gof.list;

// ConcreteIterator -> baştan sona
public class ListIterator<T> implements Iterator<T> {

    private final List<T> list;
    private int current;

    public ListIterator(List<T> list) {
        this.list = list;
        this.current = 0;
    }

    @Override
    public void first() {
        current = 0;
    }

    @Override
    public void next() {
        current++;
    }

    @Override
    public boolean isDone() {
        return current >= list.count();
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new IteratorOutOfBoundsException();
        }
        return list.get(current);
    }
}
