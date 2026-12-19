package me.erano.com.dp.afactory.collaborations.strategy.swing.products;

// ConcreteProduct (Motif ailesi)
public class MotifButtonBorder implements Border {

    @Override
    public String paint(String content) {
        return "[[ " + content + " ]]";
    }
}
