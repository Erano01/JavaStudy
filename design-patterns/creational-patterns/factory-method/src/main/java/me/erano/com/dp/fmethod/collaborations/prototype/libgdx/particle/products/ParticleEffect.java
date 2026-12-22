package me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.products;

import java.util.ArrayList;
import java.util.List;

// Prototype -> com.badlogic.gdx.graphics.g2d.ParticleEffect
// clone() yerine copy constructor kullanır.
public class ParticleEffect {

    private final List<ParticleEmitter> emitters = new ArrayList<>();

    public ParticleEffect() {
    }

    // Derin kopya: emitter'lar paylaşılmaz, çünkü her biri kendi oynatma durumunu tutar.
    // Dikkat: newEmitter() override edilebilir bir factory method'dur ve constructor'dan çağrılır.
    // Onu override eden alt sınıfın field'ları bu sırada henüz atanmamıştır (libGDX'te de böyledir).
    public ParticleEffect(ParticleEffect effect) {
        for (ParticleEmitter emitter : effect.emitters) {
            emitters.add(newEmitter(emitter));
        }
    }

    // Sadeleştirme: gerçekte .p dosyasını ve resimlerini okur, pahalı olan adım budur
    public void load(String effectFile) {
        System.out.println("  reading " + effectFile);
        emitters.add(new ParticleEmitter("fire", 200, 10f));
        emitters.add(new ParticleEmitter("smoke", 50, 30f));
    }

    protected ParticleEmitter newEmitter(ParticleEmitter emitter) {
        return new ParticleEmitter(emitter);
    }

    public void start() {
        emitters.forEach(ParticleEmitter::start);
    }

    // Gerçekte de sıfırladıktan sonra yeniden başlatır
    public void reset() {
        start();
    }

    public void update(float delta) {
        emitters.forEach(emitter -> emitter.update(delta));
    }

    public void scaleEffect(float scaleFactor) {
        emitters.forEach(emitter -> emitter.scaleSize(scaleFactor));
    }

    public List<ParticleEmitter> getEmitters() {
        return emitters;
    }

    @Override
    public String toString() {
        return emitters.toString();
    }
}
