package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.LongCounter;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.NoopLongCounter;

// ConcreteBuilder (no-op ailesi) -> verilenleri saklamaz, bu yüzden tek örneği paylaşılabilir.
public final class NoopLongCounterBuilder implements LongCounterBuilder {

    public static final NoopLongCounterBuilder INSTANCE = new NoopLongCounterBuilder();

    private NoopLongCounterBuilder() {
    }

    @Override
    public LongCounterBuilder setDescription(String description) {
        return this;
    }

    @Override
    public LongCounterBuilder setUnit(String unit) {
        return this;
    }

    @Override
    public LongCounter build() {
        return NoopLongCounter.INSTANCE;
    }
}
