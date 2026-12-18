package me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine;

import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.factories.AssetManager;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Material;
import me.erano.com.dp.afactory.collaborations.prototype.jmonkeyengine.products.Spatial;

// Client -> oyundaki sahneyi kuran kod. Orman mı çöl mü yüklendiğini bilmez.
public class GameLevel {

    private final AssetManager assetManager;

    public GameLevel(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public void build() {
        Material ground = assetManager.loadMaterial("Materials/Ground.j3m");
        System.out.println("ground: " + ground);

        // Aynı model üç kez istenir: diskten bir kez okunur, her ağaç ayrı bir klondur.
        for (int i = 0; i < 3; i++) {
            Spatial tree = assetManager.loadModel("Models/Tree.j3o");
            tree.setLocalTranslation(i * 5, 0);
            System.out.println("tree: " + tree);
        }

        Spatial rock = assetManager.loadModel("Models/Rock.j3o");
        rock.setLocalTranslation(2, 8);
        System.out.println("rock: " + rock);
    }
}
