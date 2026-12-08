package me.erano.com.gof.drawing;

//this class is optional
public class Line implements Shape{

	@Override
	public String boundingBox() {
		return "Line bounding box";
	}

	@Override
	public String createManipulator() {
		return "Line created Manipulator";
	}

	
}
