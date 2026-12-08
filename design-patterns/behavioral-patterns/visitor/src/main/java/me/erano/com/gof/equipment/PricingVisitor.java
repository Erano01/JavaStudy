package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// ConcreteVisitor -> basit ekipmanda net fiyatı, composite ekipmanda indirimli fiyatı toplar
public class PricingVisitor extends EquipmentVisitor {

    private BigDecimal total = BigDecimal.ZERO;

    @Override
    public void visitFloppyDisk(FloppyDisk e) {
        total = total.add(e.netPrice());
    }

    @Override
    public void visitCard(Card e) {
        total = total.add(e.netPrice());
    }

    @Override
    public void visitChassis(Chassis e) {
        total = total.add(e.discountPrice());
    }

    @Override
    public void visitBus(Bus e) {
        total = total.add(e.discountPrice());
    }

    public BigDecimal getTotalPrice() {
        return total;
    }
}
