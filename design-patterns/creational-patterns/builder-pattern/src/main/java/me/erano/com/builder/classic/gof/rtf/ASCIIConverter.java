package me.erano.com.builder.classic.gof.rtf;

import me.erano.com.builder.classic.gof.rtf.product.ASCIIText;

// ConcreteBuilder -> düz metin dışındaki istekleri yok sayar
public class ASCIIConverter extends TextConverter {

    private final ASCIIText asciiText = new ASCIIText();

    @Override
    public void convertCharacter(char c) {
        asciiText.append(c);
    }

    public ASCIIText getASCIIText() {
        return asciiText;
    }
}
