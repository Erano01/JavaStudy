package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators.BeanFactory;

// ConcreteStrategy -> org.springframework.beans.factory.support.CglibSubclassingInstantiationStrategy (Spring'in varsayılanı)
// Override edilecek metot yoksa Simple ile aynıdır, varsa bean sınıfının alt sınıfını yaratır.
public class CglibSubclassingInstantiationStrategy extends SimpleInstantiationStrategy {

    // Sadeleştirme: gerçekte alt sınıf burada CGLIB Enhancer ile üretilir.
    // Biz elle yazılmış olanı adından buluruz (CGLIB açıklaması: collaborations.dicontainer.spring).
    @Override
    protected Object instantiateWithMethodInjection(RootBeanDefinition definition, String beanName, BeanFactory owner) {
        Class<?> beanClass = definition.getBeanClass();
        try {
            Class<?> subclass = Class.forName(beanClass.getName() + "$$SpringCGLIB$$0", true, beanClass.getClassLoader());
            return subclass.getConstructor(BeanFactory.class).newInstance(owner);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to instantiate bean '" + beanName + "'", e);
        }
    }
}
