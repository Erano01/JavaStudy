package me.erano.com.gof.widget.factories;

import me.erano.com.gof.widget.products.ScrollBar;
import me.erano.com.gof.widget.products.Window;

//Abstract Factory
public interface WidgetFactory {
    Window createWindow();
    ScrollBar createScrollBar();
}
