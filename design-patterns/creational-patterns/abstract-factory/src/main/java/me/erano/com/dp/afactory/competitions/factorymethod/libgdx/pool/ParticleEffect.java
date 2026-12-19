package me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool;

// Product -> com.badlogic.gdx.graphics.g2d.ParticleEffect
public class ParticleEffect {

    private final String file;

    // Gerçekte efekt dosyası diskten okunur, bu yüzden pahalıdır.
    public ParticleEffect(String file) {
        this.file = file;
        System.out.println("loading " + file);
    }

    // Kopyalarken dosya tekrar okunmaz.
    public ParticleEffect(ParticleEffect effect) {
        this.file = effect.file;
    }

    @Override
    public String toString() {
        return "ParticleEffect(" + file + ")";
    }
}
