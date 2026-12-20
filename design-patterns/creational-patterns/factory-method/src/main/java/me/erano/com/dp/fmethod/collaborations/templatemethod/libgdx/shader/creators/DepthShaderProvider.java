package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products.DepthShader;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products.Shader;

// ConcreteCreator -> com.badlogic.gdx.graphics.g3d.utils.DepthShaderProvider
public class DepthShaderProvider extends BaseShaderProvider {

    @Override
    protected Shader createShader(Renderable renderable) {
        return new DepthShader(renderable);
    }
}
