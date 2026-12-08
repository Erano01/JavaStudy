package me.erano.com.gof.compiler;

// ConcreteElement -> bir değişkenin okunması: y
public class VariableRefNode extends Node {

    private final String name;

    public VariableRefNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(NodeVisitor visitor) {
        visitor.visitVariableRef(this);
    }
}
