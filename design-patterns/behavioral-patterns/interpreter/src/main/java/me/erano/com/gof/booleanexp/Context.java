package me.erano.com.gof.booleanexp;

import java.util.HashMap;
import java.util.Map;

// Context -> değişkenlerin değerlerini tutar
public class Context {

    private final Map<String, Boolean> values = new HashMap<>();

    public boolean lookup(String name) {
        Boolean value = values.get(name);
        if (value == null) {
            throw new IllegalArgumentException("Değeri atanmamış değişken: " + name);
        }
        return value;
    }

    public void assign(VariableExp variable, boolean value) {
        values.put(variable.getName(), value);
    }
}
