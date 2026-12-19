package me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products;

// ConcreteProduct -> com.google.android.material.checkbox.MaterialCheckBox
public class MaterialCheckBox extends AppCompatCheckBox {

    public MaterialCheckBox(String text) {
        super(text);
    }

    @Override
    public void draw() {
        System.out.println("[Material] CheckBox: " + text);
    }
}
