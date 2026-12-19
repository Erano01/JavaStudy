package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

// Implementor (Bridge) + AbstractProduct (Abstract Factory) -> java.awt.peer.LabelPeer
public interface LabelPeer extends ComponentPeer {

    void setText(String text);
}
