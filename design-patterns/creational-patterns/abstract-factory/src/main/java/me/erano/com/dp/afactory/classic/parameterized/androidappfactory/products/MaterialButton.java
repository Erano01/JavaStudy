package me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products;

// ConcreteProduct -> com.google.android.material.button.MaterialButton
public class MaterialButton extends AppCompatButton {

    public MaterialButton(String text) {
        super(text);
    }

    @Override
    public void draw() {
        System.out.println("[Material] Button: " + text);
    }
}
