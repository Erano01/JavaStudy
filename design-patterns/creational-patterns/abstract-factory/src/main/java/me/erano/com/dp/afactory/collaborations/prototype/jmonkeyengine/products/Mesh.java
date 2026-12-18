package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products;

// Modelin geometrisi -> com.jme3.scene.Mesh
// Büyük ve değişmez kabul edilir, bu yüzden klonlar aynı Mesh'i paylaşır.
public final class Mesh {

    private final String data;

    public Mesh(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return data;
    }
}
