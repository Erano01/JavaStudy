package me.erano.com.gof.compiler;

import java.util.ArrayList;
import java.util.List;

// ConcreteVisitor -> tek register'lı basit bir makine için kod üretimi
// LOAD x: x'i register'a okur, STORE x: register'ı x'e yazar
public class CodeGeneratingVisitor extends NodeVisitor {

    private final List<String> code = new ArrayList<>();

    @Override
    public void visitVariableRef(VariableRefNode node) {
        code.add("LOAD " + node.getName());
    }

    @Override
    public void visitAssignment(AssignmentNode node) {
        code.add("STORE " + node.getTarget().getName());
    }

    public List<String> getCode() {
        return code;
    }
}
