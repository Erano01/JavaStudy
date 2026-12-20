package me.erano.com.dp.fmethod.classic.gof.manipulator.creators;

import me.erano.com.dp.fmethod.classic.gof.manipulator.products.Manipulator;

// Creator
public abstract class Figure {

    // factory method -> client çağırdığı için public
    // İki paralel hiyerarşiyi (Figure - Manipulator) birbirine bağlar.
    public abstract Manipulator createManipulator();
}
