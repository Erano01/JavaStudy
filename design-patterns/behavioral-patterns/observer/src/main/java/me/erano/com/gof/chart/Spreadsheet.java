package me.erano.com.gof.chart;

// ConcreteObserver -> veriyi hem gösterir hem değiştirir. Grafiklerden haberi yoktur.
public class Spreadsheet implements Observer {

    private final ApplicationData data;

    public Spreadsheet(ApplicationData data) {
        this.data = data;
        data.attach(this);
    }

    // Kullanıcı tabloyu düzenler, diğer görünümler subject üzerinden güncellenir
    public void edit(int a, int b, int c) {
        data.setPercentages(a, b, c);
    }

    @Override
    public void update(Subject changedSubject) {
        if (changedSubject == data) {
            draw();
        }
    }

    private void draw() {
        System.out.println("Spreadsheet: " + data.getPercentages());
    }
}
