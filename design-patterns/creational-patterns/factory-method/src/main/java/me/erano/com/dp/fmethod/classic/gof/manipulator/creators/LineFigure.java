package me.erano.com.dp.fmethod.classic.gof.manipulator.creators;

import me.erano.com.dp.fmethod.classic.gof.manipulator.products.LineManipulator;
import me.erano.com.dp.fmethod.classic.gof.manipulator.products.Manipulator;

// ConcreteCreator
public class LineFigure extends Figure {

    private int endpoint = 10;

    @Override
    public Manipulator createManipulator() {
        return new LineManipulator(this);
    }

    public int getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(int endpoint) {
        this.endpoint = endpoint;
    }
}
