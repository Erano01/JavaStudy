package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// ConcreteProduct (SDK ailesi)
public class SdkLongCounter implements LongCounter {

    private final String name;
    private final String description;
    private final String unit;
    private long sum;

    public SdkLongCounter(String name, String description, String unit) {
        this.name = name;
        this.description = description;
        this.unit = unit;
    }

    @Override
    public void add(long value) {
        sum += value;
    }

    @Override
    public String toString() {
        return name + " (" + description + ") sum=" + sum + " " + unit;
    }
}
