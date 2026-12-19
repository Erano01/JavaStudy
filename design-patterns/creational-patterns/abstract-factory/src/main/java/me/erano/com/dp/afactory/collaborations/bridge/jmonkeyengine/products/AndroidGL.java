package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products;

// ConcreteImplementor + ConcreteProduct (Android ailesi) -> com.jme3.renderer.android.AndroidGL
// Android'de bütün çağrılar GLES20 sınıfında toplandığı için tek sınıf iki arayüzü de uygular.
public class AndroidGL implements GL, GLFbo {

    @Override
    public void glClear() {
        System.out.println("  [Android] GLES20.glClear");
    }

    @Override
    public void glDrawArrays(int vertexCount) {
        System.out.println("  [Android] GLES20.glDrawArrays(" + vertexCount + ")");
    }

    @Override
    public void glBindFramebufferEXT(int frameBuffer) {
        System.out.println("  [Android] GLES20.glBindFramebuffer(" + frameBuffer + ")");
    }
}
