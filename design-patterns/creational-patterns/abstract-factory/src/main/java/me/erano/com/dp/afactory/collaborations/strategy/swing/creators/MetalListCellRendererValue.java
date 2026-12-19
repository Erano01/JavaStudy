package me.erano.com.dp.afactory.collaborations.strategy.swing.creators;

import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.UIDefaults;
import me.erano.com.dp.afactory.collaborations.strategy.swing.products.MetalListCellRenderer;

// ConcreteStrategy -> renderer state tuttuğu için ActiveValue
public class MetalListCellRendererValue implements UIDefaults.ActiveValue {

    @Override
    public Object createValue(UIDefaults table) {
        return new MetalListCellRenderer();
    }
}
