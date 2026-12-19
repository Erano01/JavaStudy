package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.DoubleHistogramBuilder;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders.LongCounterBuilder;

// AbstractFactory -> io.opentelemetry.api.metrics.Meter
// Product'ı değil, onu kuracak builder'ı döner: ad zorunlu, açıklama ve birim isteğe bağlıdır.
// Builder olmasaydı her seçenek kombinasyonu için ayrı bir metot gerekirdi.
public interface Meter {

    LongCounterBuilder counterBuilder(String name);

    DoubleHistogramBuilder histogramBuilder(String name);
}
