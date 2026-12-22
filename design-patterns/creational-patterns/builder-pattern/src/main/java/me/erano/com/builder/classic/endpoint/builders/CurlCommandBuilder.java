package me.erano.com.builder.classic.endpoint.builders;

// ConcreteBuilder -> terminale yapıştırılıp çalıştırılabilen curl komutu
public class CurlCommandBuilder implements RequestBuilder {

    private final RequestTarget target = new RequestTarget();
    private final StringBuilder options = new StringBuilder();

    @Override
    public RequestBuilder baseUrl(String baseUrl) {
        target.baseUrl(baseUrl);
        return this;
    }

    @Override
    public RequestBuilder path(String path) {
        target.path(path);
        return this;
    }

    @Override
    public RequestBuilder queryParam(String name, String value) {
        target.queryParam(name, value);
        return this;
    }

    @Override
    public RequestBuilder method(String method) {
        options.append(" -X ").append(method);
        return this;
    }

    @Override
    public RequestBuilder header(String name, String value) {
        options.append(" -H ").append(quote(name + ": " + value));
        return this;
    }

    // --data-raw: -d'den farklı olarak "@" ile başlayan metni dosya adı sanmaz
    @Override
    public RequestBuilder body(String body) {
        options.append(" --data-raw ").append(quote(body));
        return this;
    }

    public String getCommand() {
        return "curl " + quote(target.toUri().toString()) + options;
    }

    // Tek tırnak içinde tek tırnak yazılamaz: kapat, kaçışlı tırnak ekle, tekrar aç
    private static String quote(String text) {
        return "'" + text.replace("'", "'\\''") + "'";
    }
}
