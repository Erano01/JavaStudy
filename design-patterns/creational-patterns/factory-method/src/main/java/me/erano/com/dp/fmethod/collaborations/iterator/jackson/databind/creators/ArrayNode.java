package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// ConcreteCreator -> com.fasterxml.jackson.databind.node.ArrayNode
// Sadece elements()'i override eder, fieldNames() ve fields() boş kalır.
public class ArrayNode extends JsonNode {

    private final List<JsonNode> children = new ArrayList<>();

    public ArrayNode add(JsonNode value) {
        children.add(value);
        return this;
    }

    public ArrayNode add(String value) {
        return add(new TextNode(value));
    }

    public ArrayNode add(int value) {
        return add(new IntNode(value));
    }

    // factory method -> product: ArrayList'in iterator'ı
    @Override
    public Iterator<JsonNode> elements() {
        return children.iterator();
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
