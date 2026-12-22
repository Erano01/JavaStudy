package me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products;

import java.util.Objects;

// ConcreteProduct -> com.velocitypowered.api.proxy.messages.LegacyChannelIdentifier (Minecraft 1.12 ve öncesi)
// Static factory method kullanmaz, constructor'ı public'tir: yaratmanın tek yolu var, o da tek bir isim vermek.
// MinecraftChannelIdentifier ile karşılaştır.
public final class LegacyChannelIdentifier implements ChannelIdentifier {

    private final String name;

    public LegacyChannelIdentifier(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("provided name is empty");
        }
        this.name = name;
    }

    @Override
    public String getId() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof LegacyChannelIdentifier that && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + " (legacy)";
    }
}
