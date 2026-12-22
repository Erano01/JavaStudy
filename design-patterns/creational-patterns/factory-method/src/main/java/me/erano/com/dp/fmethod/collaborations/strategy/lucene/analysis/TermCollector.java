package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators.Analyzer;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.TokenStream;

// Client -> Lucene'de bu işi IndexWriter yapar: her belgenin her alanı için tokenStream() çağırır
public class TermCollector {

    private final Analyzer analyzer;

    public TermCollector(Analyzer analyzer) {
        this.analyzer = analyzer;
    }

    public List<String> collect(String fieldName, String text) {
        List<String> terms = new ArrayList<>();
        TokenStream stream = analyzer.tokenStream(fieldName, new StringReader(text));
        while (stream.incrementToken()) {
            terms.add(stream.getTerm());
        }
        return terms;
    }
}
