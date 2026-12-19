package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.factories;

import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GL;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products.GLFbo;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.renderer.GLRenderer;
import me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.renderer.Renderer;

// AbstractFactory -> com.jme3.system.JmeContext
// Aynı ailenin GL ve GLFbo'sunu yaratır, GLRenderer'a verip kurulu halde döner.
// Client hangi implementor'ların seçildiğini görmez, yanlış eşleştiremez de.
//
// bridge.awt'den farkı: orada abstraction'ı (Button) client yaratır, factory sadece peer'ı verir.
// Burada abstraction'ı da factory kurar.
//
// Not: gerçek jMonkeyEngine'de createGL() gibi metotlar yoktur, LwjglContext ve OGLESContext
// bu nesneleri başlatma sırasında kendi içlerinde new ile yaratır.
public abstract class JmeContext {

    private Renderer renderer;

    protected abstract GL createGL();

    protected abstract GLFbo createGLFbo();

    public Renderer getRenderer() {
        if (renderer == null) {
            renderer = new GLRenderer(createGL(), createGLFbo());
        }
        return renderer;
    }
}
