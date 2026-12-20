package me.erano.com.dp.fmethod.competitions.dicontainer.spring;

import me.erano.com.dp.fmethod.competitions.dicontainer.spring.container.ObjectProvider;
import me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.AuditLog;
import me.erano.com.dp.fmethod.competitions.dicontainer.spring.products.Command;

// collaborations.dicontainer.spring'deki CommandManager'ın Factory Method'suz hali.
// Override edilen yaratma metodu yoktur: sınıf abstract değildir ve alt sınıf gerekmez.
//
// Tek nesne yetiyorsa -> product hazır enjekte edilir (AuditLog)
// Her seferinde yenisi gerekiyorsa -> ObjectProvider enjekte edilir (Command)
//
// Bedeli: sınıf artık Spring'in ObjectProvider tipini tanır (standart karşılığı jakarta.inject.Provider).
public class CommandManager {

    private final AuditLog auditLog;
    private final ObjectProvider<Command> commands;

    public CommandManager(AuditLog auditLog, ObjectProvider<Command> commands) {
        this.auditLog = auditLog;
        this.commands = commands;
    }

    public void process(String commandState) {
        Command command = commands.getObject();
        command.setState(commandState);
        auditLog.write(command.execute());
    }
}
