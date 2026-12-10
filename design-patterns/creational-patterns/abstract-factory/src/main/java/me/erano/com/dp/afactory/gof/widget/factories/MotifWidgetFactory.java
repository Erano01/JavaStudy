package me.erano.com.dp.afactory.gof.widget.factories;

import me.erano.com.dp.afactory.gof.widget.products.MotifScrollBar;
import me.erano.com.dp.afactory.gof.widget.products.MotifWindow;
import me.erano.com.dp.afactory.gof.widget.products.ScrollBar;
import me.erano.com.dp.afactory.gof.widget.products.Window;

//Concrete factory.
public class MotifWidgetFactory implements WidgetFactory {
    @Override
    public Window createWindow() {
        return new MotifWindow();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new MotifScrollBar();
    }
}