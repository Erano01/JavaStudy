package me.erano.com;

import me.erano.com.gof.document.concretes.DrawApplication;
import me.erano.com.gof.document.concretes.SpreadsheetApplication;
import me.erano.com.gof.view.MyView;

public class Application {

    public static void main(String[] args) {
        // gof.document -> GoF Motivation (s. 325-326)
        DrawApplication drawApplication = new DrawApplication();
        drawApplication.openDocument("house.draw");
        drawApplication.openDocument("budget.sheet"); // Cannot open

        SpreadsheetApplication spreadsheetApplication = new SpreadsheetApplication();
        spreadsheetApplication.openDocument("budget.sheet");

        // gof.view -> GoF Sample Code (s. 329)
        new MyView().display();
    }
}
