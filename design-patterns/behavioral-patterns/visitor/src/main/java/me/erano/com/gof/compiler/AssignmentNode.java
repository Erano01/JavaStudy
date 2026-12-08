package me.erano.com.gof.compiler;

// ConcreteElement -> atama: target = value
public class AssignmentNode extends Node {

    private final VariableRefNode target;
    private final Node value;

    public AssignmentNode(VariableRefNode target, Node value) {
        this.target = target;
        this.value = value;
    }

    public VariableRefNode getTarget() {
        return target;
    }

    public Node getValue() {
        return value;
    }

    // Önce atanan değer, sonra atamanın kendisi ziyaret edilir.
    // target okunmadığı (yazıldığı) için ayrıca ziyaret edilmez, onu visitAssignment ele alır.
    @Override
    public void accept(NodeVisitor visitor) {
        value.accept(visitor);
        visitor.visitAssignment(this);
    }
}
