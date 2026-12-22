package me.erano.com.dp.fmethod.competitions.strategy.libgdx.model;

import me.erano.com.dp.fmethod.competitions.strategy.libgdx.model.products.Texture;

// Strategy -> com.badlogic.gdx.graphics.g3d.utils.TextureProvider
public interface TextureProvider {

    Texture load(String fileName);
}
