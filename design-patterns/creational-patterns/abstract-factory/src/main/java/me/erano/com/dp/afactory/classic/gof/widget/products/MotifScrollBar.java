package me.erano.com.dp.afactory.classic.gof.widget.products;

//concrete product
public class MotifScrollBar implements ScrollBar{

	@Override
    public void create() {
        System.out.println("Creating a Motif style ScrollBar");
    }
}
