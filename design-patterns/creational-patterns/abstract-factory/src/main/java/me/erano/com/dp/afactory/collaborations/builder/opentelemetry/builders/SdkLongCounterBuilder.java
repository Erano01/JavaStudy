package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.builders;

import java.util.List;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.LongCounter;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.SdkLongCounter;

// ConcreteBuilder (SDK ailesi)
public class SdkLongCounterBuilder implements LongCounterBuilder {

    private final String name;
    private final List<Object> instruments;
    private String description = "";
    private String unit = "";

    public SdkLongCounterBuilder(String name, List<Object> instruments) {
        this.name = name;
        this.instruments = instruments;
    }

    @Override
    public LongCounterBuilder setDescription(String description) {
        this.description = description;
        return this;
    }

    @Override
    public LongCounterBuilder setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    @Override
    public LongCounter build() {
        LongCounter instrument = new SdkLongCounter(name, description, unit);
        instruments.add(instrument);
        return instrument;
    }
}
