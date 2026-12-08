package me.erano.com.gof.chart;

import java.util.Map;

// ConcreteObserver
public class PieChart implements Observer {

    private final ApplicationData data;

    public PieChart(ApplicationData data) {
        this.data = data;
        data.attach(this);
    }

    @Override
    public void update(Subject changedSubject) {
        if (changedSubject == data) {
            draw();
        }
    }

    private void draw() {
        StringBuilder slices = new StringBuilder("Pie chart:");
        for (Map.Entry<String, Integer> entry : data.getPercentages().entrySet()) {
            slices.append(' ').append(entry.getKey()).append('=').append(entry.getValue() * 360 / 100).append('°');
        }
        System.out.println(slices);
    }
}
