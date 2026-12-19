package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Button;

// ConcreteImplementor + ConcreteProduct (Windows ailesi)
public class WButtonPeer implements ButtonPeer {

    private String label;

    public WButtonPeer(Button target) {
        this.label = target.getLabel();
    }

    @Override
    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public void paint() {
        System.out.println("[Win32] [ " + label + " ]");
    }
}
