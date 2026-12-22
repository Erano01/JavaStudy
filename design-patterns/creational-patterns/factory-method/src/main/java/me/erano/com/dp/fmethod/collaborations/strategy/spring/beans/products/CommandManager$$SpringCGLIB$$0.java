package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators.BeanFactory;

// Gerçekte kaynak kodu yoktur, CglibSubclassingInstantiationStrategy çalışma anında üretir
public class CommandManager$$SpringCGLIB$$0 extends CommandManager {

    private final BeanFactory owner;

    public CommandManager$$SpringCGLIB$$0(BeanFactory owner) {
        this.owner = owner;
    }

    @Override
    protected Command createCommand() {
        return (Command) owner.getBean("command");
    }
}
