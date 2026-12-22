package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators;

import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.TokenStreamComponents;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.WhitespaceTokenizer;

// ConcreteCreator -> org.apache.lucene.analysis.core.WhitespaceAnalyzer
// fieldName'e bakmaz, varsayılan GLOBAL_REUSE_STRATEGY yeterlidir.
public final class WhitespaceAnalyzer extends Analyzer {

    @Override
    protected TokenStreamComponents createComponents(String fieldName) {
        System.out.println("  createComponents(" + fieldName + ")");
        return new TokenStreamComponents(new WhitespaceTokenizer());
    }
}
