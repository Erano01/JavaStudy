package me.erano.com.gof.clock;

import java.util.ArrayList;
import java.util.List;

// Subject
public abstract class Subject {

    private final List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    // Kitapta Notify. Java'da Object.notify() final olduğu için adı farklı.
    // Kopya üzerinde dönülür: bir observer update() içinde kendini çıkarabilir.
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            observer.update(this);
        }
    }
}
