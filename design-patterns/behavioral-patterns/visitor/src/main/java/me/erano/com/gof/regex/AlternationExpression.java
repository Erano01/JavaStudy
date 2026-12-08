package me.erano.com.gof.regex;

// ConcreteElement -> alternation ::= expression '|' expression
public class AlternationExpression extends RegularExpression {

    private final RegularExpression alternative1;
    private final RegularExpression alternative2;

    public AlternationExpression(RegularExpression alternative1, RegularExpression alternative2) {
        this.alternative1 = alternative1;
        this.alternative2 = alternative2;
    }

    public RegularExpression getAlternative1() {
        return alternative1;
    }

    public RegularExpression getAlternative2() {
        return alternative2;
    }

    @Override
    public <R> R accept(RegularExpressionVisitor<R> visitor) {
        return visitor.visitAlternation(this);
    }
}
