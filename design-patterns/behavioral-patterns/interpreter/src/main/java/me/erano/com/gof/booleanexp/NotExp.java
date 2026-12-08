package me.erano.com.gof.booleanexp;

// NonterminalExpression
// NotExp ::= 'not' BooleanExp
public class NotExp implements BooleanExp {

    private final BooleanExp operand;

    public NotExp(BooleanExp operand) {
        this.operand = operand;
    }

    @Override
    public boolean evaluate(Context context) {
        return !operand.evaluate(context);
    }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) {
        return new NotExp(operand.replace(name, exp));
    }

    @Override
    public BooleanExp copy() {
        return new NotExp(operand.copy());
    }

    @Override
    public String toString() {
        return "(not " + operand + ")";
    }
}
