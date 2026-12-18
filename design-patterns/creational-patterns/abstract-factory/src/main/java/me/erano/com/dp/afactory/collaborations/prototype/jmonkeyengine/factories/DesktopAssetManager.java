package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.factories;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.AssetPack;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.CloneableSmartAsset;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Material;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Mesh;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Spatial;

// ConcreteFactory -> com.jme3.asset.DesktopAssetManager
// Aile (orman, çöl) subclass ile değil, verilen asset paketiyle değişir.
public class DesktopAssetManager implements AssetManager {

    private final AssetPack assetPack;

    // Prototype registry: dosya adı -> prototype
    private final Map<String, CloneableSmartAsset> cache = new HashMap<>();

    public DesktopAssetManager(AssetPack assetPack) {
        this.assetPack = assetPack;
    }

    @Override
    public Spatial loadModel(String name) {
        CloneableSmartAsset prototype = cache.get(name);
        if (prototype == null) {
            prototype = new Spatial(new Mesh(assetPack.read(name)));
            cache.put(name, prototype);
        }
        return (Spatial) prototype.clone();
    }

    @Override
    public Material loadMaterial(String name) {
        CloneableSmartAsset prototype = cache.get(name);
        if (prototype == null) {
            prototype = new Material(assetPack.read(name));
            cache.put(name, prototype);
        }
        return (Material) prototype.clone();
    }
}
