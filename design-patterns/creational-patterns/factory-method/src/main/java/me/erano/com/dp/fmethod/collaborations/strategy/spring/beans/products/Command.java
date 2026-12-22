package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products;

// Product (bean) -> override edilecek metodu yok, iki strategy de yaratabilir
public class Command {

    public String execute(String state) {
        return "Command " + state;
    }
}
