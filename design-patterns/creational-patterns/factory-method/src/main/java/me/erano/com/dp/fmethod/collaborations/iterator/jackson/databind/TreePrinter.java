package me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind;

import me.erano.com.dp.fmethod.collaborations.iterator.jackson.databind.creators.JsonNode;

// Client -> Jackson'da karşılığı yok, ağacı gezen kullanıcı kodu
// Node'un tipini hiç sormaz. Değer node'ları boş iterator döndüğü için özyineleme kendiliğinden biter.
// elements() alan adlarını vermez, bu yüzden object'lerin altında sadece değerler görünür.
public class TreePrinter {

    public static void print(JsonNode node) {
        print(node, "  ");
    }

    private static void print(JsonNode node, String indent) {
        System.out.println(indent + node.getClass().getSimpleName() + " " + node.asText());
        for (JsonNode child : node) {
            print(child, indent + "  ");
        }
    }
}
