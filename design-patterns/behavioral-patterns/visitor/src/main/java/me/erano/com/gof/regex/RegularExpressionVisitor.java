package me.erano.com.gof.regex;

// Visitor -> Smalltalk örneğinde visit metotları sonuç döndürür, Java'daki karşılığı <R>
public interface RegularExpressionVisitor<R> {

    R visitSequence(SequenceExpression sequenceExp);

    R visitRepeat(RepeatExpression repeatExp);

    R visitAlternation(AlternationExpression alternateExp);

    R visitLiteral(LiteralExpression literalExp);
}
