package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products;

// ConcreteProduct -> com.google.android.material.textview.MaterialTextView
public class MaterialTextView extends AppCompatTextView {

    public MaterialTextView(String text) {
        super(text);
    }

    @Override
    public void draw() {
        System.out.println("[Material] TextView: " + text);
    }
}
