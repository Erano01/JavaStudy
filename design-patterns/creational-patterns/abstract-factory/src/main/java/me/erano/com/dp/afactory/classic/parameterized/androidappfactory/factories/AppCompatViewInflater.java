package me.erano.com.dp.afactory.classic.parameterized.androidappfactory.factories;

import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.AppCompatButton;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.AppCompatCheckBox;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.AppCompatTextView;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.Button;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.CheckBox;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.TextView;
import me.erano.com.dp.afactory.classic.parameterized.androidappfactory.products.View;

// Hem AbstractFactory hem ConcreteFactory -> androidx.appcompat.app.AppCompatViewInflater
// (gof.maze'deki MazeFactory gibi: varsayılan aileyi üretir, alt sınıflar değiştirir)
public class AppCompatViewInflater {

    // Parameterized make(kind): kind = XML etiketinin adı.
    // final: alt sınıflar switch'i değil, switch'in çağırdığı createX() metotlarını override eder.
    // Böylece switch her ailede tekrar yazılmaz.
    public final View createView(String name, String text) {
        switch (name) {
            case "TextView":
                return createTextView(text);
            case "Button":
                return createButton(text);
            case "CheckBox":
                return createCheckBox(text);
            default:
                return null; // tanınmayan etiket: ne yapılacağına çağıran karar verir
        }
    }

    protected TextView createTextView(String text) {
        return new AppCompatTextView(text);
    }

    protected Button createButton(String text) {
        return new AppCompatButton(text);
    }

    protected CheckBox createCheckBox(String text) {
        return new AppCompatCheckBox(text);
    }
}
