package me.erano.com.gof.compiler;

// Element
public abstract class Node {

    public abstract void accept(NodeVisitor visitor);
}
