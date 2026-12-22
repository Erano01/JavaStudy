package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products;

// ConcreteProduct -> com.badlogic.gdx.backends.lwjgl3.audio.mock.MockSound
public class MockSound implements Sound {

    @Override
    public long play() {
        return 0;
    }
}
