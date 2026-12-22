package me.erano.com.builder.classic.gof.rtf.product;

// Product
public class TeXText {

    private final StringBuilder content = new StringBuilder();

    public void append(char c) {
        content.append(c);
    }

    public void append(String text) {
        content.append(text);
    }

    public void appendParagraph() {
        content.append("\\par\n");
    }

    @Override
    public String toString() {
        return content.toString();
    }
}
