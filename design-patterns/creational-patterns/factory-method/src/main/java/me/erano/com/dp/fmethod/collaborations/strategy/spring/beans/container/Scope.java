package me.erano.com.dp.fmethod.collaborations.strategy.spring.beans.container;

// org.springframework.context.annotation.Scope'un iki temel değeri
public enum Scope {
    SINGLETON, // container başına tek nesne
    PROTOTYPE  // her istekte yeni nesne
}
