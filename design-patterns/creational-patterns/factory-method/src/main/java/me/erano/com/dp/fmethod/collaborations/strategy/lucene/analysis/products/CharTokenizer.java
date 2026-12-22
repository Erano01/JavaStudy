package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

import java.io.IOException;
import java.io.UncheckedIOException;

// org.apache.lucene.analysis.util.CharTokenizer -> kabul edilen karakterleri biriktirir, diğerlerinde böler
public abstract class CharTokenizer extends Tokenizer {

    private String term;

    protected abstract boolean isTokenChar(int c);

    @Override
    public final boolean incrementToken() {
        StringBuilder builder = new StringBuilder();
        try {
            int c;
            while ((c = input.read()) != -1) {
                if (isTokenChar(c)) {
                    builder.append((char) c);
                } else if (!builder.isEmpty()) {
                    break;
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        term = builder.toString();
        return !term.isEmpty();
    }

    @Override
    public final String getTerm() {
        return term;
    }
}
