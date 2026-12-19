package me.erano.com.dp.afactory.collaborations.bridge.awt.components;

import me.erano.com.dp.afactory.collaborations.bridge.awt.factories.ComponentFactory;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ComponentPeer;

// Abstraction (Bridge) -> java.awt.Component
// Çizimi kendisi yapmaz, işletim sistemindeki karşılığına (peer) bırakır. Aradaki "köprü" peer alanıdır.
//
// Bridge olmasaydı her component her platform için ayrı yazılırdı: XButton, WButton, XLabel, WLabel...
public abstract class Component {

    protected ComponentPeer peer;

    // Peer, component ekrana geleceği zaman yaratılır. O ana kadar platform belli olmak zorunda değildir.
    // Gerçekte factory parametre değildir, Toolkit.getDefaultToolkit()'ten alınır.
    public void addNotify(ComponentFactory factory) {
        if (peer == null) {
            peer = createPeer(factory);
        }
    }

    // Her component kendi peer'ını ister (Factory Method).
    protected abstract ComponentPeer createPeer(ComponentFactory factory);

    public void paint() {
        peer.paint();
    }
}
