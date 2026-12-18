package me.erano.com.dp.afactory.enums.guavacache.products;

import java.lang.ref.WeakReference;

// ConcreteProduct (WEAK ailesi) -> LocalCache.WeakValueReference
// Değere başka kimse güçlü referans tutmuyorsa toplanabilir.
// get() metodu WeakReference'tan gelir.
public class WeakValueReference<V> extends WeakReference<V> implements ValueReference<V> {

    public WeakValueReference(V referent) {
        super(referent);
    }
}
