package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

// org.apache.lucene.analysis.core.WhitespaceTokenizer -> sadece boşluklardan böler
public final class WhitespaceTokenizer extends CharTokenizer {

    @Override
    protected boolean isTokenChar(int c) {
        return !Character.isWhitespace(c);
    }
}
