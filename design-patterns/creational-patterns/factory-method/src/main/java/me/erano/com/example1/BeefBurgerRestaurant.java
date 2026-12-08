package me.erano.com.example1;

import me.erano.com.example1.product.BeefBurger;
import me.erano.com.example1.product.Burger;

//Concrete Creator
public class BeefBurgerRestaurant extends Restaurant{

	//Overriding factory method
	@Override
	public Burger createBurger() {
		return new BeefBurger();
	}

	
}
