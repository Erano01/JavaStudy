package me.erano.com.dp.afactory.collaborations.bridge.awt.factories;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Button;
import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.LabelPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.XButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.XLabelPeer;

// ConcreteFactory (Linux ailesi) -> sun.awt.X11.XToolkit
public class XToolkit implements ComponentFactory {

    @Override
    public ButtonPeer createButton(Button target) {
        return new XButtonPeer(target);
    }

    @Override
    public LabelPeer createLabel(Label target) {
        return new XLabelPeer(target);
    }
}
