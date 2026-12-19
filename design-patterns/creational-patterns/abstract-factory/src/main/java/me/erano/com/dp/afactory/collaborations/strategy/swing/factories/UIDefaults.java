package me.erano.com.dp.afactory.collaborations.strategy.swing.factories;

import java.util.HashMap;
import java.util.Map;

import me.erano.com.dp.afactory.collaborations.strategy.swing.products.Border;

// Factory -> javax.swing.UIDefaults
// Anahtar -> strategy registry'si. Aile, tabloyu dolduran LookAndFeel ile değişir.
//
// Supplier'dan farkı: strategy'nin tipi nesnenin ne zaman ve kaç kez yaratılacağını da belirler.
// Bedeli: tabloda her tipten değer olduğu için get() Object döner, tip hatası ancak runtime'da görülür.
//
// Not: gerçek Swing'de bu interface'ler bugün çoğunlukla lambda ile doldurulur.
public class UIDefaults {

    // Strategy: ilk istekte bir kez yaratılır, sonra hep aynı nesne döner.
    public interface LazyValue {
        Object createValue(UIDefaults table);
    }

    // Strategy: her istekte yeni nesne yaratılır.
    public interface ActiveValue {
        Object createValue(UIDefaults table);
    }

    private final Map<String, Object> table = new HashMap<>();

    // Değer hazır bir nesne de olabilir, LazyValue veya ActiveValue da.
    public void put(String key, Object value) {
        table.put(key, value);
    }

    public Object get(String key) {
        Object value = table.get(key);
        if (value instanceof ActiveValue) {
            return ((ActiveValue) value).createValue(this);
        }
        if (value instanceof LazyValue) {
            // Yaratılan nesne strategy'nin yerine yazılır.
            value = ((LazyValue) value).createValue(this);
            table.put(key, value);
        }
        return value;
    }

    public Border getBorder(String key) {
        return (Border) get(key);
    }
}
