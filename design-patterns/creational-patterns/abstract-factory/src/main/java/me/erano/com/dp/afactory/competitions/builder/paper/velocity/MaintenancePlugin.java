package me.erano.com.dp.afactory.competitions.builder.paper.velocity;

// Client -> ProxyPingEvent'i dinleyen bir Velocity plugin'i
// Sadece açıklamayı değiştirir, yanıtın diğer alanlarını bilmesi gerekmez.
public class MaintenancePlugin {

    public ServerPing onProxyPing(ServerPing ping) {
        return ping.asBuilder()
                .description("Bakımdayız")
                .build();
    }
}
