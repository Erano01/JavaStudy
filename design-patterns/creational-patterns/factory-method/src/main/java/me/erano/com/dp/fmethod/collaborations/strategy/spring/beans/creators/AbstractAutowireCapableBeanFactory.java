package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.creators;

import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container.RootBeanDefinition;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies.CglibSubclassingInstantiationStrategy;
import me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.strategies.InstantiationStrategy;

// ConcreteCreator + Context -> org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory
// Factory method'u override eder ama nesneyi kendisi yaratmaz, strategy'ye devreder.
// Yaratma şekli değişsin diye yeni bir BeanFactory alt sınıfı yazmak gerekmez.
// Adı Abstract, çünkü getBeanDefinition() hâlâ boş. createBean() açısından somuttur.
public abstract class AbstractAutowireCapableBeanFactory extends AbstractBeanFactory {

    private InstantiationStrategy instantiationStrategy = new CglibSubclassingInstantiationStrategy();

    public void setInstantiationStrategy(InstantiationStrategy instantiationStrategy) {
        this.instantiationStrategy = instantiationStrategy;
    }

    // Sadeleştirme: gerçekte doCreateBean() -> createBeanInstance() -> instantiateBean() üzerinden strategy'ye ulaşır,
    // ardından populateBean() (injection) ve initializeBean() (init metotları) çalışır.
    @Override
    protected Object createBean(String name, RootBeanDefinition definition) {
        return instantiationStrategy.instantiate(definition, name, this);
    }
}
