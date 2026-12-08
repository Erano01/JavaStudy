package me.erano.com.gof.compiler;

// Visitor -> her ConcreteElement için bir visit operasyonu bildirir
public abstract class NodeVisitor {

    public abstract void visitAssignment(AssignmentNode node);

    public abstract void visitVariableRef(VariableRefNode node);
}
