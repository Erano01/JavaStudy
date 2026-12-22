package me.erano.com.builder.classic.endpoint.builders;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

// Üç builder'ın ortak ihtiyacı: adresin parçalarını biriktirip geçerli bir URI'ye çevirmek
// Pattern'de bir rolü yoktur, kod tekrarını önler.
final class RequestTarget {

    private String baseUrl;
    private String path = "";
    private final StringBuilder query = new StringBuilder();

    void baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    void path(String path) {
        this.path = path;
    }

    void queryParam(String name, String value) {
        // Parametre yoksa adreste "?" de olmaz
        query.append(query.isEmpty() ? "?" : "&").append(encode(name)).append("=").append(encode(value));
    }

    URI toUri() {
        if (baseUrl == null) {
            throw new IllegalStateException("baseUrl is required");
        }
        return URI.create(baseUrl + path + query);
    }

    // URLEncoder boşluğu "+" yapar, "%20" adresin her yerinde geçerlidir
    private static String encode(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
