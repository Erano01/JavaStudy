package me.erano.com.dp.afactory.collaborations.strategy.swing.products;

// AbstractProduct -> javax.swing.ListCellRenderer
// O an çizilen satırı içinde tutar, bu yüzden her liste kendi örneğini almalıdır.
public interface ListCellRenderer {

    void setText(String text);

    String paint();
}
