package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

import java.io.Reader;

// org.apache.lucene.analysis.Tokenizer -> zincirin başı, metni okur
public abstract class Tokenizer extends TokenStream {

    protected Reader input;

    public final void setReader(Reader input) {
        this.input = input;
    }
}
