package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// ConcreteProduct (no-op ailesi)
public final class NoopLongCounter implements LongCounter {

    public static final NoopLongCounter INSTANCE = new NoopLongCounter();

    private NoopLongCounter() {
    }

    @Override
    public void add(long value) {
        // Bilerek boş.
    }
}
