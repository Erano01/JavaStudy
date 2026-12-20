package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.creators.ShaderProvider;

// Client -> com.badlogic.gdx.graphics.g3d.ModelBatch
// Hangi shader'ın geldiğini bilmez.
// Sadeleştirme: gerçekte parçalar toplanır, sıralanır ve end() çağrılınca çizilir.
public class ModelBatch {

    private final ShaderProvider shaderProvider;

    public ModelBatch(ShaderProvider shaderProvider) {
        this.shaderProvider = shaderProvider;
    }

    public void render(Renderable renderable) {
        shaderProvider.getShader(renderable).render(renderable);
    }

    public void dispose() {
        shaderProvider.dispose();
    }
}
