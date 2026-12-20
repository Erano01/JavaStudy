package me.erano.com.dp.fmethod.classic.gof.manipulator.products;

import me.erano.com.dp.fmethod.classic.gof.manipulator.creators.LineFigure;

// ConcreteProduct -> çizgiyi germek uç noktasını taşır
public class LineManipulator implements Manipulator {

    private final LineFigure figure;
    private int draggedEndpoint;

    public LineManipulator(LineFigure figure) {
        this.figure = figure;
    }

    @Override
    public void downClick() {
        draggedEndpoint = figure.getEndpoint();
    }

    // Sadeleştirme: her drag 5 birim ilerletir
    @Override
    public void drag() {
        draggedEndpoint += 5;
    }

    @Override
    public void upClick() {
        System.out.println("LineFigure endpoint: " + figure.getEndpoint() + " -> " + draggedEndpoint);
        figure.setEndpoint(draggedEndpoint);
    }
}
