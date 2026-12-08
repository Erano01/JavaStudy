package me.erano.com.gof.widget.products;

//Concrete product
public class MotifWindow implements Window{

	@Override
    public void create() {
        System.out.println("Creating a Motif style Window");
    }
}
