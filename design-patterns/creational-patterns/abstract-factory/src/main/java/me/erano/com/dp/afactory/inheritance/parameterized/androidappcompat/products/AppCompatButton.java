package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products;

// ConcreteProduct -> androidx.appcompat.widget.AppCompatButton
public class AppCompatButton implements Button {

    protected final String text;

    public AppCompatButton(String text) {
        this.text = text;
    }

    @Override
    public void draw() {
        System.out.println("[AppCompat] Button: " + text);
    }
}
