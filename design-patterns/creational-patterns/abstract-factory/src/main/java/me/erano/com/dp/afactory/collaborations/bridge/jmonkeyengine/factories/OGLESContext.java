package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories;

import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.AndroidGL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GLFbo;

// ConcreteFactory (Android) -> com.jme3.system.android.OGLESContext
// İki product için de aynı nesneyi döner, client bunu fark etmez.
public class OGLESContext extends JmeContext {

    private final AndroidGL gl = new AndroidGL();

    @Override
    protected GL createGL() {
        return gl;
    }

    @Override
    protected GLFbo createGLFbo() {
        return gl;
    }
}
