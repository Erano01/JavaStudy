package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

import java.io.Reader;

// Product -> org.apache.lucene.analysis.Analyzer.TokenStreamComponents (gerçekte Analyzer'ın içindedir)
// Zincirin iki ucu: metin source'a verilir, token'lar sink'ten okunur.
public final class TokenStreamComponents {

    private final Tokenizer source;
    private final TokenStream sink;

    public TokenStreamComponents(Tokenizer source, TokenStream sink) {
        this.source = source;
        this.sink = sink;
    }

    public TokenStreamComponents(Tokenizer tokenizer) {
        this(tokenizer, tokenizer);
    }

    // Tekrar kullanımı mümkün kılan metot: zincir aynı kalır, sadece metin değişir
    public void setReader(Reader reader) {
        source.setReader(reader);
    }

    public TokenStream getTokenStream() {
        return sink;
    }
}
