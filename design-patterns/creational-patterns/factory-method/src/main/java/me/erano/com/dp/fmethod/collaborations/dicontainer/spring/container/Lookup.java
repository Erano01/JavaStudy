package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// org.springframework.beans.factory.annotation.Lookup
// "Bu metodu container override etsin" demektir.
// Sadeleştirme: burada sadece işarettir, alt sınıf elle yazıldığı için okunmaz.
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Lookup {
}
