package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products;

// ConcreteProduct -> com.badlogic.gdx.scenes.scene2d.actions.MoveToAction
// Sadeleştirme: hizalama (alignment) yoktur.
public class MoveToAction extends TemporalAction {

    private float startX;
    private float startY;
    private float endX;
    private float endY;

    @Override
    protected void begin() {
        startX = target.getX();
        startY = target.getY();
    }

    @Override
    protected void update(float percent) {
        target.setPosition(startX + (endX - startX) * percent, startY + (endY - startY) * percent);
    }

    public void setPosition(float x, float y) {
        endX = x;
        endY = y;
    }
}
