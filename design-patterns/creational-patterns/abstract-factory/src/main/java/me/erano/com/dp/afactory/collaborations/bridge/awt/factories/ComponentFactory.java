package me.erano.com.dp.afactory.collaborations.bridge.awt.factories;

import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Button;
import me.erano.com.dp.afactory.collaborations.bridge.awt.components.Label;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.ButtonPeer;
import me.erano.com.dp.afactory.collaborations.bridge.awt.peers.LabelPeer;

// AbstractFactory -> sun.awt.ComponentFactory
// İş bölümü: Bridge component'i platformdan ayırır, Abstract Factory doğru platformun peer'larını seçer.
// Factory olmasaydı Button'ın içinde "Linux ise new XButtonPeer()" yazmak gerekirdi.
public interface ComponentFactory {

    ButtonPeer createButton(Button target);

    LabelPeer createLabel(Label target);
}
