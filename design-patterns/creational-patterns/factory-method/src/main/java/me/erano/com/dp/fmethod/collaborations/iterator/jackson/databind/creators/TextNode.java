package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators;

// ConcreteCreator -> com.fasterxml.jackson.databind.node.TextNode
// Hiçbir factory method'u override etmez: çocuğu yoktur, boş iterator varsayılanı yeterlidir.
public class TextNode extends JsonNode {

    private final String value;

    public TextNode(String value) {
        this.value = value;
    }

    @Override
    public String asText() {
        return value;
    }
}
