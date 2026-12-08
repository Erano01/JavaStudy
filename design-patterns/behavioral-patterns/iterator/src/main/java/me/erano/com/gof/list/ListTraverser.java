package me.erano.com.gof.list;

// Internal iterator -> döngüyü client değil iterator yönetir
public abstract class ListTraverser<T> {

    private final Iterator<T> iterator;

    protected ListTraverser(List<T> list) {
        this.iterator = new ListIterator<>(list);
    }

    // Son işlenen elemanın sonucunu döndürür, processItem() false dönerse dolaşma erken biter
    public boolean traverse() {
        boolean result = false;
        for (iterator.first(); !iterator.isDone(); iterator.next()) {
            result = processItem(iterator.currentItem());
            if (!result) {
                break;
            }
        }
        return result;
    }

    protected abstract boolean processItem(T item);
}
