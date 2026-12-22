package me.erano.com.builder.staticnested.okhttp.request;

import java.net.URI;
import java.util.Objects;

// Product -> okhttp3.Request (3.14.9)
// Immutable bir HTTP isteği. Değiştirilmez, newBuilder() ile değişik bir kopyası kurulur.
//
// bukkit.firework örneğinden farkı:
//   - Constructor product'ın alanlarını tek tek değil, builder'ın kendisini alır.
//   - Kontroller builder'dadır: metot ve body uyumu verildiği anda, url'in varlığı build()'de denetlenir.
//   - Hazır nesneden builder'a geri dönülebilir (newBuilder).
//
// Sadeleştirme: url gerçekte HttpUrl tipindedir. tag() ve cacheControl() yoktur.
public final class Request {

    private final URI url;
    private final String method;
    private final Headers headers;
    private final RequestBody body;

    // Gerçekte package-private'tır. İçteki sınıf dıştakinin private üyelerine erişebildiği için private da yeterlidir.
    private Request(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers.build();
        this.body = builder.body;
    }

    public URI url() {
        return url;
    }

    public String method() {
        return method;
    }

    public Headers headers() {
        return headers;
    }

    public String header(String name) {
        return headers.get(name);
    }

    // Body yoksa null döner
    public RequestBody body() {
        return body;
    }

    // Bu nesnenin değerleriyle dolu bir builder. Asıl nesne değişmez.
    public Builder newBuilder() {
        return new Builder(this);
    }

    @Override
    public String toString() {
        return "Request{method=" + method + ", url=" + url + "}";
    }

    // Gerçekte final değildir
    public static class Builder {

        private URI url;
        private String method;
        private Headers.Builder headers;
        private RequestBody body;

        public Builder() {
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        private Builder(Request request) {
            this.url = request.url;
            this.method = request.method;
            this.body = request.body;
            this.headers = request.headers.newBuilder();
        }

        public Builder url(String url) {
            this.url = URI.create(Objects.requireNonNull(url, "url == null"));
            return this;
        }

        public Builder header(String name, String value) {
            headers.set(name, value);
            return this;
        }

        public Builder addHeader(String name, String value) {
            headers.add(name, value);
            return this;
        }

        public Builder removeHeader(String name) {
            headers.removeAll(name);
            return this;
        }

        public Builder get() {
            return method("GET", null);
        }

        public Builder post(RequestBody body) {
            return method("POST", body);
        }

        // Birbirine bağlı iki değer tek metotta alınır, böylece builder tutarsız bir ara duruma düşmez
        public Builder method(String method, RequestBody body) {
            Objects.requireNonNull(method, "method == null");
            if (method.isEmpty()) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (body != null && !HttpMethod.permitsRequestBody(method)) {
                throw new IllegalArgumentException("method " + method + " must not have a request body.");
            }
            if (body == null && HttpMethod.requiresRequestBody(method)) {
                throw new IllegalArgumentException("method " + method + " must have a request body.");
            }
            this.method = method;
            this.body = body;
            return this;
        }

        // Zorunlu tek değer url'dir. Eksikliği ancak çalışma anında fark edilir (step builder bunu derlemede yakalar).
        public Request build() {
            if (url == null) {
                throw new IllegalStateException("url == null");
            }
            return new Request(this);
        }
    }
}
