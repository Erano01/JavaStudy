package me.erano.com.gof.manipulator.creator;

import me.erano.com.gof.manipulator.product.LineManipulator;
import me.erano.com.gof.manipulator.product.Manipulator;

//concrete creator.
public class LineFigure extends Figure{

	//overriding factory method
	@Override
	public Manipulator createManipulator() {
		return new LineManipulator();
	}

	

	
}
