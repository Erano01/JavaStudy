package me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader;

import java.util.Set;

import me.erano.com.dp.fmethod.collaborations.templatemethod.libgdx.shader.products.Shader;

// com.badlogic.gdx.graphics.g3d.Renderable -> ekrana çizilecek tek parça
// Sadeleştirme: mesh, materyal ve ışık yerine sadece özellik adları tutulur.
public class Renderable {

    public final String name;
    public final Set<String> attributes;
    public final boolean hasBones;

    // İsteğe bağlı: bu parçayla kullanılması önerilen shader
    public Shader shader;

    public Renderable(String name, boolean hasBones, String... attributes) {
        this.name = name;
        this.hasBones = hasBones;
        this.attributes = Set.of(attributes);
    }
}
