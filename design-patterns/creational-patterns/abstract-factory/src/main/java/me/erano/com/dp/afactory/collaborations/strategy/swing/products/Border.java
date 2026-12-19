package me.erano.com.dp.afactory.collaborations.strategy.swing.products;

// AbstractProduct -> javax.swing.border.Border
// State tutmaz, bu yüzden aynı örnek bütün butonlarda paylaşılabilir.
public interface Border {

    String paint(String content);
}
