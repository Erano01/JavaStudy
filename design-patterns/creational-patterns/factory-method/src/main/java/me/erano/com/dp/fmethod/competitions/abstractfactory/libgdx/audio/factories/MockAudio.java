package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.MockMusic;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.MockSound;

// ConcreteFactory -> com.badlogic.gdx.backends.lwjgl3.audio.mock.MockAudio
// Lwjgl3Application, ses kapalıysa veya ses kartı açılamazsa bunu kullanır. Oyunun kodu değişmez.
public class MockAudio implements Audio {

    @Override
    public MockSound newSound(String file) {
        return new MockSound();
    }

    @Override
    public MockMusic newMusic(String file) {
        return new MockMusic();
    }
}
