package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// org.springframework.beans.factory.annotation.Lookup
// value -> istenecek bean'in adı
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Lookup {

    String value();
}
