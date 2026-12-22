package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

// AbstractProduct -> com.badlogic.gdx.audio.Music (uzun ses, dosyadan parça parça okunur)
public interface Music {

    void play();

    void stop();

    boolean isPlaying();
}
