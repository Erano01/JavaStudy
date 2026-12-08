package me.erano.com.gof.equipment;

import java.math.BigDecimal;

// ConcreteElement (yaprak)
public class Card extends Equipment {

    public Card(String name, int power, BigDecimal netPrice, BigDecimal discountPrice) {
        super(name, power, netPrice, discountPrice);
    }

    @Override
    public void accept(EquipmentVisitor visitor) {
        visitor.visitCard(this);
    }
}
