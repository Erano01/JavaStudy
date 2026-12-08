package me.erano.com.gof.window.implementor;

//Concrete Implementor
public class XWindowImp implements WindowImp{

	@Override
	public void devDrawText() {
		System.out.println("XWindowImp: XDrawString");
		
	}

	@Override
	public void devDrawLine() {
		System.out.println("XWindowImp: XDrawLine");
		
	}

	
}
