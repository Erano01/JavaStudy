package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products.Shader;

// com.badlogic.gdx.graphics.g3d.utils.ShaderProvider
public interface ShaderProvider {

    Shader getShader(Renderable renderable);

    void dispose();
}
