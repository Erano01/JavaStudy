package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products;

// Implementor (Bridge) + AbstractProduct (Abstract Factory) -> com.jme3.renderer.opengl.GLFbo
// Framebuffer çağrıları. GL ile aynı OpenGL bağlantısını kullandığı için aynı aileden olmalıdır.
public interface GLFbo {

    void glBindFramebufferEXT(int frameBuffer);
}
