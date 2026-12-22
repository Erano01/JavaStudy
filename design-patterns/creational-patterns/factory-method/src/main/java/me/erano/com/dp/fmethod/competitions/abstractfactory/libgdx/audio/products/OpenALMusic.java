package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories.OpenALLwjgl3Audio;

// ConcreteProduct -> com.badlogic.gdx.backends.lwjgl3.audio.OpenALMusic
public class OpenALMusic implements Music {

    private final OpenALLwjgl3Audio audio;
    private int sourceId = -1;

    public OpenALMusic(OpenALLwjgl3Audio audio) {
        this.audio = audio;
    }

    @Override
    public void play() {
        if (sourceId == -1) {
            sourceId = audio.obtainSource();
        }
    }

    @Override
    public void stop() {
        if (sourceId != -1) {
            audio.freeSource(sourceId);
            sourceId = -1;
        }
    }

    @Override
    public boolean isPlaying() {
        return sourceId != -1;
    }
}
