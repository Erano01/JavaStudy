package me.erano.com.dp.fmethod.competitions.builder.spring.uri;

// ConcreteProduct -> org.springframework.web.util.OpaqueUriComponents (public değildir)
final class OpaqueUriComponents extends UriComponents {

    private final String ssp;

    OpaqueUriComponents(String scheme, String ssp, String fragment) {
        super(scheme, fragment);
        this.ssp = ssp;
    }

    @Override
    public String toUriString() {
        return (scheme != null ? scheme + ":" : "") + ssp + (fragment != null ? "#" + fragment : "");
    }
}
