package me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat;

import me.erano.com.dp.afactory.inheritance.parameterized.androidappcompat.factories.AppCompatViewInflater;

// androidx.appcompat.app.AppCompatDelegate'in sadeleştirilmiş hali.
// Factory Selection (config + reflection): hangi ConcreteFactory'nin kullanılacağına
// theme'deki viewInflaterClass değeri karar verir.
public final class AppCompatDelegate {

    private AppCompatDelegate() {
    }

    public static AppCompatViewInflater createViewInflater(String viewInflaterClass) {
        try {
            return Class.forName(viewInflaterClass)
                    .asSubclass(AppCompatViewInflater.class)
                    .getDeclaredConstructor()
                    .newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException("Failed to instantiate view inflater " + viewInflaterClass, e);
        }
    }
}
