package me.erano.com.dp.fmethod.competitions.staticfactorymethod.spring.http;

// ConcreteProduct -> org.springframework.http.DefaultHttpStatusCode
// public değildir, client bu sınıfa sadece HttpStatusCode olarak ulaşır.
final class DefaultHttpStatusCode implements HttpStatusCode {

    private final int value;

    DefaultHttpStatusCode(int value) {
        this.value = value;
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
    public boolean equals(Object other) {
        return other instanceof HttpStatusCode that && value == that.value();
    }

    @Override
    public int hashCode() {
        return value;
    }

    @Override
    public String toString() {
        return Integer.toString(value);
    }
}
