package me.erano.com.builder.staticnested.endpoint;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

// Product -> immutable bir adres
// Gerçek bir kütüphaneden alınmadı.
//
// staticnested.okhttp.request örneğinden farkı: zorunlu değer (baseUrl) builder'ı başlatırken istenir.
// Unutulursa kod derlenmez. OkHttp'de url ayrı bir adımdır, unutulursa build() çalışma anında hata verir.
// Bu yöntem zorunlu değer az iken işe yarar, çoğalırsa step builder gerekir.
//
// classic.endpoint örneğinden farkı: tek sunum vardır, bu yüzden Director ve Builder arayüzü yoktur.
public final class Endpoint {

    private final String baseUrl;
    private final String path;
    private final String query;

    // private -> Endpoint yaratmanın tek yolu builder'dır
    private Endpoint(Builder builder) {
        this.baseUrl = builder.baseUrl;
        this.path = builder.path;
        this.query = builder.query.toString();
    }

    public static Builder builder(String baseUrl) {
        return new Builder(baseUrl);
    }

    public String getUrl() {
        return baseUrl + path + query;
    }

    @Override
    public String toString() {
        return getUrl();
    }

    public static final class Builder {

        private final String baseUrl;
        private String path = "";
        private final StringBuilder query = new StringBuilder();

        private Builder(String baseUrl) {
            this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl");
        }

        public Builder path(String path) {
            this.path = Objects.requireNonNull(path, "path");
            return this;
        }

        // Parametre yoksa adreste "?" de olmaz
        public Builder queryParam(String name, String value) {
            query.append(query.isEmpty() ? "?" : "&").append(encode(name)).append("=").append(encode(value));
            return this;
        }

        public Endpoint build() {
            return new Endpoint(this);
        }

        // URLEncoder boşluğu "+" yapar, "%20" adresin her yerinde geçerlidir
        private static String encode(String text) {
            return URLEncoder.encode(text, StandardCharsets.UTF_8).replace("+", "%20");
        }
    }
}
