package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products;

// ConcreteProduct -> androidx.appcompat.widget.AppCompatTextView
public class AppCompatTextView implements TextView {

    protected final String text;

    public AppCompatTextView(String text) {
        this.text = text;
    }

    @Override
    public void draw() {
        System.out.println("[AppCompat] TextView: " + text);
    }
}
