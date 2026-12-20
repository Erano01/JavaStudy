package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products;

// Product -> state tutar, bu yüzden her işlem için yenisi gerekir
public interface Command {

    void setState(String state);

    String execute();
}
