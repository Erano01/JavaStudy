package me.erano.com.dp.af.gof.widget.factories;

import me.erano.com.dp.af.gof.widget.products.PMScrollBar;
import me.erano.com.dp.af.gof.widget.products.PMWindow;
import me.erano.com.dp.af.gof.widget.products.ScrollBar;
import me.erano.com.dp.af.gof.widget.products.Window;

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
