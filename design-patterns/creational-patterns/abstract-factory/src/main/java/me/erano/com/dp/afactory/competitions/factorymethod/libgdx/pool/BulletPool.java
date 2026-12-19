package me.erano.com.dp.afactory.competitions.factorymethod.libgdx.pool;

// ConcreteCreator
public class BulletPool extends Pool<Bullet> {

    @Override
    protected Bullet newObject() {
        System.out.println("new Bullet");
        return new Bullet();
    }
}
