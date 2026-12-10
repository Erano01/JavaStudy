package me.erano.com.dp.af.gof.widget.factories;

import me.erano.com.dp.af.gof.widget.products.ScrollBar;
import me.erano.com.dp.af.gof.widget.products.Window;

//Abstract Factory
public interface WidgetFactory {
    Window createWindow();
    ScrollBar createScrollBar();
}
