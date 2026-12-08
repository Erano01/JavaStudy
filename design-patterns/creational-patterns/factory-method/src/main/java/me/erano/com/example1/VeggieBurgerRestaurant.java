package me.erano.com.example1;

import me.erano.com.example1.product.Burger;
import me.erano.com.example1.product.VeggieBurger;

//Concrete Creator
public class VeggieBurgerRestaurant extends Restaurant{

	//Overriding factory method
	@Override
	public Burger createBurger() {
		return new VeggieBurger();
	}

	
}
