package me.erano.com.gof.list;

// ConcreteIterator -> sondan başa
public class ReverseListIterator<T> implements Iterator<T> {

    private final List<T> list;
    private int current;

    public ReverseListIterator(List<T> list) {
        this.list = list;
        this.current = list.count() - 1;
    }

    @Override
    public void first() {
        current = list.count() - 1;
    }

    @Override
    public void next() {
        current--;
    }

    @Override
    public boolean isDone() {
        return current < 0;
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new IteratorOutOfBoundsException();
        }
        return list.get(current);
    }
}
