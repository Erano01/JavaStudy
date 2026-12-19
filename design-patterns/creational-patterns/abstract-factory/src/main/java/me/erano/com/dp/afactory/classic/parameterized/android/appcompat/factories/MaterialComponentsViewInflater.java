package me.erano.com.dp.afactory.classic.parameterized.android.appcompat.factories;

import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.Button;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.CheckBox;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.MaterialButton;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.MaterialCheckBox;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.MaterialTextView;
import me.erano.com.dp.afactory.classic.parameterized.android.appcompat.products.TextView;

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
