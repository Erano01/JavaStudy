package me.erano.com.dp.fmethod.classic.gof.manipulator.products;

// Product -> etkileşimi yürütür ve sadece o sırada gereken state'i tutar, böylece Figure'da tutulmaz
public interface Manipulator {

    void downClick();

    void drag();

    void upClick();
}
