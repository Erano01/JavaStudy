package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model;

import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products.Texture;

// ConcreteStrategy -> TextureProvider.AssetTextureProvider
// Yaratmaz, AssetManager'ın önceden yüklediğini verir. Modeller aynı Texture'ı paylaşır.
public class AssetTextureProvider implements TextureProvider {

    private final AssetManager assetManager;

    public AssetTextureProvider(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    @Override
    public Texture load(String fileName) {
        return assetManager.get(fileName);
    }
}
