package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.renderer;

import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GLFbo;

// RefinedAbstraction (Bridge) -> com.jme3.renderer.opengl.GLRenderer
// Render mantığı burada bir kez yazılır. "Köprü" gl ve glfbo alanlarıdır: platforma özel çağrıları onlar yapar.
// Bridge olmasaydı bu sınıf her platform için kopyalanırdı: LwjglRenderer, AndroidRenderer, IosRenderer...
public final class GLRenderer implements Renderer {

    private final GL gl;
    private final GLFbo glfbo;
    private int boundFrameBuffer = SCREEN;

    public GLRenderer(GL gl, GLFbo glfbo) {
        this.gl = gl;
        this.glfbo = glfbo;
    }

    // Platformdan bağımsız optimizasyon: zaten bağlı olan hedef tekrar bağlanmaz.
    @Override
    public void setFrameBuffer(int frameBuffer) {
        if (frameBuffer != boundFrameBuffer) {
            glfbo.glBindFramebufferEXT(frameBuffer);
            boundFrameBuffer = frameBuffer;
        }
    }

    @Override
    public void clearBuffers() {
        gl.glClear();
    }

    @Override
    public void renderMesh(String name, int vertexCount) {
        System.out.println("mesh: " + name);
        gl.glDrawArrays(vertexCount);
    }
}
