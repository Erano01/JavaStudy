package me.erano.com.gof.regex;

// ConcreteElement -> repetition ::= expression 'repeat'
public class RepeatExpression extends RegularExpression {

    private final RegularExpression repetition;

    public RepeatExpression(RegularExpression repetition) {
        this.repetition = repetition;
    }

    public RegularExpression getRepetition() {
        return repetition;
    }

    @Override
    public <R> R accept(RegularExpressionVisitor<R> visitor) {
        return visitor.visitRepeat(this);
    }
}
