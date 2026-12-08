package me.erano.com.gof.booleanexp;

// NonterminalExpression
// AndExp ::= BooleanExp 'and' BooleanExp
public class AndExp implements BooleanExp {

    private final BooleanExp operand1;
    private final BooleanExp operand2;

    public AndExp(BooleanExp operand1, BooleanExp operand2) {
        this.operand1 = operand1;
        this.operand2 = operand2;
    }

    @Override
    public boolean evaluate(Context context) {
        return operand1.evaluate(context) && operand2.evaluate(context);
    }

    @Override
    public BooleanExp replace(String name, BooleanExp exp) {
        return new AndExp(operand1.replace(name, exp), operand2.replace(name, exp));
    }

    @Override
    public BooleanExp copy() {
        return new AndExp(operand1.copy(), operand2.copy());
    }

    @Override
    public String toString() {
        return "(" + operand1 + " and " + operand2 + ")";
    }
}
