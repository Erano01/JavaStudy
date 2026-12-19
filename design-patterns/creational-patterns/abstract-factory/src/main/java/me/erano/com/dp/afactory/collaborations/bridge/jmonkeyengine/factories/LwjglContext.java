package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories;

import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GLFbo;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.LwjglGL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.LwjglGLFboGL3;

// ConcreteFactory (masaüstü) -> com.jme3.system.lwjgl.LwjglContext
public class LwjglContext extends JmeContext {

    @Override
    protected GL createGL() {
        return new LwjglGL();
    }

    @Override
    protected GLFbo createGLFbo() {
        return new LwjglGLFboGL3();
    }
}
