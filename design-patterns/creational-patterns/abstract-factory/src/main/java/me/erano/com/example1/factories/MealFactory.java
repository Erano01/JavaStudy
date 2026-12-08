package me.erano.com.example1.factories;

import me.erano.com.example1.products.Dessert;
import me.erano.com.example1.products.MainCourse;
import me.erano.com.example1.products.Soup;

public interface MealFactory {
    Soup createSoup();
    MainCourse createMainCourse();
    Dessert createDessert();
}
