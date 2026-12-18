package me.erano.com.dp.afactory.enums.guavacache.products;

// ConcreteProduct (STRONG ailesi) -> LocalCache.StrongValueReference
public class StrongValueReference<V> implements ValueReference<V> {

    private final V referent;

    public StrongValueReference(V referent) {
        this.referent = referent;
    }

    @Override
    public V get() {
        return referent;
    }
}
