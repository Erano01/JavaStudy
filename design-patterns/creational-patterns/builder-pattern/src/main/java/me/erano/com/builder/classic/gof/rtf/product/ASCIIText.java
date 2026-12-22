package me.erano.com.builder.classic.gof.rtf.product;

// Product
public class ASCIIText {

    private final StringBuilder content = new StringBuilder();

    public void append(char c) {
        content.append(c);
    }

    @Override
    public String toString() {
        return content.toString();
    }
}
