package me.erano.com.builder.classic.gof.rtf;

import java.util.ArrayList;
import java.util.List;

// Director -> metni ayrıştırır, neye dönüştürüldüğünü bilmez
// Sonucu da döndürmez, client onu ConcreteBuilder'dan alır.
public class RTFReader {

    private final TextConverter builder;

    public RTFReader(TextConverter builder) {
        this.builder = builder;
    }

    public void parseRTF(String rtf) {
        for (Token token : tokenize(rtf)) {
            switch (token.type()) {
                case CHAR -> builder.convertCharacter(token.value().charAt(0));
                case FONT -> builder.convertFontChange(token.value());
                case PARA -> builder.convertParagraph();
            }
        }
    }

    // Kitap bu kısmı vermiyor.
    // Sadeleştirme: sadece \\par ve \\f tanınır. Gerçek RTF'te font adı değil, font tablosundaki numara yazar (\\f0).
    private List<Token> tokenize(String rtf) {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        while (i < rtf.length()) {
            char c = rtf.charAt(i++);
            if (c != '\\') {
                tokens.add(new Token(Token.Type.CHAR, String.valueOf(c)));
                continue;
            }
            int start = i;
            while (i < rtf.length() && Character.isLetter(rtf.charAt(i))) {
                i++;
            }
            String word = rtf.substring(start, i);
            // Kontrol kelimesinden sonraki tek boşluk ayraçtır, metne dahil değildir
            if (i < rtf.length() && rtf.charAt(i) == ' ') {
                i++;
            }
            if (word.equals("par")) {
                tokens.add(new Token(Token.Type.PARA, ""));
            } else if (word.startsWith("f")) {
                tokens.add(new Token(Token.Type.FONT, word.substring(1)));
            } else {
                throw new IllegalArgumentException("Unknown control word: " + word);
            }
        }
        return tokens;
    }
}
