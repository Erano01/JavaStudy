package me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.factories;

import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.OpenALMusic;
import me.erano.com.dp.fmethod.competitions.abstractfactory.libgdx.audio.products.OpenALSound;

// ConcreteFactory -> com.badlogic.gdx.backends.lwjgl3.audio.OpenALLwjgl3Audio
// Product'lar uyumlu olmak zorunda: hepsi aynı sınırlı ses kaynaklarını (source) bu nesneden alır.
public class OpenALLwjgl3Audio implements Audio {

    private final boolean[] sourceInUse;

    // Gerçekte varsayılan 16'dır
    public OpenALLwjgl3Audio(int simultaneousSources) {
        this.sourceInUse = new boolean[simultaneousSources];
    }

    @Override
    public OpenALSound newSound(String file) {
        return new OpenALSound(this);
    }

    @Override
    public OpenALMusic newMusic(String file) {
        return new OpenALMusic(this);
    }

    // Boş kaynak yoksa -1.
    // Sadeleştirme: gerçekte biten ses kaynağını kendiliğinden bırakır ve gerekirse en eski ses durdurulur.
    public int obtainSource() {
        for (int i = 0; i < sourceInUse.length; i++) {
            if (!sourceInUse[i]) {
                sourceInUse[i] = true;
                return i;
            }
        }
        return -1;
    }

    public void freeSource(int sourceId) {
        sourceInUse[sourceId] = false;
    }
}
