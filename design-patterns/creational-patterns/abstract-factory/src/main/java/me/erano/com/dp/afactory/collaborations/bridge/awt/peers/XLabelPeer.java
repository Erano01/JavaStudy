package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;

// ConcreteImplementor + ConcreteProduct (Linux ailesi)
public class XLabelPeer implements LabelPeer {

    private String text;

    public XLabelPeer(Label target) {
        this.text = target.getText();
    }

    @Override
    public void setText(String text) {
        this.text = text;
    }

    @Override
    public void paint() {
        System.out.println("[X11] " + text);
    }
}
