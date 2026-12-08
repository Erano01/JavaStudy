package me.erano.com;

import me.erano.com.gof.fontdialog.FontDialogDirector;
import javax.swing.*;

public class Application {

    public static void main(String[] args) {
        gofFontDialog();

        // javax.swing.ButtonGroup & javax.swing.ButtonModel is best example for this pattern.
        ButtonGroup buttonGroup;
        ButtonModel buttonModel;

        //example 1
        AirTrafficControl tower = new Tower();

        Aircraft passenger1 = new PassengerAircraft(tower, "Yolcu Uçağı 1");
        Aircraft passenger2 = new PassengerAircraft(tower, "Yolcu Uçağı 2");
        Aircraft cargo1 = new CargoAircraft(tower, "Kargo Uçağı 1");

        passenger1.sendMessage("Piste iniş için izin istiyorum.");
        cargo1.sendMessage("Kalkış için hazır.");
        passenger2.sendMessage("Pist üzerinde duruyorum, iniş yok.");
    }

    // gof.fontdialog -> GoF Motivation ve Sample Code (s. 273-280)
    private static void gofFontDialog() {
        FontDialogDirector director = new FontDialogDirector();
        director.showDialog();
        director.getOk().press();                         // font adı boş: OK is disabled
        director.getFontList().select("Helvetica");       // director font adını doldurur, OK'i açar
        System.out.println("Font name: " + director.getFontName().getText());
        director.getOk().press();
    }
}
