package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.Renderable;

// ConcreteProduct -> com.badlogic.gdx.graphics.g3d.shaders.DepthShader
// Sadece kameraya uzaklığı yazar (gölge haritası için). Renk önemsiz olduğundan çok daha fazla parçada ortak kullanılır.
// Sadeleştirme: gerçekte DefaultShader'ı extend eder ve saydam dokuları da ayırt eder.
public class DepthShader implements Shader {

    private final boolean hasBones;

    public DepthShader(Renderable renderable) {
        this.hasBones = renderable.hasBones;
    }

    @Override
    public void init() {
        System.out.println("  init DepthShader");
    }

    @Override
    public boolean canRender(Renderable renderable) {
        return hasBones == renderable.hasBones;
    }

    @Override
    public void render(Renderable renderable) {
        System.out.println("  DepthShader renders " + renderable.name);
    }

    @Override
    public void dispose() {
        System.out.println("  dispose DepthShader");
    }
}
