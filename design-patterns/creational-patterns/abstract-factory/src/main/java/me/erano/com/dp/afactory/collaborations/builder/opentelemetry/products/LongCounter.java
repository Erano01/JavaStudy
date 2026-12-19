package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// AbstractProduct -> io.opentelemetry.api.metrics.LongCounter
// Sadece artan sayaç.
public interface LongCounter {

    void add(long value);
}
