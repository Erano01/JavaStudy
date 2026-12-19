package me.erano.com.dp.afactory.collaborations.strategy.swing.factories;

import me.erano.com.dp.afactory.collaborations.strategy.swing.creators.MetalButtonBorderValue;
import me.erano.com.dp.afactory.collaborations.strategy.swing.creators.MetalListCellRendererValue;

// Metal ailesi
public class MetalLookAndFeel implements LookAndFeel {

    @Override
    public UIDefaults getDefaults() {
        UIDefaults table = new UIDefaults();
        table.put("Button.border", new MetalButtonBorderValue());
        table.put("List.cellRenderer", new MetalListCellRendererValue());
        return table;
    }
}
