package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products;

// Product (sahneye konabilen model) -> com.jme3.scene.Spatial
public class Spatial implements CloneableSmartAsset {

    private final Mesh mesh;
    private float x;
    private float z;

    public Spatial(Mesh mesh) {
        this.mesh = mesh;
    }

    // Object.clone() yüzeysel kopyalar: konum her klonda ayrıdır, mesh ise bilerek ortaktır.
    @Override
    public Spatial clone() {
        try {
            return (Spatial) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void setLocalTranslation(float x, float z) {
        this.x = x;
        this.z = z;
    }

    public Mesh getMesh() {
        return mesh;
    }

    @Override
    public String toString() {
        return mesh + " at (" + x + ", " + z + ")";
    }
}
