package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine;

import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.renderer.Renderer;

// Client -> gölgeli bir sahne çizer. Sadece Renderer'ı bilir, masaüstünde ve Android'de aynı kod çalışır.
public class ShadowScene {

    private static final int SHADOW_MAP = 1;

    private final Renderer renderer;

    public ShadowScene(Renderer renderer) {
        this.renderer = renderer;
    }

    public void render() {
        // 1. geçiş: ağacın gölgesi bellekteki görüntüye çizilir.
        renderer.setFrameBuffer(SHADOW_MAP);
        renderer.clearBuffers();
        renderer.renderMesh("tree (shadow)", 300);

        // 2. geçiş: sahne ekrana çizilir.
        renderer.setFrameBuffer(Renderer.SCREEN);
        renderer.clearBuffers();
        renderer.renderMesh("ground", 6);
        renderer.renderMesh("tree", 300);
    }
}
