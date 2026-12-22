package me.erano.com.builder.staticnested.bukkit.firework;

// org.bukkit.Color
// Sadeleştirme: sadece birkaç sabit ve fromRGB(int) bırakıldı. Gerçekte kırmızı, yeşil ve mavi ayrı tutulur,
// toString() da "Color:[rgb0x...]" biçimindedir.
public final class Color {

    public static final Color WHITE = fromRGB(0xFFFFFF);
    public static final Color RED = fromRGB(0xFF0000);
    public static final Color YELLOW = fromRGB(0xFFFF00);
    public static final Color ORANGE = fromRGB(0xFFA500);

    private final int rgb;

    private Color(int rgb) {
        this.rgb = rgb;
    }

    public static Color fromRGB(int rgb) {
        if ((rgb >> 24) != 0) {
            throw new IllegalArgumentException("Extrenuous data in: " + rgb);
        }
        return new Color(rgb);
    }

    public int asRGB() {
        return rgb;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Color that && rgb == that.rgb;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rgb);
    }

    @Override
    public String toString() {
        return String.format("#%06X", rgb);
    }
}
