package me.erano.com.dp.afactory.inheritance.gof.widget;

import me.erano.com.dp.afactory.inheritance.gof.widget.factories.WidgetFactory;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.ScrollBar;
import me.erano.com.dp.afactory.inheritance.gof.widget.products.Window;

// we have 2 different class hierarchy for 2 product.
// product 1 -> Window (PMWindow, MotifWindow)
// product 2 -> ScrollBar (PMScrollBar, MotifScrollBar)

public class Client {
    private Window window;
    private ScrollBar scrollBar;

    public Client(WidgetFactory factory) {
        this.window = factory.createWindow();
        this.scrollBar = factory.createScrollBar();
    }

    public void renderUI() {
        window.create();
        scrollBar.create();
    }
}
