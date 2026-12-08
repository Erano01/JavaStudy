package me.erano.com.gof.manipulator.creator;

import me.erano.com.gof.manipulator.product.Manipulator;
import me.erano.com.gof.manipulator.product.TextManipulator;

//abstract creator.
public class TextFigure extends Figure{

	//overriding factory method.
	@Override
	public Manipulator createManipulator() {
		return new TextManipulator();
	}

	
}
