package me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products;

// com.jme3.material.Material
// Sadeleştirme: gerçekte shader parametreleri tutar ve kendi clone()'u vardır.
public class Material {

    private String color;

    public Material(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
