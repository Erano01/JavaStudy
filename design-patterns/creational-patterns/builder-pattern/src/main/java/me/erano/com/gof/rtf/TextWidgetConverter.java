package me.erano.com.gof.rtf;

import me.erano.com.gof.rtf.product.TextWidget;

//Concrete Builder
public class TextWidgetConverter implements TextConverter {
	private TextWidget textWidget = new TextWidget();

	@Override
	public void convertCharacter(char c) {
		textWidget.append(c);
	}

	@Override
	public void convertParagraph() {
		textWidget.appendParagraph();
	}

	@Override
	public void convertFontChange(String font) {
		textWidget.append(String.format("[Font:%s]", font)); // Simplified handling
	}

	@Override
	public TextWidget getResult() {
		return textWidget;
	}
}
