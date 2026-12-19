package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.DoubleHistogramBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.LongCounterBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.NoopDoubleHistogramBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.NoopLongCounterBuilder;

// ConcreteFactory (no-op ailesi) -> io.opentelemetry.api.metrics.DefaultMeter
// Uygulamada OpenTelemetry SDK'sı kurulu değilse bu kullanılır, ölçüm yapan kod değişmeden çalışır.
public final class DefaultMeter implements Meter {

    public static final DefaultMeter INSTANCE = new DefaultMeter();

    private DefaultMeter() {
    }

    @Override
    public LongCounterBuilder counterBuilder(String name) {
        return NoopLongCounterBuilder.INSTANCE;
    }

    @Override
    public DoubleHistogramBuilder histogramBuilder(String name) {
        return NoopDoubleHistogramBuilder.INSTANCE;
    }
}
