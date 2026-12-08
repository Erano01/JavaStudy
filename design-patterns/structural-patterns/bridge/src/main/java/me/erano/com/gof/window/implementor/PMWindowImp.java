package me.erano.com.gof.window.implementor;

//Concrete Implementor
public class PMWindowImp implements WindowImp{

	@Override
	public void devDrawText() {
		System.out.println("PMWindowImp: drawing text");
		
	}

	@Override
	public void devDrawLine() {
		System.out.println("PMWindowImp: drawing line");
		
	}

	
}
