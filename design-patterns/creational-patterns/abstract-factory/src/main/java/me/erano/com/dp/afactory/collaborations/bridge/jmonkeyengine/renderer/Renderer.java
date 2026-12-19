package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.renderer;

// Abstraction (Bridge) -> com.jme3.renderer.Renderer
// Oyun motorunun diliyle konuşur: mesh çiz, hedefi değiştir. OpenGL'den söz etmez.
public interface Renderer {

    int SCREEN = 0;

    // Çizimin nereye yapılacağını seçer: ekran veya bellekteki bir görüntü (ör. gölge haritası).
    void setFrameBuffer(int frameBuffer);

    void clearBuffers();

    void renderMesh(String name, int vertexCount);
}
