package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.products;

// AbstractProduct'ların ortak tipi -> android.view.View
// createView(name) hangi ürünün istendiğini derleme zamanında bilemez, bu yüzden ortak tipi döner.
public interface View {

    void draw();
}
