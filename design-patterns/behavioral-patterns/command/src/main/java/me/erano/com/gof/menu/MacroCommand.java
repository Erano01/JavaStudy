package me.erano.com.gof.menu;

import java.util.ArrayList;
import java.util.List;

//Bir dizi komutu sırayla çalıştırır. Kendi receiver'ı yoktur, alt komutların receiver'ı zaten bellidir.
public class MacroCommand implements Command {

    private final List<Command> commands = new ArrayList<>();

    public void add(Command command) {
        commands.add(command);
    }

    public void remove(Command command) {
        commands.remove(command);
    }

    @Override
    public void execute() {
        for (Command command : commands) {
            command.execute();
        }
    }
}
