package me.erano.com.example2.factories;

import me.erano.com.example2.Company;
import me.erano.com.example2.products.AsusGPU;
import me.erano.com.example2.products.AsusMonitor;
import me.erano.com.example2.products.GPU;
import me.erano.com.example2.products.Monitor;

//Concrete Factory
public class AsusManufacturer extends Company {

    @Override
    public GPU createGpu() {
        return new AsusGPU();
    }

    @Override
    public Monitor createMonitor() {
        return new AsusMonitor();
    }

}
