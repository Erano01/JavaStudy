package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products;

// Implementor (Bridge) + AbstractProduct (Abstract Factory) -> com.jme3.renderer.opengl.GL
// Temel OpenGL çağrıları. Parametreler sadeleştirildi.
public interface GL {

    void glClear();

    void glDrawArrays(int vertexCount);
}
