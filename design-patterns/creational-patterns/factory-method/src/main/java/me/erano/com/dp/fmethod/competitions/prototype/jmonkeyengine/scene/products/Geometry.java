package me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products;

// ConcretePrototype -> com.jme3.scene.Geometry, ekranda görünen eleman
public class Geometry extends Spatial {

    private final Mesh mesh;
    private Material material;

    public Geometry(String name, Mesh mesh, Material material) {
        super(name);
        this.mesh = mesh;
        this.material = material;
    }

    // Mesh her zaman paylaşılır: en büyük veri odur ve oyun sırasında genelde değişmez
    @Override
    public Geometry clone(boolean cloneMaterial) {
        Geometry clone = (Geometry) super.clone(cloneMaterial);
        if (cloneMaterial) {
            clone.material = new Material(material.getColor());
        }
        return clone;
    }

    public Mesh getMesh() {
        return mesh;
    }

    public Material getMaterial() {
        return material;
    }

    @Override
    public String toString() {
        return super.toString() + "(" + material.getColor() + ")";
    }
}
