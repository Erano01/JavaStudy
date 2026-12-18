package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products;

// Product -> com.jme3.material.Material
public class Material implements CloneableSmartAsset {

    private String texture;

    public Material(String texture) {
        this.texture = texture;
    }

    @Override
    public Material clone() {
        try {
            return (Material) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void setTexture(String texture) {
        this.texture = texture;
    }

    @Override
    public String toString() {
        return texture;
    }
}
