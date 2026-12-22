package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.Music;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.Sound;

// AbstractFactory -> com.badlogic.gdx.Audio
// Sadeleştirme: gerçekte newAudioDevice() ve newAudioRecorder() da vardır, dosya FileHandle ile verilir.
public interface Audio {

    Sound newSound(String file);

    Music newMusic(String file);
}
