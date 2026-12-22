package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

// org.apache.lucene.analysis.core.LetterTokenizer -> harf olmayan her şeyden böler
public final class LetterTokenizer extends CharTokenizer {

    @Override
    protected boolean isTokenChar(int c) {
        return Character.isLetter(c);
    }
}
