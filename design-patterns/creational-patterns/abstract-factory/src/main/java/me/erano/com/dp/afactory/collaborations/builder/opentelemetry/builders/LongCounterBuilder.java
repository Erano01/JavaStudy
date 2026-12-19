package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.LongCounter;

// Factory'nin döndüğü AbstractProduct, aynı zamanda Builder -> io.opentelemetry.api.metrics.LongCounterBuilder
public interface LongCounterBuilder {

    LongCounterBuilder setDescription(String description);

    LongCounterBuilder setUnit(String unit);

    LongCounter build();
}
