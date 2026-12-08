package me.erano.com.gof.drawing;

//class adapter -> kitapta bunun adı da TextShape. TextView'i içermek yerine ondan miras alır.
public class TextShapeClassAdapter extends TextView implements Shape {

	@Override
	public String boundingBox() {
		return getExtent();
	}

	@Override
	public String createManipulator() {
		return "TextShapeClassAdapter returns TextManipulator!";
	}
}
