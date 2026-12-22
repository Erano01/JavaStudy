package me.erano.com.dp.fmethod.collaborations.objectpool.commonspool.products;

// ConcreteProduct (wrap) -> org.apache.commons.pool2.impl.DefaultPooledObject
public class DefaultPooledObject<T> implements PooledObject<T> {

    private final T object;
    private boolean allocated;
    private long borrowedCount;

    public DefaultPooledObject(T object) {
        this.object = object;
    }

    @Override
    public T getObject() {
        return object;
    }

    @Override
    public boolean allocate() {
        if (allocated) {
            return false;
        }
        allocated = true;
        borrowedCount++;
        return true;
    }

    @Override
    public boolean deallocate() {
        if (!allocated) {
            return false;
        }
        allocated = false;
        return true;
    }

    @Override
    public long getBorrowedCount() {
        return borrowedCount;
    }
}
