package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products;

// ConcreteProduct -> androidx.appcompat.widget.AppCompatCheckBox
public class AppCompatCheckBox implements CheckBox {

    protected final String text;

    public AppCompatCheckBox(String text) {
        this.text = text;
    }

    @Override
    public void draw() {
        System.out.println("[AppCompat] CheckBox: " + text);
    }
}
