package me.erano.com.gof.compiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ConcreteVisitor -> tip kontrolü
public class TypeCheckingVisitor extends NodeVisitor {

    private final Map<String, String> variableTypes; // değişken adı -> tipi
    private final List<String> errors = new ArrayList<>();
    private String lastType; // en son ziyaret edilen ifadenin tipi, bilinmiyorsa null

    public TypeCheckingVisitor(Map<String, String> variableTypes) {
        this.variableTypes = new HashMap<>(variableTypes);
    }

    @Override
    public void visitVariableRef(VariableRefNode node) {
        lastType = typeOf(node);
    }

    @Override
    public void visitAssignment(AssignmentNode node) {
        String valueType = lastType; // value, accept() içinde az önce ziyaret edildi
        String targetType = typeOf(node.getTarget());

        if (targetType != null && valueType != null && !targetType.equals(valueType)) {
            errors.add(node.getTarget().getName() + ": " + targetType + " bekleniyor, " + valueType + " verildi");
        }
        lastType = targetType;
    }

    public List<String> getErrors() {
        return errors;
    }

    private String typeOf(VariableRefNode node) {
        String type = variableTypes.get(node.getName());
        if (type == null) {
            errors.add(node.getName() + ": tanımlanmamış değişken");
        }
        return type;
    }
}
