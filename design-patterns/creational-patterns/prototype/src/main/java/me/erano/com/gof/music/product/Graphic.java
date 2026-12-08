package me.erano.com.gof.music.product;

//Abstract Prototype
public interface Graphic extends Cloneable{

	Graphic clone() throws CloneNotSupportedException;

	
	
}
