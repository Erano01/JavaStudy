package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products;

// org.apache.lucene.analysis.TokenStream
// Sadeleştirme: gerçekte token'ın metni attribute nesnelerinden (CharTermAttribute) okunur; reset/end/close adımları vardır.
public abstract class TokenStream {

    // Sonraki token'a geçer, kalmadıysa false döner
    public abstract boolean incrementToken();

    public abstract String getTerm();
}
