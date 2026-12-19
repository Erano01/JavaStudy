package me.erano.com.dp.afactory.collaborations.bridge.jmonkeyengine.products;

// ConcreteImplementor + ConcreteProduct (LWJGL ailesi) -> com.jme3.renderer.lwjgl.LwjglGL
// Gerçekte her metot org.lwjgl.opengl.GL11 gibi sınıflara tek satırla iletir.
public class LwjglGL implements GL {

    @Override
    public void glClear() {
        System.out.println("  [LWJGL] GL11.glClear");
    }

    @Override
    public void glDrawArrays(int vertexCount) {
        System.out.println("  [LWJGL] GL11.glDrawArrays(" + vertexCount + ")");
    }
}
