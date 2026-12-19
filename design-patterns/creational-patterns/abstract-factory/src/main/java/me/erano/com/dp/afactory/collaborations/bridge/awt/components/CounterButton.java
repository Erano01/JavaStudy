package me.erano.com.dp.afactory.collaborations.bridge.awt.components;

// Platformdan bağımsız yeni bir component: hiçbir peer veya factory değişmeden eklenir.
// Tersi de geçerlidir: yeni platform eklemek component'leri değiştirmez.
public class CounterButton extends Button {

    private int count;

    public CounterButton() {
        super("0 tıklama");
    }

    public void click() {
        count++;
        setLabel(count + " tıklama");
    }
}
