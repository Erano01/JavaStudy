package me.erano.com.builder.classic.gof.rtf.product;

// Product
// Sadeleştirme: kitapta gerçek bir arayüz nesnesidir, burada sadece metni tutar.
public class TextWidget {

    private final StringBuilder content = new StringBuilder();

    public void append(char c) {
        content.append(c);
    }

    public void append(String text) {
        content.append(text);
    }

    public void appendParagraph() {
        content.append("\n");
    }

    @Override
    public String toString() {
        return content.toString();
    }
}
