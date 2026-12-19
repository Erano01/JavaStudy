package me.erano.com.dp.afactory.collaborations.strategy.swing.creators;

import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.UIDefaults;
import me.erano.com.dp.afactory.collaborations.strategy.swing.products.MetalButtonBorder;

// ConcreteStrategy -> border paylaşılabildiği için LazyValue
public class MetalButtonBorderValue implements UIDefaults.LazyValue {

    @Override
    public Object createValue(UIDefaults table) {
        return new MetalButtonBorder();
    }
}
