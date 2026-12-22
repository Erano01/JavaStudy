package me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeMap;

// Creator + Product + Prototype -> com.fasterxml.jackson.databind.ObjectMapper (2.x)
// libGDX örneğinden farkı: factory method prototype'ı kullanmaz, copy() metodunun KENDİSİ factory method'dur.
// Her alt sınıf kendi tipinden nesne üretir, yani Creator ve Product aynı sınıftır.
// Creator'da varsayılan product vardır, ama alt sınıf için override zorunludur (aşağıdaki kontrol).
public class ObjectMapper {

    private final Set<SerializationFeature> features = EnumSet.noneOf(SerializationFeature.class);

    public ObjectMapper() {
    }

    // Ayarları kopyalar, sonraki değişiklikler diğerini etkilemez
    protected ObjectMapper(ObjectMapper src) {
        features.addAll(src.features);
    }

    // factory method
    public ObjectMapper copy() {
        checkInvalidCopy(ObjectMapper.class);
        return new ObjectMapper(this);
    }

    // Gerçekte _checkInvalidCopy(). Alt sınıf copy()'yi override etmeyi unutursa
    // sessizce ObjectMapper dönmek yerine hata verir. Derleyici bunu yakalayamaz, çünkü copy() abstract değildir.
    protected void checkInvalidCopy(Class<?> expected) {
        if (getClass() != expected) {
            throw new IllegalStateException("Failed copy(): " + getClass().getSimpleName()
                    + " does not override copy(); it has to");
        }
    }

    public ObjectMapper enable(SerializationFeature feature) {
        features.add(feature);
        return this;
    }

    protected boolean isEnabled(SerializationFeature feature) {
        return features.contains(feature);
    }

    protected Map<String, Object> ordered(Map<String, Object> value) {
        return isEnabled(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS) ? new TreeMap<>(value) : value;
    }

    // Sadeleştirme: tek seviyeli map yazar, kaçış karakterleriyle ilgilenmez
    public String writeValueAsString(Map<String, Object> value) {
        boolean indent = isEnabled(SerializationFeature.INDENT_OUTPUT);
        StringJoiner json = indent ? new StringJoiner(",\n  ", "{\n  ", "\n}") : new StringJoiner(",", "{", "}");
        String separator = indent ? " : " : ":";
        ordered(value).forEach((key, field) -> json.add("\"" + key + "\"" + separator
                + (field instanceof String ? "\"" + field + "\"" : field)));
        return json.toString();
    }
}
