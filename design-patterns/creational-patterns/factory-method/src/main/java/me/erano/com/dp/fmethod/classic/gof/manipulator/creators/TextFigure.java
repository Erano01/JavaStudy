package me.erano.com.dp.fmethod.classic.gof.manipulator.creators;

import me.erano.com.dp.fmethod.classic.gof.manipulator.products.Manipulator;
import me.erano.com.dp.fmethod.classic.gof.manipulator.products.TextManipulator;

// ConcreteCreator
public class TextFigure extends Figure {

    private int lineSpacing = 1;

    @Override
    public Manipulator createManipulator() {
        return new TextManipulator(this);
    }

    public int getLineSpacing() {
        return lineSpacing;
    }

    public void setLineSpacing(int lineSpacing) {
        this.lineSpacing = lineSpacing;
    }
}
