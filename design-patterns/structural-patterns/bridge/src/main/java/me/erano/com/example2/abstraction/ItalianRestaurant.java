package me.erano.com.example2.abstraction;

import me.erano.com.example2.implementator.Pizza;

//Redefined Abstraction
public class ItalianRestaurant extends Restaurant {

	
	// normally we have this Pizza field inside of redefined abstraction class.
    public ItalianRestaurant(Pizza pizza) {
        super(pizza);
    }

    @Override
    public void addToppings() {
        pizza.setToppings("-");
    }

    @Override
    public void addSauce() {
        pizza.setSauce("Oil");
    }

    @Override
    public void makeCrust() {
        pizza.setCrust("Thin");
    }

}
