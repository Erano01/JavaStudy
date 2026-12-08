package me.erano.com.example2;


import me.erano.com.example2.products.GPU;
import me.erano.com.example2.products.Monitor;

//Abstract Factory
public abstract class Company {

    public abstract GPU createGpu();

    public abstract Monitor createMonitor();

}