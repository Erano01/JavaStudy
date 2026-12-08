package me.erano.com.gof.list;

// ConcreteIterator -> index yerine düğüm tutar, ama client aynı Iterator arayüzünü görür
public class SkipListIterator<T extends Comparable<T>> implements Iterator<T> {

    private final SkipList<T> list;
    private SkipList.Node<T> current;

    public SkipListIterator(SkipList<T> list) {
        this.list = list;
        this.current = list.firstNode();
    }

    @Override
    public void first() {
        current = list.firstNode();
    }

    @Override
    public void next() {
        if (current != null) {
            current = current.next.get(0);
        }
    }

    @Override
    public boolean isDone() {
        return current == null;
    }

    @Override
    public T currentItem() {
        if (isDone()) {
            throw new IteratorOutOfBoundsException();
        }
        return current.item;
    }
}
