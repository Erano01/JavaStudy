package me.erano.com.gof.booleanexp;

// TerminalExpression
// Constant ::= 'true' | 'false'
public class Constant implements BooleanExp {

    private final boolean value;

    public Constant(boolean value) {
        this.value = value;
    }

    @Override
    public boolean evaluate(Context context) {
        return value;
    }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) {
        return copy();
    }

    @Override
    public BooleanExp copy() {
        return new Constant(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
