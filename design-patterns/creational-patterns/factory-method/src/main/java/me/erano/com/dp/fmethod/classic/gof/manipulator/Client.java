package me.erano.com.dp.fmethod.classic.gof.manipulator;

import me.erano.com.dp.fmethod.classic.gof.manipulator.creators.Figure;
import me.erano.com.dp.fmethod.classic.gof.manipulator.products.Manipulator;

// Factory method'u burada Creator değil, client çağırır.
// Figure'a hangi Manipulator'ın uyduğunu bilmez.
public class Client {

    public void manipulate(Figure figure) {
        Manipulator manipulator = figure.createManipulator();
        manipulator.downClick();
        manipulator.drag();
        manipulator.drag();
        manipulator.upClick();
    }
}
