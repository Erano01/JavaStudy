package me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.creators;

import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.TokenStream;
import me.erano.com.dp.fmethod.collaborations.strategy.lucene.analysis.products.TokenStreamComponents;

// Creator + Context -> org.apache.lucene.analysis.Analyzer
// Metni token'lara böler. İki karar birbirinden bağımsız değişir:
//   NE yaratılacak             -> factory method (inheritance)
//   NE ZAMAN yeniden yaratılacak -> ReuseStrategy (composition)
// Spring örneğinden farkı: strategy yaratma işini yapmaz, factory method'un çağrılıp çağrılmayacağını belirler.
public abstract class Analyzer {

    private final ReuseStrategy reuseStrategy;

    // Component'ler state tutar, bu yüzden thread başına saklanır (gerçekte CloseableThreadLocal).
    // İçinde ne olduğunu sadece strategy bilir.
    private final ThreadLocal<Object> storedValue = new ThreadLocal<>();

    protected Analyzer() {
        this(GLOBAL_REUSE_STRATEGY);
    }

    protected Analyzer(ReuseStrategy reuseStrategy) {
        this.reuseStrategy = reuseStrategy;
    }

    // Factory method'u kullanan iş mantığı
    public final TokenStream tokenStream(String fieldName, Reader reader) {
        TokenStreamComponents components = reuseStrategy.getReusableComponents(this, fieldName);
        if (components == null) {
            components = createComponents(fieldName);
            reuseStrategy.setReusableComponents(this, fieldName, components);
        }
        components.setReader(reader);
        return components.getTokenStream();
    }

    // factory method
    protected abstract TokenStreamComponents createComponents(String fieldName);

    // Strategy -> gerçekte de Analyzer'ın içindedir
    public abstract static class ReuseStrategy {

        // null -> tekrar kullanılacak component yok, factory method çağrılır
        public abstract TokenStreamComponents getReusableComponents(Analyzer analyzer, String fieldName);

        public abstract void setReusableComponents(Analyzer analyzer, String fieldName, TokenStreamComponents components);

        protected final Object getStoredValue(Analyzer analyzer) {
            return analyzer.storedValue.get();
        }

        protected final void setStoredValue(Analyzer analyzer, Object value) {
            analyzer.storedValue.set(value);
        }
    }

    // ConcreteStrategy -> bütün alanlar aynı component'i paylaşır.
    // createComponents() fieldName'e göre farklı product dönüyorsa yanlış seçimdir.
    public static final ReuseStrategy GLOBAL_REUSE_STRATEGY = new ReuseStrategy() {

        @Override
        public TokenStreamComponents getReusableComponents(Analyzer analyzer, String fieldName) {
            return (TokenStreamComponents) getStoredValue(analyzer);
        }

        @Override
        public void setReusableComponents(Analyzer analyzer, String fieldName, TokenStreamComponents components) {
            setStoredValue(analyzer, components);
        }
    };

    // ConcreteStrategy -> alan başına bir component
    public static final ReuseStrategy PER_FIELD_REUSE_STRATEGY = new ReuseStrategy() {

        @Override
        public TokenStreamComponents getReusableComponents(Analyzer analyzer, String fieldName) {
            Map<String, TokenStreamComponents> componentsPerField = componentsPerField(analyzer);
            return componentsPerField != null ? componentsPerField.get(fieldName) : null;
        }

        @Override
        public void setReusableComponents(Analyzer analyzer, String fieldName, TokenStreamComponents components) {
            Map<String, TokenStreamComponents> componentsPerField = componentsPerField(analyzer);
            if (componentsPerField == null) {
                componentsPerField = new HashMap<>();
                setStoredValue(analyzer, componentsPerField);
            }
            componentsPerField.put(fieldName, components);
        }

        @SuppressWarnings("unchecked")
        private Map<String, TokenStreamComponents> componentsPerField(Analyzer analyzer) {
            return (Map<String, TokenStreamComponents>) getStoredValue(analyzer);
        }
    };
}
