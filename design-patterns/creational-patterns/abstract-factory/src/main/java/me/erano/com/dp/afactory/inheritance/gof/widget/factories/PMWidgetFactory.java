package me.erano.com.dp.afactory.inheritance.gof.widget.factories;

import me.erano.com.dp.afactory.inheritance.gof.widget.products.PMScrollBar;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.PMWindow;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.ScrollBar;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.Window;

//Concrete Factory.
public class PMWidgetFactory implements WidgetFactory {
    @Override
    public Window createWindow() {
        return new PMWindow();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new PMScrollBar();
    }
}
