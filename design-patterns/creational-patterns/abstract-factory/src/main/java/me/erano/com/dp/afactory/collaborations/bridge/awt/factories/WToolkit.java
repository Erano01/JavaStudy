package me.erano.com.dp.afactory.collaborations.bridge.awt.factories;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Button;
import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.LabelPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.WButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.WLabelPeer;

// ConcreteFactory (Windows ailesi) -> sun.awt.windows.WToolkit
public class WToolkit implements ComponentFactory {

    @Override
    public ButtonPeer createButton(Button target) {
        return new WButtonPeer(target);
    }

    @Override
    public LabelPeer createLabel(Label target) {
        return new WLabelPeer(target);
    }
}
