package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.creators;

import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container.Lookup;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products.Command;

// Creator -> Spring dokümanındaki CommandManager örneği, singleton bean
// Sorun: Command constructor'dan verilseydi bir kez verilir, bütün işlemler aynı nesneyi paylaşırdı.
// Çözüm: factory method her çağrıda container'dan yeni bir tane ister. Bu sınıf container'ı tanımaz.
public abstract class CommandManager {

    public String process(String commandState) {
        Command command = createCommand();
        command.setState(commandState);
        return command.execute();
    }

    // factory method -> alt sınıfı geliştirici yazmaz, Spring üretir
    @Lookup
    protected abstract Command createCommand();
}
