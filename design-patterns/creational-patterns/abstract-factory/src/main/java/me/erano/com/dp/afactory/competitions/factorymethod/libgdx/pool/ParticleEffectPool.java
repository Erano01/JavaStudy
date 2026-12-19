package me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool;

// ConcreteCreator -> com.badlogic.gdx.graphics.g2d.ParticleEffectPool
// Factory Method'un içinde Prototype kullanır: yeni efekt, eldeki örneğin kopyasıdır.
public class ParticleEffectPool extends Pool<ParticleEffect> {

    private final ParticleEffect effect;

    public ParticleEffectPool(ParticleEffect effect) {
        this.effect = effect;
    }

    @Override
    protected ParticleEffect newObject() {
        System.out.println("copy of " + effect);
        return new ParticleEffect(effect);
    }
}
