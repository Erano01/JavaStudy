package me.erano.com.builder.classic.gof.rtf;

import me.erano.com.builder.classic.gof.rtf.product.TeXText;

// ConcreteBuilder -> bütün istekleri işler, stil bilgisini de korur
public class TeXConverter extends TextConverter {

    private final TeXText texText = new TeXText();

    @Override
    public void convertCharacter(char c) {
        texText.append(c);
    }

    @Override
    public void convertFontChange(String font) {
        texText.append("\\font{" + font + "}");
    }

    @Override
    public void convertParagraph() {
        texText.appendParagraph();
    }

    public TeXText getTeXText() {
        return texText;
    }
}
