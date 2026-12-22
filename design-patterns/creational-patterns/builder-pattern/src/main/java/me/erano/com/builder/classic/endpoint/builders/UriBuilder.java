package me.erano.com.builder.classic.endpoint.builders;

import java.net.URI;

// ConcreteBuilder -> sadece adres
// method, header ve body adreste yer almaz, bu adımları yok sayar (gof.rtf'teki ASCIIConverter gibi).
public class UriBuilder implements RequestBuilder {

    private final RequestTarget target = new RequestTarget();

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

    public URI getUri() {
        return target.toUri();
    }
}
