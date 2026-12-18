package me.erano.com.dp.afactory.inheritance.gof.widget.factories;

import me.erano.com.dp.afactory.inheritance.gof.widget.products.ScrollBar;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.Window;

//Abstract Factory
public interface WidgetFactory {
    Window createWindow();
    ScrollBar createScrollBar();
}
