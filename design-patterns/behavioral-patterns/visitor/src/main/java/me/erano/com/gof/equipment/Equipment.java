package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// Element
public abstract class Equipment {

    private final String name;
    private final int power; // watt
    private final BigDecimal netPrice;
    private final BigDecimal discountPrice;

    protected Equipment(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        this.name = name;
        this.power = power;
        this.netPrice = netPrice;
        this.discountPrice = discountPrice;
    }

    public String getName() {
        return name;
    }

    public int power() {
        return power;
    }

    public BigDecimal netPrice() {
        return netPrice;
    }

    public BigDecimal discountPrice() {
        return discountPrice;
    }

    public abstract void accept(EquipmentVisitor visitor);
}
