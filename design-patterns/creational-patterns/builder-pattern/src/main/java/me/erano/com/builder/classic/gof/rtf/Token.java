package me.erano.com.builder.classic.gof.rtf;

// RTFReader'ın metinden ayırdığı parça
public record Token(Type type, String value) {

    public enum Type {
        CHAR, FONT, PARA
    }
}
