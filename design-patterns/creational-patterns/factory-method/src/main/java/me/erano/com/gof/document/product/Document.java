package me.erano.com.gof.document.product;

//Our Product interface
public interface Document {

	void open();
	
	void close();
	
	void save();
	
	void revert();
}
