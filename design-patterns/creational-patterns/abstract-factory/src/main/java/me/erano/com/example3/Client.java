package me.erano.com.example3;

import me.erano.com.example3.factory.UnitFactory;
import me.erano.com.example3.product.LandUnit;
import me.erano.com.example3.product.NavalUnit;

public class Client {

	private LandUnit landUnit;
	private NavalUnit navalUnit;
	
	public Client(UnitFactory unitFactory) {
		this.landUnit=unitFactory.createLandUnit();
		this.navalUnit=unitFactory.createNavalUnit();
	}
	
	public void renderGame() {
        landUnit.walk();
        navalUnit.swim();
    }
}
