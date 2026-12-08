package me.erano.com.gof.booleanexp;

// TerminalExpression
// VariableExp ::= 'A' | 'B' | ... | 'X' | 'Y' | 'Z'
public class VariableExp implements BooleanExp {

    private final String name;

    public VariableExp(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean evaluate(Context context) {
        return context.lookup(name);
    }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) {
        return this.name.equals(name) ? exp.copy() : new VariableExp(this.name);
    }

    @Override
    public BooleanExp copy() {
        return new VariableExp(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
