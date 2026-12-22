package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators;

import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.LetterTokenizer;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.LowerCaseFilter;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.TokenStreamComponents;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.Tokenizer;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.WhitespaceTokenizer;

// ConcreteCreator -> Lucene'de yoktur, uygulamanın yazdığı analyzer'ı temsil eder
// Product fieldName'e göre değişir: "sku" olduğu gibi kalmalı, diğer alanlar küçük harfe çevrilir.
// Doğru strategy PER_FIELD'dır, GLOBAL'in neyi bozduğu görülsün diye dışarıdan alınır.
public class ProductAnalyzer extends Analyzer {

    public ProductAnalyzer(ReuseStrategy reuseStrategy) {
        super(reuseStrategy);
    }

    @Override
    protected TokenStreamComponents createComponents(String fieldName) {
        System.out.println("  createComponents(" + fieldName + ")");
        if (fieldName.equals("sku")) {
            return new TokenStreamComponents(new WhitespaceTokenizer());
        }
        Tokenizer source = new LetterTokenizer();
        return new TokenStreamComponents(source, new LowerCaseFilter(source));
    }
}
