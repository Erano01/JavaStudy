package me.erano.com.dp.afactory.collaborations.builder.opentelemetry;

import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.factories.Meter;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.DoubleHistogram;
import me.erano.com.dp.afactory.collaborations.builder.opentelemetry.products.LongCounter;

// Client -> ölçümlerin gerçekten toplanıp toplanmadığını bilmez.
public class CheckoutService {

    private final LongCounter orders;
    private final DoubleHistogram orderAmount;

    public CheckoutService(Meter meter) {
        this.orders = meter.counterBuilder("orders")
                .setDescription("Sipariş sayısı")
                .setUnit("{order}")
                .build();
        this.orderAmount = meter.histogramBuilder("order.amount")
                .setDescription("Sipariş tutarı")
                .setUnit("TRY")
                .build();
    }

    public void checkout(double amount) {
        orders.add(1);
        orderAmount.record(amount);
    }
}
