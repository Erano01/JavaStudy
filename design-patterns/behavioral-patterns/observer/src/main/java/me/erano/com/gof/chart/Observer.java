package me.erano.com.gof.chart;

// Observer -> birden fazla subject izlenebilsin diye değişen subject parametre olarak gelir
public interface Observer {

    void update(Subject changedSubject);
}
