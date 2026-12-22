package me.erano.com.builder.classic.endpoint.builders;

import java.net.URI;
import java.nio.charset.StandardCharsets;

// ConcreteBuilder -> sunucuya gidecek ham HTTP/1.1 mesajı
// Adımların geliş sırasıyla mesajdaki sıra aynı değildir, parçalar getMessage()'a kadar biriktirilir.
public class HttpMessageBuilder implements RequestBuilder {

    private static final String CRLF = "\r\n";

    private final RequestTarget target = new RequestTarget();
    private final StringBuilder headers = new StringBuilder();
    private String method = "GET";
    private String body = "";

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
        this.method = method;
        return this;
    }

    @Override
    public RequestBuilder header(String name, String value) {
        headers.append(name).append(": ").append(value).append(CRLF);
        return this;
    }

    @Override
    public RequestBuilder body(String body) {
        this.body = body;
        return this;
    }

    // Host ve Content-Length'i client vermez, eldeki parçalardan bulunur
    public String getMessage() {
        URI uri = target.toUri();
        String path = uri.getRawPath().isEmpty() ? "/" : uri.getRawPath();
        String query = uri.getRawQuery() == null ? "" : "?" + uri.getRawQuery();

        StringBuilder message = new StringBuilder();
        message.append(method).append(" ").append(path).append(query).append(" HTTP/1.1").append(CRLF);
        message.append("Host: ").append(uri.getRawAuthority()).append(CRLF);
        message.append(headers);
        if (!body.isEmpty()) {
            message.append("Content-Length: ").append(body.getBytes(StandardCharsets.UTF_8).length).append(CRLF);
        }
        return message.append(CRLF).append(body).toString();
    }
}
