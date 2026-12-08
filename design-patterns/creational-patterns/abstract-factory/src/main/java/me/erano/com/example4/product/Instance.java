package me.erano.com.example4.product;

public interface Instance {
	enum Capacity{MICRO,SMALL,LARGE}
	
	void start();
	void stop();
	void attachStorage(Storage storage);
}
