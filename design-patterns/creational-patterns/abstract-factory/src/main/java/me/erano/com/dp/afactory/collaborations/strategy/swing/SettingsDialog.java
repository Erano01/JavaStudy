package me.erano.com.dp.afactory.collaborations.strategy.swing;

import me.erano.com.dp.afactory.collaborations.strategy.swing.factories.UIDefaults;
import me.erano.com.dp.afactory.collaborations.strategy.swing.products.Border;
import me.erano.com.dp.afactory.collaborations.strategy.swing.products.ListCellRenderer;

// Client -> Swing component'leri gibi değerleri anahtarla ister.
// Hangi look and feel'in kullanıldığını ve nesnenin yeni mi paylaşılan mı olduğunu bilmez.
public class SettingsDialog {

    private final Border okBorder;
    private final Border cancelBorder;
    private final ListCellRenderer languageRenderer;
    private final ListCellRenderer fontRenderer;

    public SettingsDialog(UIDefaults defaults) {
        this.okBorder = defaults.getBorder("Button.border");
        this.cancelBorder = defaults.getBorder("Button.border");
        this.languageRenderer = (ListCellRenderer) defaults.get("List.cellRenderer");
        this.fontRenderer = (ListCellRenderer) defaults.get("List.cellRenderer");
    }

    public void show() {
        // İki liste aynı renderer'ı paylaşsaydı ikinci setText birincinin yazısını ezerdi.
        languageRenderer.setText("Türkçe");
        fontRenderer.setText("Dialog 12");
        System.out.println(languageRenderer.paint() + "   " + fontRenderer.paint());
        System.out.println(okBorder.paint("Tamam") + " " + cancelBorder.paint("İptal"));

        System.out.println("same border=" + (okBorder == cancelBorder)
                + ", same renderer=" + (languageRenderer == fontRenderer));
    }
}
