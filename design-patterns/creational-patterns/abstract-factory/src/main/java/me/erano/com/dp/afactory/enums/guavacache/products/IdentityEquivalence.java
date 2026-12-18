package me.erano.com.dp.afactory.enums.guavacache.products;

// ConcreteProduct -> Guava'daki Equivalence.identity()
// State tutmadığı için tek örneği paylaşılır.
public final class IdentityEquivalence implements Equivalence {

    public static final IdentityEquivalence INSTANCE = new IdentityEquivalence();

    private IdentityEquivalence() {
    }

    @Override
    public boolean equivalent(Object a, Object b) {
        return a == b;
    }
}
