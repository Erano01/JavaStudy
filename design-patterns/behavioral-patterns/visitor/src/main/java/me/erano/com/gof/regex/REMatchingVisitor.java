package me.erano.com.gof.regex;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

// ConcreteVisitor -> dolaşma düzensiz olduğu için (repeat, parçasını tekrar tekrar gezer)
// dolaşma sorumluluğu elemanlarda değil bu visitor'dadır.
// Kitaptaki stream kümesi yerine, input'ta o ana kadar ulaşılabilen konumların kümesi tutulur.
public class REMatchingVisitor implements RegularExpressionVisitor<Set<Integer>> {

    private final String input;
    private Set<Integer> inputState;

    public REMatchingVisitor(String input) {
        this.input = input;
    }

    // Input'un sonuna ulaşılabiliyorsa ifade input'un tamamıyla eşleşir
    public boolean matches(RegularExpression expression) {
        inputState = Collections.singleton(0);
        return expression.accept(this).contains(input.length());
    }

    @Override
    public Set<Integer> visitSequence(SequenceExpression sequenceExp) {
        inputState = sequenceExp.getExpression1().accept(this);
        return sequenceExp.getExpression2().accept(this);
    }

    @Override
    public Set<Integer> visitRepeat(RepeatExpression repeatExp) {
        Set<Integer> finalState = new HashSet<>(inputState);
        while (!inputState.isEmpty()) {
            Set<Integer> newState = new HashSet<>(repeatExp.getRepetition().accept(this));
            // Kitapta yok: yalnızca yeni konumlarla devam et, yoksa iç içe repeat sonsuz döngüye girer
            newState.removeAll(finalState);
            finalState.addAll(newState);
            inputState = newState;
        }
        return finalState;
    }

    @Override
    public Set<Integer> visitAlternation(AlternationExpression alternateExp) {
        Set<Integer> originalState = inputState;
        Set<Integer> finalState = new HashSet<>(alternateExp.getAlternative1().accept(this));
        inputState = originalState; // ikinci alternatif de aynı yerden başlamalı
        finalState.addAll(alternateExp.getAlternative2().accept(this));
        return finalState;
    }

    @Override
    public Set<Integer> visitLiteral(LiteralExpression literalExp) {
        String components = literalExp.getComponents();
        Set<Integer> finalState = new HashSet<>();
        for (int position : inputState) {
            if (input.startsWith(components, position)) {
                finalState.add(position + components.length());
            }
        }
        return finalState;
    }
}
