package me.erano.com.dp.afactory.collaborations.bridge.awt.peers;

// Implementor (Bridge) + AbstractProduct (Abstract Factory) -> java.awt.peer.ButtonPeer
public interface ButtonPeer extends ComponentPeer {

    void setLabel(String label);
}
