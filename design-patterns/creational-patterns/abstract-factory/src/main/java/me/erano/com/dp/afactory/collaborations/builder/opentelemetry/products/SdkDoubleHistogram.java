package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// ConcreteProduct (SDK ailesi)
public class SdkDoubleHistogram implements DoubleHistogram {

    private final String name;
    private final String description;
    private final String unit;
    private long count;
    private double sum;

    public SdkDoubleHistogram(String name, String description, String unit) {
        this.name = name;
        this.description = description;
        this.unit = unit;
    }

    @Override
    public void record(double value) {
        count++;
        sum += value;
    }

    @Override
    public String toString() {
        return name + " (" + description + ") count=" + count + " sum=" + sum + " " + unit;
    }
}
