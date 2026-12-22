package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.OpenALLwjgl3Audio;

// ConcreteProduct -> com.badlogic.gdx.backends.lwjgl3.audio.OpenALSound
// Constructor somut factory'yi ister, MockAudio ile çalışamaz.
public class OpenALSound implements Sound {

    private final OpenALLwjgl3Audio audio;

    public OpenALSound(OpenALLwjgl3Audio audio) {
        this.audio = audio;
    }

    // Sadeleştirme: gerçekte source id'sinden ayrı bir sound id döner
    @Override
    public long play() {
        return audio.obtainSource();
    }
}
