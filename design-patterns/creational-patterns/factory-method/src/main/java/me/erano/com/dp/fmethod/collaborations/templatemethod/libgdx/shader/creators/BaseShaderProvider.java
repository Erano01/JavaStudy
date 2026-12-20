package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;
import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products.Shader;

// Creator -> com.badlogic.gdx.graphics.g3d.utils.BaseShaderProvider
public abstract class BaseShaderProvider implements ShaderProvider {

    protected final List<Shader> shaders = new ArrayList<>();

    // Template Method: ara -> yarat -> kontrol et -> hazırla -> sakla
    // Shader derlemek pahalıdır, bu yüzden uygun olanı varsa yenisi yaratılmaz.
    @Override
    public Shader getShader(Renderable renderable) {
        Shader suggestedShader = renderable.shader;
        if (suggestedShader != null && suggestedShader.canRender(renderable)) {
            return suggestedShader;
        }
        for (Shader shader : shaders) {
            if (shader.canRender(renderable)) {
                return shader;
            }
        }
        Shader shader = createShader(renderable);
        if (!shader.canRender(renderable)) {
            throw new IllegalStateException("unable to provide a shader for this renderable");
        }
        shader.init();
        shaders.add(shader);
        return shader;
    }

    // factory method -> değişen tek adım
    protected abstract Shader createShader(Renderable renderable);

    // Yarattığı shader'ların sahibi de kendisidir
    @Override
    public void dispose() {
        for (Shader shader : shaders) {
            shader.dispose();
        }
        shaders.clear();
    }
}
