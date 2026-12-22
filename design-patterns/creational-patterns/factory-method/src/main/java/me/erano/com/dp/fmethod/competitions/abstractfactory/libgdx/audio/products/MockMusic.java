package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

// ConcreteProduct -> com.badlogic.gdx.backends.lwjgl3.audio.mock.MockMusic
public class MockMusic implements Music {

    @Override
    public void play() {
    }

    @Override
    public void stop() {
    }

    @Override
    public boolean isPlaying() {
        return false;
    }
}
