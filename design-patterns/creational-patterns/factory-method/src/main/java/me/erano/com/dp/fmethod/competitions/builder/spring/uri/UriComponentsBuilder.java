package me.erano.com.dp.fmethod.competitions.builder.spring.uri;

import java.util.ArrayList;
import java.util.List;

// Builder -> org.springframework.web.util.UriComponentsBuilder
// Sorun hangi tipin yaratılacağı değil, çoğu isteğe bağlı parçalardan adım adım kurmaktır.
// Factory Method ile yapılsaydı: createUri(scheme, host, port, path, query, fragment) -> çoğu null geçilirdi.
//
// Sadeleştirme: encoding, şablon değişkenleri ({id}) ve userInfo yoktur.
public class UriComponentsBuilder {

    private String scheme;
    private String ssp;
    private String host;
    private int port = -1;
    private final StringBuilder path = new StringBuilder();
    private final List<String> queryParams = new ArrayList<>();
    private String fragment;

    protected UriComponentsBuilder() {
    }

    // Static factory method -> builder'ın kendisini yaratır
    public static UriComponentsBuilder newInstance() {
        return new UriComponentsBuilder();
    }

    public UriComponentsBuilder scheme(String scheme) {
        this.scheme = scheme;
        return this;
    }

    // mailto:, tel: gibi host'u olmayan adresler için
    // Diğer parçaları siler. Onlar da bunu siler, yani son çağrılan kazanır.
    public UriComponentsBuilder schemeSpecificPart(String ssp) {
        this.ssp = ssp;
        host = null;
        port = -1;
        path.setLength(0);
        queryParams.clear();
        return this;
    }

    public UriComponentsBuilder host(String host) {
        this.host = host;
        ssp = null;
        return this;
    }

    public UriComponentsBuilder port(int port) {
        this.port = port;
        ssp = null;
        return this;
    }

    public UriComponentsBuilder pathSegment(String... segments) {
        for (String segment : segments) {
            path.append('/').append(segment);
        }
        ssp = null;
        return this;
    }

    public UriComponentsBuilder queryParam(String name, Object value) {
        queryParams.add(name + "=" + value);
        ssp = null;
        return this;
    }

    public UriComponentsBuilder fragment(String fragment) {
        this.fragment = fragment;
        return this;
    }

    // Tipi alt sınıf değil, toplanan parçalar belirler
    public UriComponents build() {
        return ssp != null
                ? new OpaqueUriComponents(scheme, ssp, fragment)
                : new HierarchicalUriComponents(scheme, host, port, path.toString(), queryParams, fragment);
    }
}
