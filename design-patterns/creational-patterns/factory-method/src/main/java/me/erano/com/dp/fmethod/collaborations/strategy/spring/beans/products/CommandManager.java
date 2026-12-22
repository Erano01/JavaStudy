package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.products;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.Lookup;

// Product (bean) -> abstract olduğu için new ile yaratılamaz, sadece CGLIB strategy'si yaratabilir
// collaborations.dicontainer.spring'de aynı sınıf Creator'dı. Rol bakış açısına bağlıdır:
// createCommand() için Creator, container'ın createBean()'i için product.
public abstract class CommandManager {

    public String process(String state) {
        return createCommand().execute(state);
    }

    @Lookup("command")
    protected abstract Command createCommand();
}
