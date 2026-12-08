package me.erano.com.gof.menu;

import java.util.function.Consumer;

//Argüman almayan ve geri alınmayan komutlar için: her aksiyona ayrı bir Command sınıfı yazmayı önler.
//Kitaptaki C++ template + üye fonksiyon pointer'ının karşılığı generic + method reference.
public class SimpleCommand<R> implements Command {

    private final R receiver;
    private final Consumer<R> action;

    public SimpleCommand(R receiver, Consumer<R> action) {
        this.receiver = receiver;
        this.action = action;
    }

    @Override
    public void execute() {
        action.accept(receiver);
    }
}
