package me.erano.com.dp.afactory.classic.gof.widget.factories;

import me.erano.com.dp.afactory.classic.gof.widget.products.ScrollBar;
import me.erano.com.dp.afactory.classic.gof.widget.products.Window;

//Abstract Factory
public interface WidgetFactory {
    Window createWindow();
    ScrollBar createScrollBar();
}
