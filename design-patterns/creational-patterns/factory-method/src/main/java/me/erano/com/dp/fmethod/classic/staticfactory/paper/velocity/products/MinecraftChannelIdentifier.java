package me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products;

import java.util.Objects;

// ConcreteProduct -> com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier (Minecraft 1.13 ve sonrası)
// "namespace:name" biçimindeki kanal adı, ör. "minecraft:brand"
//
// Dikkat: bu GoF Factory Method değildir. Creator hiyerarşisi ve override yoktur, product'ı kendi sınıfı yaratır.
//
// Neden Factory Method değil:
//   Factory Method, hangi sınıfın yaratılacağına alt sınıf karar versin diye vardır. Burada verilecek karar yoktur:
//   her metot aynı final sınıfı döner, değişen sadece girdinin biçimidir. Factory Method kullanılsaydı
//   tek product için boşuna bir Creator sınıfı yazılır, kanal adı almak için önce onun nesnesi yaratılırdı.
//
// Neden constructor değil:
//   1. forDefaultNamespace(String) ile from(String) aynı parametreyi alır, iki constructor olarak yazılamaz.
//   2. Metot adı girdinin ne olduğunu söyler: sadece isim mi, "namespace:name" metni mi?
//
// Neden static: metot çağrılırken ortada henüz nesne yoktur.
// Neden constructor private: client yukarıdaki metotlardan birini seçmek zorunda kalır.
//
// Sadeleştirme: gerçekte net.kyori.adventure.key.Key alan from(Key) ve asKey() da vardır.
public final class MinecraftChannelIdentifier implements ChannelIdentifier {

    // Gerçekte Key.MINECRAFT_NAMESPACE
    private static final String MINECRAFT_NAMESPACE = "minecraft";

    private final String namespace;
    private final String name;

    private MinecraftChannelIdentifier(String namespace, String name) {
        this.namespace = namespace;
        this.name = name;
    }

    // static factory method -> sadece isim verilir. Gerçekte de create()'i çağırmaz, isim kontrol edilmez.
    public static MinecraftChannelIdentifier forDefaultNamespace(String name) {
        return new MinecraftChannelIdentifier(MINECRAFT_NAMESPACE, name);
    }

    // static factory method -> iki parça ayrı verilir ve kontrol edilir
    // Sadeleştirme: karakter kontrolü gerçekte Key.parseableNamespace() ve Key.parseableValue() ile yapılır.
    public static MinecraftChannelIdentifier create(String namespace, String name) {
        checkArgument(namespace != null && !namespace.isEmpty(), "namespace is null or empty");
        checkArgument(name != null, "name is null");
        checkArgument(namespace.matches("[a-z0-9_.-]*"),
                "namespace is not valid, must match: [a-z0-9_.-] got " + namespace);
        checkArgument(name.matches("[a-z0-9/._-]*"),
                "name is not valid, must match: [a-z0-9/._-] got " + name);
        return new MinecraftChannelIdentifier(namespace, name);
    }

    // static factory method -> "namespace:name" metnini ayırır, namespace yoksa "minecraft" kabul eder
    public static MinecraftChannelIdentifier from(String identifier) {
        int colonPos = identifier.indexOf(':');
        if (colonPos == -1) {
            return create(MINECRAFT_NAMESPACE, identifier);
        } else if (colonPos == 0) {
            return create(MINECRAFT_NAMESPACE, identifier.substring(1));
        }
        return create(identifier.substring(0, colonPos), identifier.substring(colonPos + 1));
    }

    // Gerçekte Guava Preconditions.checkArgument()
    private static void checkArgument(boolean expression, String message) {
        if (!expression) {
            throw new IllegalArgumentException(message);
        }
    }

    public String getNamespace() {
        return namespace;
    }

    public String getName() {
        return name;
    }

    @Override
    public String getId() {
        return namespace + ":" + name;
    }

    // Cache yoktur, her çağrı yeni nesne yaratır. Aynı kanalı gösteren nesneler equals() ile eşittir.
    @Override
    public boolean equals(Object other) {
        return other instanceof MinecraftChannelIdentifier that
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namespace, name);
    }

    @Override
    public String toString() {
        return namespace + ":" + name + " (modern)";
    }
}
