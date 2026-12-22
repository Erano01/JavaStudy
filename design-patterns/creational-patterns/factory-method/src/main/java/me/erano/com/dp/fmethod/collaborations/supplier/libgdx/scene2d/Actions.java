package me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d;

import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.DefaultPool.PoolSupplier;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.creators.Pool;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.Action;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.AlphaAction;
import me.erano.com.dp.fmethod.collaborations.supplier.libgdx.scene2d.products.MoveToAction;

// Client -> com.badlogic.gdx.scenes.scene2d.actions.Actions
// Oyun kodu action'ları new ile değil buradan alır: actor.addAction(Actions.moveTo(100, 0, 1))
// Her action türü kendi ::new supplier'ıyla bir kez kaydedilir, ConcreteCreator'ı (DefaultPool) PoolManager yaratır.
// Gerçekte 27 action türü böyle kaydedilir. Kendi action'ını yazan da registerAction() ile ekler.
public class Actions {

    public static final PoolManager ACTION_POOLS = new PoolManager();

    static {
        registerAction(MoveToAction.class, MoveToAction::new);
        registerAction(AlphaAction.class, AlphaAction::new);
    }

    public static <T extends Action> void registerAction(Class<T> poolClass, PoolSupplier<T> supplier) {
        ACTION_POOLS.addPool(poolClass, supplier);
    }

    // Havuzdan alır ve action'a hangi havuza döneceğini söyler
    public static <T extends Action> T action(Class<T> type) {
        Pool<T> pool = ACTION_POOLS.getPoolOrNull(type);
        if (pool == null) {
            throw new IllegalStateException("No action pool registered for type " + type
                    + ". Register it with Actions#registerAction.");
        }
        T action = pool.obtain();
        action.setPool(pool);
        return action;
    }

    public static MoveToAction moveTo(float x, float y, float duration) {
        MoveToAction action = action(MoveToAction.class);
        action.setPosition(x, y);
        action.setDuration(duration);
        return action;
    }

    public static AlphaAction alpha(float alpha, float duration) {
        AlphaAction action = action(AlphaAction.class);
        action.setAlpha(alpha);
        action.setDuration(duration);
        return action;
    }

    public static AlphaAction fadeOut(float duration) {
        return alpha(0, duration);
    }
}
