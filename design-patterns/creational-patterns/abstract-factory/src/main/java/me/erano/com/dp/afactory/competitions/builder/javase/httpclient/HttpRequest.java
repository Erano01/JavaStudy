package me.erano.com.dp.afactory.competitions.builder.javase.httpclient;

import java.net.URI;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

// Product + Builder -> java.net.http.HttpRequest
//
// Neden Abstract Factory değil: seçilecek bir aile yok, yaratılan hep aynı sınıf.
// Zorluk parçalarda: URI zorunlu, gerisi isteğe bağlı.
// collaborations.builder.opentelemetry'den farkı: orada iki aile olduğu için builder'ı factory verir.
public final class HttpRequest {

    private final URI uri;
    private final String method;
    private final Map<String, String> headers;
    private final Duration timeout;
    private final String body;

    private HttpRequest(Builder builder) {
        this.uri = builder.uri;
        this.method = builder.method;
        // Builder sonradan değişse bile yaratılmış istek değişmez.
        this.headers = new LinkedHashMap<>(builder.headers);
        this.timeout = builder.timeout;
        this.body = builder.body;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return method + " " + uri + " headers=" + headers + " timeout=" + timeout + " body=" + body;
    }

    // Sadeleştirme: gerçekte Builder bir interface'tir, header birden fazla değer alabilir.
    public static final class Builder {

        private URI uri;
        private String method = "GET";
        private final Map<String, String> headers = new LinkedHashMap<>();
        private Duration timeout;
        private String body;

        private Builder() {
        }

        public Builder uri(URI uri) {
            this.uri = uri;
            return this;
        }

        public Builder header(String name, String value) {
            headers.put(name, value);
            return this;
        }

        public Builder timeout(Duration timeout) {
            this.timeout = timeout;
            return this;
        }

        public Builder GET() {
            this.method = "GET";
            this.body = null;
            return this;
        }

        public Builder POST(String body) {
            this.method = "POST";
            this.body = body;
            return this;
        }

        // Eksik istek hiç yaratılamaz.
        public HttpRequest build() {
            if (uri == null) {
                throw new IllegalStateException("uri is null");
            }
            return new HttpRequest(this);
        }
    }
}
