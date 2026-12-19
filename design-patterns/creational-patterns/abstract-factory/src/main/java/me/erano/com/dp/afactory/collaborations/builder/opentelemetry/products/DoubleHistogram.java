package me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products;

// AbstractProduct -> io.opentelemetry.api.metrics.DoubleHistogram
// Değerlerin dağılımını ölçer.
public interface DoubleHistogram {

    void record(double value);
}
