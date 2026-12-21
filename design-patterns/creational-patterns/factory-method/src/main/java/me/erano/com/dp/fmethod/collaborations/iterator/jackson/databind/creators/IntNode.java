package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators;

// ConcreteCreator -> com.fasterxml.jackson.databind.node.IntNode
// TextNode gibi varsayılanları kullanır.
public class IntNode extends JsonNode {

    private final int value;

    public IntNode(int value) {
        this.value = value;
    }

    @Override
    public String asText() {
        return String.valueOf(value);
    }
}
