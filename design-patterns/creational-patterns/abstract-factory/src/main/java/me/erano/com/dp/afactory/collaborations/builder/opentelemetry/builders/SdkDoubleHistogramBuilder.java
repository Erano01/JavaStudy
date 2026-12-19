package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import java.util.List;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.DoubleHistogram;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.SdkDoubleHistogram;

// ConcreteBuilder (SDK ailesi)
public class SdkDoubleHistogramBuilder implements DoubleHistogramBuilder {

    private final String name;
    private final List<Object> instruments;
    private String description = "";
    private String unit = "";

    public SdkDoubleHistogramBuilder(String name, List<Object> instruments) {
        this.name = name;
        this.instruments = instruments;
    }

    @Override
    public DoubleHistogramBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    @Override
    public DoubleHistogramBuilder setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    @Override
    public DoubleHistogram build() {
        DoubleHistogram instrument = new SdkDoubleHistogram(name, description, unit);
        instruments.add(instrument);
        return instrument;
    }
}
