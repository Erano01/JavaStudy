package me.erano.com.gof.booleanexp;

// AbstractExpression
// BooleanExp ::= VariableExp | Constant | OrExp | AndExp | NotExp | '(' BooleanExp ')'
public interface BooleanExp {

    boolean evaluate(Context context);

    // name adlı değişkenin yerine exp konmuş yeni bir ifade döndürür
    BooleanExp replace(String name, BooleanExp exp);

    BooleanExp copy();
}
