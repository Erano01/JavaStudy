package me.erano.com.gof.window.abstraction;

import me.erano.com.gof.window.implementor.WindowImp;

//Abstraction
public abstract class Window {

	//maintains a reference to an object oftype Implementor.
	protected WindowImp windowImp;
	
	protected Window(WindowImp windowImp) {
		this.windowImp = windowImp;
	}
	
	public abstract void drawText();
	public abstract void drawRect();
}
