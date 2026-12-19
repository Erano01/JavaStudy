package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.DoubleHistogram;

// Factory'nin döndüğü AbstractProduct, aynı zamanda Builder -> io.opentelemetry.api.metrics.DoubleHistogramBuilder
public interface DoubleHistogramBuilder {

    DoubleHistogramBuilder setDescription(String description);

    DoubleHistogramBuilder setUnit(String unit);

    DoubleHistogram build();
}
