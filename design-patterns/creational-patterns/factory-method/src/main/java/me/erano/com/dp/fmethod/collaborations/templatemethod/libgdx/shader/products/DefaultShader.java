package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products;

import java.util.Set;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;

// ConcreteProduct -> com.badlogic.gdx.graphics.g3d.shaders.DefaultShader
// Renkleri ve dokuları çizer. Sadece yaratıldığı parçayla aynı özelliklere sahip parçaları çizebilir.
public class DefaultShader implements Shader {

    private final Set<String> attributes;
    private final boolean hasBones;

    public DefaultShader(Renderable renderable) {
        this.attributes = renderable.attributes;
        this.hasBones = renderable.hasBones;
    }

    @Override
    public void init() {
        System.out.println("  init DefaultShader");
    }

    @Override
    public boolean canRender(Renderable renderable) {
        return attributes.equals(renderable.attributes) && hasBones == renderable.hasBones;
    }

    @Override
    public void render(Renderable renderable) {
        System.out.println("  DefaultShader renders " + renderable.name);
    }

    @Override
    public void dispose() {
        System.out.println("  dispose DefaultShader");
    }
}
