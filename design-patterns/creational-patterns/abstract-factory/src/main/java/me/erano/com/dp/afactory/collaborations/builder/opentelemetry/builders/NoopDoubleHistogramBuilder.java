package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.DoubleHistogram;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.NoopDoubleHistogram;

// ConcreteBuilder (no-op ailesi) -> verilenleri saklamaz, bu yüzden tek örneği paylaşılabilir.
public final class NoopDoubleHistogramBuilder implements DoubleHistogramBuilder {

    public static final NoopDoubleHistogramBuilder INSTANCE = new NoopDoubleHistogramBuilder();

    private NoopDoubleHistogramBuilder() {
    }

    @Override
    public DoubleHistogramBuilder setDescription(String description) {
        return this;
    }

    @Override
    public DoubleHistogramBuilder setUnit(String unit) {
        return this;
    }

    @Override
    public DoubleHistogram build() {
        return NoopDoubleHistogram.INSTANCE;
    }
}
