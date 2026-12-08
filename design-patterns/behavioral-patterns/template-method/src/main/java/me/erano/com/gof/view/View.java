package me.erano.com.gof.view;

// AbstractClass -> alt sınıflar yalnızca odak (focus) ayarlandıktan sonra çizebilir
public class View {

    // template method
    public final void display() {
        setFocus();
        doDisplay();
        resetFocus();
    }

    private void setFocus() {
        System.out.println("Focus set (colors and fonts ready)");
    }

    private void resetFocus() {
        System.out.println("Focus released");
    }

    // hook operation
    protected void doDisplay() {
    }
}
