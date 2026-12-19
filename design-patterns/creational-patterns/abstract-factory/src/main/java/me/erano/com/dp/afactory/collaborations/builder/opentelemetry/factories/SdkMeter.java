package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.DoubleHistogramBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.LongCounterBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.SdkDoubleHistogramBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.SdkLongCounterBuilder;

// ConcreteFactory (SDK ailesi) -> io.opentelemetry.sdk.metrics.SdkMeter
// Builder'lara kendi listesini verir, build() ile yaratılan her ölçüm aracı bu listeye kaydolur.
// Client bu yüzden new SdkLongCounterBuilder() yazmaz, builder'ı factory'den ister.
public class SdkMeter implements Meter {

    private final List<Object> instruments = new ArrayList<>();

    @Override
    public LongCounterBuilder counterBuilder(String name) {
        return new SdkLongCounterBuilder(name, instruments);
    }

    @Override
    public DoubleHistogramBuilder histogramBuilder(String name) {
        return new SdkDoubleHistogramBuilder(name, instruments);
    }

    // Gerçekte ölçümleri MetricReader toplar ve Prometheus gibi bir sisteme gönderir.
    public void printMetrics() {
        instruments.forEach(System.out::println);
    }
}
