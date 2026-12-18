package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.factories;

import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.Button;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.CheckBox;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.MaterialButton;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.MaterialCheckBox;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.MaterialTextView;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.TextView;

// ConcreteFactory -> com.google.android.material.theme.MaterialComponentsViewInflater
public class MaterialComponentsViewInflater extends AppCompatViewInflater {

    @Override
    protected TextView createTextView(String text) {
        return new MaterialTextView(text);
    }

    @Override
    protected Button createButton(String text) {
        return new MaterialButton(text);
    }

    @Override
    protected CheckBox createCheckBox(String text) {
        return new MaterialCheckBox(text);
    }
}
