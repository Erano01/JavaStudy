package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// Leaf
public class Card extends Equipment {

    private final int power;
    private final BigDecimal netPrice;
    private final BigDecimal discountPrice;

    public Card(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name);
        this.power = power;
        this.netPrice = netPrice;
        this.discountPrice = discountPrice;
    }

    @Override
    public int power() {
        return power;
    }

    @Override
    public BigDecimal netPrice() {
        return netPrice;
    }

    @Override
    public BigDecimal discountPrice() {
        return discountPrice;
    }
}
