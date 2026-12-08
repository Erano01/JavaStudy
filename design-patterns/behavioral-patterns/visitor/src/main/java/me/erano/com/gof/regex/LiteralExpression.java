package me.erano.com.gof.regex;

// ConcreteElement -> literal ::= 'a' | 'b' | 'c' | ... { 'a' | 'b' | 'c' | ... }*
public class LiteralExpression extends RegularExpression {

    private final String components;

    public LiteralExpression(String components) {
        this.components = components;
    }

    public String getComponents() {
        return components;
    }

    @Override
    public <R> R accept(RegularExpressionVisitor<R> visitor) {
        return visitor.visitLiteral(this);
    }
}
