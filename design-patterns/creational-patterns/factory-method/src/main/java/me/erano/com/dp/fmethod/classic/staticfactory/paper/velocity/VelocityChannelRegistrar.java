package me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity;

import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.ChannelIdentifier;
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.LegacyChannelIdentifier;
import me.erano.com.dp.fmethod.classic.staticfactory.paper.velocity.products.MinecraftChannelIdentifier;

// Client -> com.velocitypowered.proxy.util.VelocityChannelRegistrar
// Proxy'nin tanıdığı kanalları tutar. Eski kanalları yeni sürümdeki oyunculara yeni biçimde bildirir.
// Sadeleştirme: unregister() ve oyuncunun protokol sürümüne göre seçim yapan getChannelsForProtocol() yoktur.
public class VelocityChannelRegistrar {

    private final Map<String, ChannelIdentifier> identifierMap = new ConcurrentHashMap<>();

    public void register(ChannelIdentifier... identifiers) {
        for (ChannelIdentifier identifier : identifiers) {
            identifierMap.put(identifier.getId(), identifier);
            // Eski kanal iki adla da bulunabilsin
            if (identifier instanceof LegacyChannelIdentifier) {
                identifierMap.put(transformLegacyToModernChannel(identifier.getId()), identifier);
            }
        }
    }

    public ChannelIdentifier getFromId(String id) {
        return identifierMap.get(id);
    }

    // Minecraft 1.13 ve sonrası için
    public Collection<ChannelIdentifier> getModernChannelIds() {
        Collection<ChannelIdentifier> ids = new HashSet<>();
        for (ChannelIdentifier value : identifierMap.values()) {
            if (value instanceof MinecraftChannelIdentifier) {
                ids.add(value);
            } else {
                // Elde "namespace:name" metni var -> from()
                ids.add(MinecraftChannelIdentifier.from(transformLegacyToModernChannel(value.getId())));
            }
        }
        return ids;
    }

    // Gerçekte PluginMessageUtil'dedir. Sadeleştirme: REGISTER, UNREGISTER ve MC|Brand için de özel karşılıklar vardır.
    private static String transformLegacyToModernChannel(String name) {
        if (name.indexOf(':') != -1) {
            return name;
        }
        if (name.equals("BungeeCord")) {
            return "bungeecord:main";
        }
        return "legacy:" + name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9\\-_]*", "");
    }
}
