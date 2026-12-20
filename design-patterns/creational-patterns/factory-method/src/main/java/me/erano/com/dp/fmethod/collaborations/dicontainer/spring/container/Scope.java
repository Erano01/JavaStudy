package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container;

// org.springframework.context.annotation.Scope'un iki temel değeri
public enum Scope {
    SINGLETON, // container başına tek nesne
    PROTOTYPE  // her istekte yeni nesne
}
