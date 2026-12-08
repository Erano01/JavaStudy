package me.erano.com.gof.chart;

import java.util.Map;

// ConcreteObserver
public class BarChart implements Observer {

    private final ApplicationData data;

    public BarChart(ApplicationData data) {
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
        System.out.println("Bar chart:");
        for (Map.Entry<String, Integer> entry : data.getPercentages().entrySet()) {
            StringBuilder bar = new StringBuilder();
            for (int i = 0; i < entry.getValue() / 10; i++) {
                bar.append('#');
            }
            System.out.println("  " + entry.getKey() + " " + bar);
        }
    }
}
