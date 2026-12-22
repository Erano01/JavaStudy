package me.erano.com.builder.staticnested.bukkit.firework;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

// Product -> org.bukkit.FireworkEffect
// Minecraft'ta havai fişeğin patlama efekti. Immutable'dır, sadece builder ile kurulur.
//
// Neden constructor değil:
//   new FireworkEffect(true, false, colors, fadeColors, type) -> hangi boolean neydi?
//   Renk dışındaki her şeyin varsayılanı vardır, client sadece değiştirmek istediğini yazar.
//
// Classic GoF'tan farkı: Director ve Builder arayüzü yoktur. Tek product tipi olduğu için ikinci bir
// ConcreteBuilder'a ihtiyaç yoktur, amaç farklı sunumlar değil okunabilir ve güvenli bir kurulumdur.
public final class FireworkEffect {

    public enum Type {
        BALL, BALL_LARGE, STAR, BURST, CREEPER
    }

    private final boolean flicker;
    private final boolean trail;
    private final List<Color> colors;
    private final List<Color> fadeColors;
    private final Type type;

    // public değildir, client new ile yaratamaz.
    // Kontrol build()'de değil buradadır: nesne nasıl yaratılırsa yaratılsın renksiz olamaz.
    FireworkEffect(boolean flicker, boolean trail, List<Color> colors, List<Color> fadeColors, Type type) {
        if (colors.isEmpty()) {
            throw new IllegalStateException("Cannot make FireworkEffect without any color");
        }
        this.flicker = flicker;
        this.trail = trail;
        this.colors = colors;
        this.fadeColors = fadeColors;
        this.type = type;
    }

    // static factory method -> builder'ı başlatır
    public static Builder builder() {
        return new Builder();
    }

    // static nested: bir FireworkEffect nesnesine bağlı değildir, zaten o nesne henüz yoktur
    public static final class Builder {

        private boolean flicker = false;
        private boolean trail = false;
        private final List<Color> colors = new ArrayList<>();
        private final List<Color> fadeColors = new ArrayList<>();
        private Type type = Type.BALL;

        Builder() {
        }

        public Builder with(Type type) {
            this.type = Objects.requireNonNull(type, "Cannot have null type");
            return this;
        }

        public Builder flicker(boolean flicker) {
            this.flicker = flicker;
            return this;
        }

        public Builder withFlicker() {
            return flicker(true);
        }

        public Builder trail(boolean trail) {
            this.trail = trail;
            return this;
        }

        public Builder withTrail() {
            return trail(true);
        }

        // Değiştirmez, ekler: birden fazla çağrılabilir. Constructor'da bunun karşılığı yoktur.
        // Sadeleştirme: gerçekte tek Color ve Iterable alan sürümleri de vardır.
        public Builder withColor(Color... colors) {
            this.colors.addAll(List.of(colors));
            return this;
        }

        public Builder withFade(Color... colors) {
            this.fadeColors.addAll(List.of(colors));
            return this;
        }

        // Listeler kopyalanır: builder sonradan değişse de yaratılmış efekt değişmez.
        // Gerçekte aynı işi Guava ImmutableList.Builder yapar.
        public FireworkEffect build() {
            return new FireworkEffect(flicker, trail, List.copyOf(colors), List.copyOf(fadeColors), type);
        }
    }

    // Bukkit'in kendisi de builder'ı kullanır: config dosyasından okunan değerlerle efekti yeniden kurar
    @SuppressWarnings("unchecked")
    public static FireworkEffect deserialize(Map<String, Object> map) {
        return builder()
                .flicker((Boolean) map.get("flicker"))
                .trail((Boolean) map.get("trail"))
                .withColor(((List<Color>) map.get("colors")).toArray(new Color[0]))
                .withFade(((List<Color>) map.get("fade-colors")).toArray(new Color[0]))
                .with(Type.valueOf((String) map.get("type")))
                .build();
    }

    public Map<String, Object> serialize() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("flicker", flicker);
        map.put("trail", trail);
        map.put("colors", colors);
        map.put("fade-colors", fadeColors);
        map.put("type", type.name());
        return map;
    }

    public List<Color> getColors() {
        return colors;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof FireworkEffect that
                && flicker == that.flicker
                && trail == that.trail
                && type == that.type
                && colors.equals(that.colors)
                && fadeColors.equals(that.fadeColors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flicker, trail, type, colors, fadeColors);
    }

    @Override
    public String toString() {
        return "FireworkEffect:" + serialize();
    }
}
