package me.erano.com.dp.fmethod.competitions.builder.spring.uri;

// Product -> org.springframework.web.util.UriComponents, kurulduktan sonra değişmez
public abstract class UriComponents {

    protected final String scheme;
    protected final String fragment;

    protected UriComponents(String scheme, String fragment) {
        this.scheme = scheme;
        this.fragment = fragment;
    }

    public abstract String toUriString();

    @Override
    public final String toString() {
        return toUriString();
    }
}
