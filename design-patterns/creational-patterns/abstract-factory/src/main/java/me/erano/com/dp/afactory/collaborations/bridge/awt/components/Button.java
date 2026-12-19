package me.erano.com.dp.afactory.collaborations.bridge.awt.components;

import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.ComponentFactory;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ComponentPeer;

// RefinedAbstraction (Bridge) -> java.awt.Button
public class Button extends Component {

    private String label;

    public Button(String label) {
        this.label = label;
    }

    @Override
    protected ComponentPeer createPeer(ComponentFactory factory) {
        return factory.createButton(this);
    }

    public String getLabel() {
        return label;
    }

    // Henüz ekranda değilse sadece saklanır, peer yaratılırken okunur.
    public void setLabel(String label) {
        this.label = label;
        if (peer != null) {
            ((ButtonPeer) peer).setLabel(label);
        }
    }
}
