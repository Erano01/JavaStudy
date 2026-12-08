package me.erano.com.gof.view;

// ConcreteClass
public class MyView extends View {

    @Override
    protected void doDisplay() {
        System.out.println("Rendering the contents of MyView");
    }
}
