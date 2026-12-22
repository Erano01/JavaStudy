package me.erano.com.builder.classic.gof.rtf;

import me.erano.com.builder.classic.gof.rtf.product.TextWidget;

// ConcreteBuilder -> bütün istekleri işler, kullanıcının görüp düzenleyebileceği bir arayüz nesnesi kurar
public class TextWidgetConverter extends TextConverter {

    private final TextWidget textWidget = new TextWidget();

    @Override
    public void convertCharacter(char c) {
        textWidget.append(c);
    }

    @Override
    public void convertFontChange(String font) {
        textWidget.append("[Font:" + font + "]");
    }

    @Override
    public void convertParagraph() {
        textWidget.appendParagraph();
    }

    public TextWidget getTextWidget() {
        return textWidget;
    }
}
