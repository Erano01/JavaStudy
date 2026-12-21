package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products;

import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.Pool;

// com.badlogic.gdx.scenes.scene2d.actions.TemporalAction -> belli bir sürede tamamlanan action'lar
// Sadeleştirme: Interpolation (yumuşatma), reverse ve finish() yoktur.
public abstract class TemporalAction extends Action {

    private float duration;
    private float time;
    private boolean began;
    private boolean complete;

    @Override
    @SuppressWarnings("rawtypes")
    public boolean act(float delta) {
        if (complete) {
            return true;
        }
        Pool pool = getPool();
        setPool(null); // çalışırken havuza geri dönmesin
        try {
            if (!began) {
                begin();
                began = true;
            }
            time += delta;
            complete = time >= duration;
            update(complete ? 1 : time / duration);
            return complete;
        } finally {
            setPool(pool);
        }
    }

    // İlk act()'te bir kez: başlangıç değerlerini hedeften okur
    protected void begin() {
    }

    // percent: 0 başlangıç, 1 bitiş
    protected abstract void update(float percent);

    @Override
    public void restart() {
        time = 0;
        began = false;
        complete = false;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }
}
