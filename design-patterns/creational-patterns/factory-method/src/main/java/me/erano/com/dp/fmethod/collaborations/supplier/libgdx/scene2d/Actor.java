package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d;

import java.util.ArrayList;
import java.util.List;

import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.Action;

// com.badlogic.gdx.scenes.scene2d.Actor -> ekrandaki bir nesne (buton, karakter, resim)
// Biten action'ı listeden çıkarır ve setActor(null) ile havuza dönmesini sağlar.
// Sadeleştirme: boyut, dönme, ölçek, Stage ve olaylar yoktur.
public class Actor {

    private final String name;
    private final List<Action> actions = new ArrayList<>();
    private float x;
    private float y;
    private float alpha = 1;

    public Actor(String name) {
        this.name = name;
    }

    public void addAction(Action action) {
        action.setActor(this);
        actions.add(action);
    }

    // Her karede çağrılır
    public void act(float delta) {
        for (int i = 0; i < actions.size(); i++) {
            Action action = actions.get(i);
            if (action.act(delta)) {
                actions.remove(i--);
                action.setActor(null);
            }
        }
    }

    public boolean hasActions() {
        return !actions.isEmpty();
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float getAlpha() {
        return alpha;
    }

    public void setAlpha(float alpha) {
        this.alpha = alpha;
    }

    @Override
    public String toString() {
        return String.format("%s(x=%.0f, y=%.0f, alpha=%.2f)", name, x, y, alpha);
    }
}
