package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

// Creator -> com.fasterxml.jackson.databind.JsonNode (Jackson 2.13 kaynağına göre)
// Factory method'ların varsayılanı boş iterator'dır (Null Object): değer node'larının çocuğu yoktur.
// Böylece ağacı gezen kod "bu node array mi, object mi, değer mi?" diye sormak zorunda kalmaz.
// Product'lar JDK'nın kendi iterator'larıdır (ArrayList'in, LinkedHashMap'in), ayrı product sınıfı yoktur.
// Sadeleştirme: gerçekte araya BaseJsonNode, ContainerNode ve ValueNode girer.
public abstract class JsonNode implements Iterable<JsonNode> {

    // factory method -> object ise alan adları
    public Iterator<String> fieldNames() {
        return Collections.emptyIterator(); // gerçekte ClassUtil.emptyIterator()
    }

    // factory method -> array ise elemanlar, object ise değerler (alan adları olmadan)
    public Iterator<JsonNode> elements() {
        return Collections.emptyIterator();
    }

    // factory method -> object ise alan adı ve değer çiftleri
    public Iterator<Map.Entry<String, JsonNode>> fields() {
        return Collections.emptyIterator();
    }

    // Dışarıya açılan kapı sabittir, değişen kısım elements()'tir.
    // for-each ve Iterable'dan gelen forEach(), spliterator() buradan geçer.
    @Override
    public final Iterator<JsonNode> iterator() {
        return elements();
    }

    public int size() {
        return 0;
    }

    // Değer node'ları değerini, container'lar boş metin döner
    public abstract String asText();
}
