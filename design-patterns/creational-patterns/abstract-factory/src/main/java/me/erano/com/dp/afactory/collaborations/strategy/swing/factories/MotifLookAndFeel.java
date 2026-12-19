package me.erano.com.dp.afactory.collaborations.strategy.swing.factories;

import me.erano.com.dp.afactory.collaborations.strategy.swing.creators.MotifButtonBorderValue;
import me.erano.com.dp.afactory.collaborations.strategy.swing.creators.MotifListCellRendererValue;

// Motif ailesi
public class MotifLookAndFeel implements LookAndFeel {

    @Override
    public UIDefaults getDefaults() {
        UIDefaults table = new UIDefaults();
        table.put("Button.border", new MotifButtonBorderValue());
        table.put("List.cellRenderer", new MotifListCellRendererValue());
        return table;
    }
}
