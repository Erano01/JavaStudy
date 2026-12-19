package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products;

// ConcreteImplementor + ConcreteProduct (LWJGL ailesi) -> com.jme3.renderer.lwjgl.LwjglGLFboGL3
public class LwjglGLFboGL3 implements GLFbo {

    @Override
    public void glBindFramebufferEXT(int frameBuffer) {
        System.out.println("  [LWJGL] GL30.glBindFramebuffer(" + frameBuffer + ")");
    }
}
