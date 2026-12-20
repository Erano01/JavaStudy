package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.creators;

import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container.BeanFactory;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products.Command;

// ConcreteCreator -> gerçekte kaynak kodu yoktur, Spring bu sınıfı çalışma anında CGLIB ile üretir.
// Görünür olsun diye elle yazıldı. Yaptığı iş CglibSubclassingInstantiationStrategy'deki
// LookupOverrideMethodInterceptor ile aynıdır: dönüş tipine uyan bean'i container'dan ister.
//
// Diğer ConcreteCreator'lardan farkı: product'ı new ile kendisi yaratmaz.
public class CommandManager$$SpringCGLIB$$0 extends CommandManager {

    private final BeanFactory owner;

    public CommandManager$$SpringCGLIB$$0(BeanFactory owner) {
        this.owner = owner;
    }

    @Override
    protected Command createCommand() {
        return owner.getBean(Command.class);
    }
}
