package me.erano.com.dp.fmethod.competitions.builder.spring.uri;

import java.util.List;

// ConcreteProduct -> org.springframework.web.util.HierarchicalUriComponents (public değildir)
final class HierarchicalUriComponents extends UriComponents {

    private final String host;
    private final int port;
    private final String path;
    private final List<String> queryParams;

    HierarchicalUriComponents(String scheme, String host, int port, String path, List<String> queryParams, String fragment) {
        super(scheme, fragment);
        this.host = host;
        this.port = port;
        this.path = path;
        this.queryParams = List.copyOf(queryParams); // builder kullanılmaya devam ederse product etkilenmez
    }

    @Override
    public String toUriString() {
        StringBuilder uri = new StringBuilder();
        if (scheme != null) {
            uri.append(scheme).append(':');
        }
        if (host != null) {
            uri.append("//").append(host);
            if (port != -1) {
                uri.append(':').append(port);
            }
        }
        uri.append(path);
        if (!queryParams.isEmpty()) {
            uri.append('?').append(String.join("&", queryParams));
        }
        if (fragment != null) {
            uri.append('#').append(fragment);
        }
        return uri.toString();
    }
}
