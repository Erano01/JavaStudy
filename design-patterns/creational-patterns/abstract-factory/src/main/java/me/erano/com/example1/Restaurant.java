package me.erano.com.example1;

import me.erano.com.example1.factories.MealFactory;
import me.erano.com.example1.products.Dessert;
import me.erano.com.example1.products.MainCourse;
import me.erano.com.example1.products.Soup;

public class Restaurant {
    private Soup soup;
    private MainCourse mainCourse;
    private Dessert dessert;

    public Restaurant(MealFactory factory) {
        soup = factory.createSoup();
        mainCourse = factory.createMainCourse();
        dessert = factory.createDessert();
    }

    public void serveMeal() {
        soup.prepare();
        mainCourse.prepare();
        dessert.prepare();
    }

}
