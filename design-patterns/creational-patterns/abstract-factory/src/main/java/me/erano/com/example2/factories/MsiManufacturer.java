package me.erano.com.example2.factories;

import me.erano.com.example2.Company;
import me.erano.com.example2.products.GPU;
import me.erano.com.example2.products.Monitor;
import me.erano.com.example2.products.MsiGPU;
import me.erano.com.example2.products.MsiMonitor;

//Concrete Factory
public class MsiManufacturer extends Company {

    @Override
    public GPU createGpu() {
        return new MsiGPU();
    }

    @Override
    public Monitor createMonitor() {
        return new MsiMonitor();
    }

}
