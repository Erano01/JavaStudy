package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;

// Product -> com.badlogic.gdx.graphics.g3d.Shader
public interface Shader {

    // Shader programını kullanıma hazırlar
    void init();

    boolean canRender(Renderable renderable);

    void render(Renderable renderable);

    void dispose();
}
