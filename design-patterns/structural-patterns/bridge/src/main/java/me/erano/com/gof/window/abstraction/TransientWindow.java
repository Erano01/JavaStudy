package me.erano.com.gof.window.abstraction;

import me.erano.com.gof.window.implementor.WindowImp;

//RefinedAbstraction
public class TransientWindow extends Window{

	public TransientWindow(WindowImp windowImp) {
		super(windowImp);
	}

	@Override
	public void drawText() {
		windowImp.devDrawText();
		
	}

	@Override
	public void drawRect() {
		windowImp.devDrawLine();
	}
	
}
