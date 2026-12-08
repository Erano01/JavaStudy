package me.erano.com.gof.regex;

// Element
public abstract class RegularExpression {

    public abstract <R> R accept(RegularExpressionVisitor<R> visitor);
}
