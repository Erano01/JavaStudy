package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products;

// ConcreteProduct -> com.badlogic.gdx.scenes.scene2d.actions.AlphaAction
// Sadeleştirme: gerçekte Color nesnesinin alpha'sını değiştirir.
public class AlphaAction extends TemporalAction {

    private float start;
    private float end;

    @Override
    protected void begin() {
        start = target.getAlpha();
    }

    @Override
    protected void update(float percent) {
        target.setAlpha(start + (end - start) * percent);
    }

    public void setAlpha(float alpha) {
        end = alpha;
    }
}
