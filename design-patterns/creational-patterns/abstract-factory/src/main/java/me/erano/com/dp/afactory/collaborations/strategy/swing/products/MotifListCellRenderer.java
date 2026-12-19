package me.erano.com.dp.afactory.collaborations.strategy.swing.products;

// ConcreteProduct (Motif ailesi)
public class MotifListCellRenderer implements ListCellRenderer {

    private String text;

    @Override
    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String paint() {
        return "* " + text;
    }
}
