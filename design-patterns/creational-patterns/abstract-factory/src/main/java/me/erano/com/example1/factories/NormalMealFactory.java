package me.erano.com.example1.factories;

import me.erano.com.example1.products.Dessert;
import me.erano.com.example1.products.MainCourse;
import me.erano.com.example1.products.NormalDessert;
import me.erano.com.example1.products.NormalMainCourse;
import me.erano.com.example1.products.NormalSoup;
import me.erano.com.example1.products.Soup;

public class NormalMealFactory implements MealFactory {
    public Soup createSoup() {
        return new NormalSoup();
    }
    public MainCourse createMainCourse() {
        return new NormalMainCourse();
    }
    public Dessert createDessert() {
        return new NormalDessert();
    }
}
