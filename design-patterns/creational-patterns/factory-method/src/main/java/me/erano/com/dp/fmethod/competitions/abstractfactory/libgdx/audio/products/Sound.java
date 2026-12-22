package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

// AbstractProduct -> com.badlogic.gdx.audio.Sound (kısa ses, bellekte tutulur)
public interface Sound {

    // Çalan sesin id'si, çalınamadıysa -1
    long play();
}
