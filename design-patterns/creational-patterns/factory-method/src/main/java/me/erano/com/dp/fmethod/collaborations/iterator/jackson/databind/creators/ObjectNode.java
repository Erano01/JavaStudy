package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

// ConcreteCreator -> com.fasterxml.jackson.databind.node.ObjectNode
// Üç factory method'u da override eder, üçü de aynı map'in farklı görünümlerinden iterator alır.
public class ObjectNode extends JsonNode {

    // Alanların JSON'daki sırası korunsun diye LinkedHashMap
    private final Map<String, JsonNode> children = new LinkedHashMap<>();

    public ObjectNode set(String fieldName, JsonNode value) {
        children.put(fieldName, value);
        return this;
    }

    public ObjectNode put(String fieldName, String value) {
        return set(fieldName, new TextNode(value));
    }

    public ObjectNode put(String fieldName, int value) {
        return set(fieldName, new IntNode(value));
    }

    // factory method -> product: LinkedHashMap'in anahtar iterator'ı
    @Override
    public Iterator<String> fieldNames() {
        return children.keySet().iterator();
    }

    // factory method -> product: LinkedHashMap'in değer iterator'ı
    @Override
    public Iterator<JsonNode> elements() {
        return children.values().iterator();
    }

    // factory method -> product: LinkedHashMap'in entry iterator'ı
    @Override
    public Iterator<Map.Entry<String, JsonNode>> fields() {
        return children.entrySet().iterator();
    }

    @Override
    public int size() {
        return children.size();
    }

    @Override
    public String asText() {
        return "";
    }
}
