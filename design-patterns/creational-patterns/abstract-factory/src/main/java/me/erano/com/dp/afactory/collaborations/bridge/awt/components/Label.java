package me.erano.com.dp.afactory.collaborations.bridge.awt.components;

import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.ComponentFactory;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.LabelPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ComponentPeer;

// RefinedAbstraction (Bridge) -> java.awt.Label
public class Label extends Component {

    private String text;

    public Label(String text) {
        this.text = text;
    }

    @Override
    protected ComponentPeer createPeer(ComponentFactory factory) {
        return factory.createLabel(this);
    }

    public String getText() {
        return text;
    }

    // Henüz ekranda değilse sadece saklanır, peer yaratılırken okunur.
    public void setText(String text) {
        this.text = text;
        if (peer != null) {
            ((LabelPeer) peer).setText(text);
        }
    }
}
