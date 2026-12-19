package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;

// ConcreteImplementor + ConcreteProduct (Windows ailesi)
public class WLabelPeer implements LabelPeer {

    private String text;

    public WLabelPeer(Label target) {
        this.text = target.getText();
    }

    @Override
    public void setText(String text) {
        this.text = text;
    }

    @Override
    public void paint() {
        System.out.println("[Win32] " + text);
    }
}
