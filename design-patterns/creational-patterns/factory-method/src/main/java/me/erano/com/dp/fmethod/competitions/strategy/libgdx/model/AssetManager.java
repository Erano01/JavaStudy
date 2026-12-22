package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products.Texture;

// com.badlogic.gdx.assets.AssetManager
// Sadeleştirme: gerçekte her tür asset'i arka planda yükler ve referans sayar.
public class AssetManager {

    private final Map<String, Texture> assets = new HashMap<>();

    public void load(String fileName) {
        assets.put(fileName, new Texture(fileName));
    }

    public Texture get(String fileName) {
        Texture texture = assets.get(fileName);
        if (texture == null) {
            throw new IllegalStateException("Asset not loaded: " + fileName);
        }
        return texture;
    }
}
