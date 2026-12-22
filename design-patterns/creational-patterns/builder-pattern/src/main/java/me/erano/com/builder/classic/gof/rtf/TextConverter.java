package me.erano.com.builder.classic.gof.rtf;

// Builder -> operasyonlar bilerek boş, alt sınıflar yalnızca ilgilendiklerini override eder
// Sonucu veren metot burada değildir: ASCIIText, TeXText ve TextWidget'ın ortak bir tipi yoktur.
// Client hangi ConcreteBuilder'ı verdiğini bildiği için sonucu ondan alır. (MazeBuilder'da tek product olduğu için getMaze() vardır)
public abstract class TextConverter {

    public void convertCharacter(char c) {
    }

    // Sadeleştirme: kitapta parametre Font tipindedir
    public void convertFontChange(String font) {
    }

    public void convertParagraph() {
    }
}
