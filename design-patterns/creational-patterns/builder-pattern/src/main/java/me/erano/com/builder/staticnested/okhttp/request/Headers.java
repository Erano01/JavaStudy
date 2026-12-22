package me.erano.com.builder.staticnested.okhttp.request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Product -> okhttp3.Headers
// Kendi builder'ı vardır, Request.Builder başlıkları ona biriktirir.
// Sadeleştirme: isim ve değerlerdeki geçersiz karakter kontrolü yoktur.
public final class Headers {

    // Gerçekte de böyledir: isim, değer, isim, değer...
    private final String[] namesAndValues;

    private Headers(Builder builder) {
        this.namesAndValues = builder.namesAndValues.toArray(new String[0]);
    }

    // Aynı isim birden fazlaysa sonuncusu döner, isimde büyük/küçük harf fark etmez
    public String get(String name) {
        for (int i = namesAndValues.length - 2; i >= 0; i -= 2) {
            if (name.equalsIgnoreCase(namesAndValues[i])) {
                return namesAndValues[i + 1];
            }
        }
        return null;
    }

    public Builder newBuilder() {
        Builder result = new Builder();
        Collections.addAll(result.namesAndValues, namesAndValues);
        return result;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < namesAndValues.length; i += 2) {
            result.append(namesAndValues[i]).append(": ").append(namesAndValues[i + 1]).append("\n");
        }
        return result.toString();
    }

    public static final class Builder {

        private final List<String> namesAndValues = new ArrayList<>();

        // Var olanın yanına ekler
        public Builder add(String name, String value) {
            namesAndValues.add(name);
            namesAndValues.add(value.trim());
            return this;
        }

        // Var olanın yerine geçer
        public Builder set(String name, String value) {
            return removeAll(name).add(name, value);
        }

        public Builder removeAll(String name) {
            for (int i = 0; i < namesAndValues.size(); i += 2) {
                if (name.equalsIgnoreCase(namesAndValues.get(i))) {
                    namesAndValues.remove(i); // isim
                    namesAndValues.remove(i); // değer
                    i -= 2;
                }
            }
            return this;
        }

        public Headers build() {
            return new Headers(this);
        }
    }
}
