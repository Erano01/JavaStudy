package me.erano.com.dp.afactory.enums.guavacache.products;

// ConcreteProduct -> Guava'daki Equivalence.equals()
// State tutmadığı için tek örneği paylaşılır.
public final class EqualsEquivalence implements Equivalence {

    public static final EqualsEquivalence INSTANCE = new EqualsEquivalence();

    private EqualsEquivalence() {
    }

    @Override
    public boolean equivalent(Object a, Object b) {
        return a.equals(b);
    }
}
