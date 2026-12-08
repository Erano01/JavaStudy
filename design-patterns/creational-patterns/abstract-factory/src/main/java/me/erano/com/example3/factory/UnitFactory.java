package me.erano.com.example3.factory;

import me.erano.com.example3.product.LandUnit;
import me.erano.com.example3.product.NavalUnit;

public abstract class UnitFactory {

	public abstract NavalUnit createNavalUnit();
	public abstract LandUnit createLandUnit();
}
