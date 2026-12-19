package me.erano.com.dp.afactory.competitions.builder.paper.velocity;

// Product + Builder -> com.velocitypowered.api.proxy.server.ServerPing
// Oyuncunun sunucu listesinde gördüğü yanıt.
//
// Neden Abstract Factory değil: tek product var, zorluk isteğe bağlı alanlarının çokluğunda.
public final class ServerPing {

    private final String version;
    private final int onlinePlayers;
    private final int maximumPlayers;
    private final String description;

    private ServerPing(Builder builder) {
        this.version = builder.version;
        this.onlinePlayers = builder.onlinePlayers;
        this.maximumPlayers = builder.maximumPlayers;
        this.description = builder.description;
    }

    public static Builder builder() {
        return new Builder();
    }

    // Nesne değişmez olduğu için "değiştirmek", değerleriyle dolu bir builder açıp yenisini kurmaktır.
    // Bu yönüyle Prototype'a benzer: başlangıç noktası var olan bir nesnedir.
    public Builder asBuilder() {
        return new Builder()
                .version(version)
                .onlinePlayers(onlinePlayers)
                .maximumPlayers(maximumPlayers)
                .description(description);
    }

    @Override
    public String toString() {
        return description + " [" + onlinePlayers + "/" + maximumPlayers + "] " + version;
    }

    public static final class Builder {

        private String version = "Unknown";
        private int onlinePlayers;
        private int maximumPlayers;
        private String description;

        private Builder() {
        }

        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public Builder onlinePlayers(int onlinePlayers) {
            this.onlinePlayers = onlinePlayers;
            return this;
        }

        public Builder maximumPlayers(int maximumPlayers) {
            this.maximumPlayers = maximumPlayers;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public ServerPing build() {
            if (description == null) {
                throw new IllegalStateException("no server description supplied");
            }
            return new ServerPing(this);
        }
    }
}
