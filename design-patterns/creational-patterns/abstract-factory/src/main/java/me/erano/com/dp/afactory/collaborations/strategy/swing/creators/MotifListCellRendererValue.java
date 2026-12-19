package me.erano.com.dp.afactory.collaborations.strategy.swing.creators;

import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.UIDefaults;
import me.erano.com.dp.afactory.collaborations.strategy.swing.products.MotifListCellRenderer;

// ConcreteStrategy -> renderer state tuttuğu için ActiveValue
public class MotifListCellRendererValue implements UIDefaults.ActiveValue {

    @Override
    public Object createValue(UIDefaults table) {
        return new MotifListCellRenderer();
    }
}
