package me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products;

import java.util.ArrayList;
import java.util.List;

// ConcretePrototype -> com.jme3.scene.Node, çocukları olan eleman (Composite)
public class Node extends Spatial {

    private List<Spatial> children = new ArrayList<>();

    public Node(String name) {
        super(name);
    }

    public Node attachChild(Spatial child) {
        child.parent = this;
        children.add(child);
        return this;
    }

    public Spatial getChild(int index) {
        return children.get(index);
    }

    // Derin kopya: bütün alt ağaç kopyalanır, çocukların parent'ı yeni Node olur
    @Override
    public Node clone(boolean cloneMaterial) {
        Node clone = (Node) super.clone(cloneMaterial);
        clone.children = new ArrayList<>();
        for (Spatial child : children) {
            clone.attachChild(child.clone(cloneMaterial));
        }
        return clone;
    }

    @Override
    public String toString() {
        return super.toString() + children;
    }
}
