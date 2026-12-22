package me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene;

import me.erano.com.dp.fmethod.competitions.prototype.jmonkeyengine.scene.products.Spatial;

// Client -> elindeki örneği kopyalar
// Factory Method ile yapılsaydı: her düşman için createEnemy()'yi override eden OgreSpawner, TankSpawner ...
// Burada tek sınıf yeter. Düşman kodla değil, editörde hazırlanan sahne dosyasıyla tanımlanır.
public class EnemySpawner {

    private final Spatial template; // Node mu Geometry mi olduğunu bilmez

    public EnemySpawner(Spatial template) {
        this.template = template;
    }

    public Spatial spawn(float x) {
        Spatial enemy = template.clone();
        enemy.setLocalTranslation(x);
        return enemy;
    }
}
