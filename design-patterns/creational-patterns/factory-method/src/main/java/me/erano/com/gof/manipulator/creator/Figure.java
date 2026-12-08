package me.erano.com.gof.manipulator.creator;

import me.erano.com.gof.manipulator.product.Manipulator;

//abstract creator.
public abstract class Figure {

	//factory method
	public abstract Manipulator createManipulator();
}
