package me.erano.com.dp.afactory.classic.gof.widget.products;

//concrete product
public class PMScrollBar implements ScrollBar{

	@Override
    public void create() {
        System.out.println("Creating a Presentation Manager style ScrollBar");
    }
}
