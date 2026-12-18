package me.erano.com.dp.afactory.classic.parameterized.androidappfactory.factories;

import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.Button;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.CheckBox;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.MaterialButton;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.MaterialCheckBox;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.MaterialTextView;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.TextView;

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
