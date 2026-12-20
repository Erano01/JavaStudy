package me.erano.com.dp.fmethod.classic.gof.manipulator.products;

import me.erano.com.dp.fmethod.classic.gof.manipulator.creators.TextFigure;

// ConcreteProduct -> metni germek satır aralığını değiştirir
public class TextManipulator implements Manipulator {

    private final TextFigure figure;
    private int draggedLineSpacing;

    public TextManipulator(TextFigure figure) {
        this.figure = figure;
    }

    @Override
    public void downClick() {
        draggedLineSpacing = figure.getLineSpacing();
    }

    // Sadeleştirme: her drag satır aralığını 1 artırır
    @Override
    public void drag() {
        draggedLineSpacing++;
    }

    @Override
    public void upClick() {
        System.out.println("TextFigure line spacing: " + figure.getLineSpacing() + " -> " + draggedLineSpacing);
        figure.setLineSpacing(draggedLineSpacing);
    }
}
