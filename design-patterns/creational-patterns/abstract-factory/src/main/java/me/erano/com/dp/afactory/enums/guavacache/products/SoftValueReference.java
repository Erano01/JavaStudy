package me.erano.com.dp.afactory.enums.guavacache.products;

import java.lang.ref.SoftReference;

// ConcreteProduct (SOFT ailesi) -> LocalCache.SoftValueReference
// Değer, bellek azaldığında toplanabilir.
// get() metodu SoftReference'tan gelir.
public class SoftValueReference<V> extends SoftReference<V> implements ValueReference<V> {

    public SoftValueReference(V referent) {
        super(referent);
    }
}
