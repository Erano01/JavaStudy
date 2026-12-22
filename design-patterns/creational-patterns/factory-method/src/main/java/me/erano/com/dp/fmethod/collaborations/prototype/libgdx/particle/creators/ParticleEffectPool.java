package me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.creators;

import java.util.List;

import me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.products.ParticleEffect;
import me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.products.ParticleEmitter;

// ConcreteCreator -> com.badlogic.gdx.graphics.g2d.ParticleEffectPool
// Elinde bir prototype tutar, factory method onu kopyalar. Efekt dosyası bir kez okunur.
// Her efekt için (patlama, duman ...) yeni alt sınıf gerekmez, farklı prototype verilir.
public class ParticleEffectPool extends Pool<ParticleEffectPool.PooledEffect> {

    private final ParticleEffect effect; // prototype, kendisi oynatılmaz

    public ParticleEffectPool(ParticleEffect effect) {
        this.effect = effect;
    }

    @Override
    protected PooledEffect newObject() {
        PooledEffect pooledEffect = new PooledEffect(effect);
        pooledEffect.start();
        return pooledEffect;
    }

    // Prototype'ın ikinci işi: havuza dönen efektin bozulan ölçüsü ondan geri alınır
    @Override
    public void free(PooledEffect pooledEffect) {
        super.free(pooledEffect);
        pooledEffect.reset();
        List<ParticleEmitter> emitters = pooledEffect.getEmitters();
        for (int i = 0; i < emitters.size(); i++) {
            emitters.get(i).matchSize(effect.getEmitters().get(i));
        }
    }

    // Product -> havuzunu bilen efekt, gerçekte de ParticleEffectPool'un içindedir
    public class PooledEffect extends ParticleEffect {

        PooledEffect(ParticleEffect effect) {
            super(effect); // kopyalama burada
        }

        public void free() {
            ParticleEffectPool.this.free(this);
        }
    }
}
