package me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products;

// Prototype -> com.jme3.scene.Spatial, sahne ağacının her elemanı
// Sadeleştirme: gerçekte kopyalamayı Cloner sınıfı yönetir, konum Vector3f'tir.
public abstract class Spatial implements Cloneable {

    protected final String name;
    protected Node parent;
    private float x;

    protected Spatial(String name) {
        this.name = name;
    }

    public Spatial clone() {
        return clone(true);
    }

    // cloneMaterial false ise material paylaşılır: bellek kazanılır, ama birinin rengi değişince hepsi değişir
    public Spatial clone(boolean cloneMaterial) {
        try {
            Spatial clone = (Spatial) super.clone();
            clone.parent = null; // kopya henüz sahnede değildir
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void setLocalTranslation(float x) {
        this.x = x;
    }

    public Node getParent() {
        return parent;
    }

    @Override
    public String toString() {
        return name + "@" + x;
    }
}
