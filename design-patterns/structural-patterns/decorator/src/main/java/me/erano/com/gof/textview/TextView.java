package me.erano.com.gof.textview;

//Concrete Component
public class TextView implements VisualComponent {
    @Override
    public void draw() {
        System.out.println("Drawing TextView");
    }
}
