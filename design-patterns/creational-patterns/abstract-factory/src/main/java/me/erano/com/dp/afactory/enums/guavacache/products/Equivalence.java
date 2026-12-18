package me.erano.com.dp.afactory.enums.guavacache.products;

// AbstractProduct -> com.google.common.base.Equivalence
// Cache'in iki değeri nasıl karşılaştıracağını belirler.
public interface Equivalence {

    boolean equivalent(Object a, Object b);
}
