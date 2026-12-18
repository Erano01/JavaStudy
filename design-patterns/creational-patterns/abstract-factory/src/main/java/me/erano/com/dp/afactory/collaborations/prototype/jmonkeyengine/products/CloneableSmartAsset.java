package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products;

// Prototype -> com.jme3.asset.CloneableSmartAsset
// Bu arayüzü uygulayan asset'ler cache'te prototype olarak tutulur, isteyene klonu verilir.
public interface CloneableSmartAsset extends Cloneable {

    CloneableSmartAsset clone();
}
