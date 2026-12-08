package me.erano.com.example3.factory;

import me.erano.com.example3.product.Ironclad;
import me.erano.com.example3.product.LandUnit;
import me.erano.com.example3.product.NavalUnit;
import me.erano.com.example3.product.Rifleman;

public class IndustrialAgeUnitFactory extends UnitFactory{

	@Override
	public NavalUnit createNavalUnit() {
		return new Ironclad();
	}

	@Override
	public LandUnit createLandUnit() {
		return new Rifleman();
	}

	
}
