package me.erano.com.dp.fmethod.collaborations.prototype.libgdx.particle.products;

// com.badlogic.gdx.graphics.g2d.ParticleEmitter
// Sadeleştirme: gerçekte onlarca parametresi vardır (hız, açı, renk, ömür ...), hepsi kopyalanır.
public class ParticleEmitter {

    private final String name;
    private final int maxParticleCount;
    private float size;
    private float time; // oynatma durumu, kopyalanmaz

    public ParticleEmitter(String name, int maxParticleCount, float size) {
        this.name = name;
        this.maxParticleCount = maxParticleCount;
        this.size = size;
    }

    public ParticleEmitter(ParticleEmitter emitter) {
        this(emitter.name, emitter.maxParticleCount, emitter.size);
    }

    public void start() {
        time = 0;
    }

    public void update(float delta) {
        time += delta;
    }

    public void scaleSize(float scale) {
        size *= scale;
    }

    public void matchSize(ParticleEmitter template) {
        size = template.size;
    }

    @Override
    public String toString() {
        return name + "(size=" + size + ", time=" + time + ")";
    }
}
