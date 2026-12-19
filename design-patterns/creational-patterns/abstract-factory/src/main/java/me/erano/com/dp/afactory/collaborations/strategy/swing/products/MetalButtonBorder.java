package me.erano.com.dp.afactory.collaborations.strategy.swing.products;

// ConcreteProduct (Metal ailesi)
public class MetalButtonBorder implements Border {

    @Override
    public String paint(String content) {
        return "[ " + content + " ]";
    }
}
