package me.erano.com.dp.afactory.competitions.dicontainer.spring.config;

import me.erano.com.dp.afactory.competitions.dicontainer.spring.container.GenericApplicationContext;

// org.springframework.context.ApplicationContextInitializer
// Bean'leri container'a kaydeder. Abstract Factory'deki ConcreteFactory'nin yerini tutar:
// aile burada seçilir, ama product'ları client'a bu sınıf değil container verir.
public interface ApplicationContextInitializer {

    void initialize(GenericApplicationContext context);
}
