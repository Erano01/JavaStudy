package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.Audio;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.Music;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.Sound;

// Client -> ses sistemini dışarıdan alır, extend edilmesi gerekmez
// Factory Method ile yapılsaydı: createSound() ve createMusic() Game'in metotları olurdu.
// Game'in alt sınıfı birini OpenAL, diğerini Mock yapabilirdi ve uyumu kimse garanti etmezdi.
public class Game {

    private final Sound shot;
    private final Music theme;

    public Game(Audio audio) {
        this.shot = audio.newSound("shot.wav");
        this.theme = audio.newMusic("theme.ogg");
    }

    public void run() {
        theme.play();
        System.out.println("  theme playing: " + theme.isPlaying());
        System.out.println("  shot id: " + shot.play());
        System.out.println("  shot id: " + shot.play());
        theme.stop();
        System.out.println("  after theme stopped, shot id: " + shot.play());
    }
}
