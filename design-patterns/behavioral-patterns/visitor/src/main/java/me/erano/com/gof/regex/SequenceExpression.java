package me.erano.com.gof.regex;

// ConcreteElement -> sequence ::= expression '&' expression
public class SequenceExpression extends RegularExpression {

    private final RegularExpression expression1;
    private final RegularExpression expression2;

    public SequenceExpression(RegularExpression expression1, RegularExpression expression2) {
        this.expression1 = expression1;
        this.expression2 = expression2;
    }

    public RegularExpression getExpression1() {
        return expression1;
    }

    public RegularExpression getExpression2() {
        return expression2;
    }

    @Override
    public <R> R accept(RegularExpressionVisitor<R> visitor) {
        return visitor.visitSequence(this);
    }
}
