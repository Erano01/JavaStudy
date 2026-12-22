package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model;

import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products.Texture;

// ConcreteStrategy (varsayılan) -> TextureProvider.FileTextureProvider
// Her çağrıda dosyayı okuyup yeni bir Texture yaratır.
public class FileTextureProvider implements TextureProvider {

    @Override
    public Texture load(String fileName) {
        return new Texture(fileName);
    }
}
