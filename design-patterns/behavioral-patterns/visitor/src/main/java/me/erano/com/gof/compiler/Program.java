package me.erano.com.gof.compiler;

import java.util.ArrayList;
import java.util.List;

// ObjectStructure -> elemanlarını sıralar ve visitor'a gezdirir
public class Program {

    private final List<Node> statements = new ArrayList<>();

    public void add(Node statement) {
        statements.add(statement);
    }

    public void accept(NodeVisitor visitor) {
        for (Node statement : statements) {
            statement.accept(visitor);
        }
    }
}
