package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Button;

// ConcreteImplementor + ConcreteProduct (Linux ailesi)
public class XButtonPeer implements ButtonPeer {

    private String label;

    public XButtonPeer(Button target) {
        this.label = target.getLabel();
    }

    @Override
    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public void paint() {
        System.out.println("[X11] ( " + label + " )");
    }
}
