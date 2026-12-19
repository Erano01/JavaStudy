package me.erano.com.dp.afactory.collaborations.strategy.swing.factories;

// javax.swing.LookAndFeel
// Aile burada tanımlanır: tabloyu kendi strategy'leriyle doldurur, product'ları kendisi yaratmaz.
public interface LookAndFeel {

    UIDefaults getDefaults();
}
