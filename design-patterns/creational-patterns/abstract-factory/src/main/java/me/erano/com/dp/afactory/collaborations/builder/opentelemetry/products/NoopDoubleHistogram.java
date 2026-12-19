package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// ConcreteProduct (no-op ailesi)
public final class NoopDoubleHistogram implements DoubleHistogram {

    public static final NoopDoubleHistogram INSTANCE = new NoopDoubleHistogram();

    private NoopDoubleHistogram() {
    }

    @Override
    public void record(double value) {
        // Bilerek boş.
    }
}
