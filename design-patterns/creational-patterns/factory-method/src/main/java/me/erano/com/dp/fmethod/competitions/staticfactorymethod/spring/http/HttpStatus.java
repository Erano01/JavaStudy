package me.erano.com.dp.fmethod.competitions.staticfactorymethod.spring.http;

// ConcreteProduct -> org.springframework.http.HttpStatus (sadece birkaç sabiti)
public enum HttpStatus implements HttpStatusCode {
    OK(200),
    NOT_FOUND(404),
    INTERNAL_SERVER_ERROR(500);

    private final int value;

    HttpStatus(int value) {
        this.value = value;
    }

    // Bilinmeyen kodda null döner
    public static HttpStatus resolve(int code) {
        for (HttpStatus status : values()) {
            if (status.value == code) {
                return status;
            }
        }
        return null;
    }

    @Override
    public int value() {
        return value;
    }

    @Override
    public boolean isError() {
        return value / 100 == 4 || value / 100 == 5;
    }

    @Override
    public String toString() {
        return value + " " + name();
    }
}
