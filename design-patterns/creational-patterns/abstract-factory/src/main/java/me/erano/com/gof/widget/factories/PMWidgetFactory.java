package me.erano.com.gof.widget.factories;

import me.erano.com.gof.widget.products.PMScrollBar;
import me.erano.com.gof.widget.products.PMWindow;
import me.erano.com.gof.widget.products.ScrollBar;
import me.erano.com.gof.widget.products.Window;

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
