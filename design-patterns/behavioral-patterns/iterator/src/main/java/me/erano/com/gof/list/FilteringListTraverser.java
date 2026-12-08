package me.erano.com.gof.list;

// Internal iterator -> döngüyü client değil iterator yönetir, yalnızca testi geçen elemanları işler
public abstract class FilteringListTraverser<T> {

    private final Iterator<T> iterator;

    protected FilteringListTraverser(List<T> list) {
        this.iterator = new ListIterator<>(list);
    }

    // Son işlenen elemanın sonucunu döndürür, processItem() false dönerse dolaşma erken biter
    public boolean traverse() {
        boolean result = false;
        for (iterator.first(); !iterator.isDone(); iterator.next()) {
            if (testItem(iterator.currentItem())) {
                result = processItem(iterator.currentItem());
                if (!result) {
                    break;
                }
            }
        }
        return result;
    }

    protected abstract boolean processItem(T item);

    protected abstract boolean testItem(T item);
}
