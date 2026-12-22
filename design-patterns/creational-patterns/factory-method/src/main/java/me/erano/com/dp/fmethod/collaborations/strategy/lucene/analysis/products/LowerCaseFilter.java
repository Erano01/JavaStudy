package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

import java.util.Locale;

// org.apache.lucene.analysis.LowerCaseFilter -> başka bir TokenStream'i sarar (Decorator)
// Sadeleştirme: gerçekte arada TokenFilter üst sınıfı vardır.
public final class LowerCaseFilter extends TokenStream {

    private final TokenStream input;

    public LowerCaseFilter(TokenStream input) {
        this.input = input;
    }

    @Override
    public boolean incrementToken() {
        return input.incrementToken();
    }

    @Override
    public String getTerm() {
        return input.getTerm().toLowerCase(Locale.ROOT);
    }
}
