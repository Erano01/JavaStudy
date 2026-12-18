package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.factories.AppCompatViewInflater;
import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products.View;

// Client -> android.view.LayoutInflater
// Etiket adları XML'den çalışma zamanında geldiği için createButton() gibi bir metodu doğrudan çağıramaz.
// make(kind) tasarımına bu yüzden ihtiyaç duyulur.
public class LayoutInflater {

    private final AppCompatViewInflater factory;

    public LayoutInflater(AppCompatViewInflater factory) {
        this.factory = factory;
    }

    public List<View> inflate(List<XmlElement> layout) {
        List<View> views = new ArrayList<>();
        for (XmlElement element : layout) {
            View view = factory.createView(element.getName(), element.getText());
            if (view == null) {
                // Gerçekte LayoutInflater burada sınıfı adından reflection ile yaratmayı dener.
                throw new IllegalArgumentException("Error inflating class " + element.getName());
            }
            views.add(view);
        }
        return views;
    }
}
