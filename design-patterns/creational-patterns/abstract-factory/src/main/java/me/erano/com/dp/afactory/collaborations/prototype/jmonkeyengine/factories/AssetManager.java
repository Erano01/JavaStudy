package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.factories;

import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Material;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Spatial;

// AbstractFactory -> com.jme3.asset.AssetManager
// Her ürün tipine ayrı metot var, hangi ürünün istendiğini ise dosya adı belirler (make(kind)).
public interface AssetManager {

    Spatial loadModel(String name);

    Material loadMaterial(String name);
}
