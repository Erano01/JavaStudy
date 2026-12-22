package me.erano.com.builder.classic.endpoint.builders;

// Builder -> bir HTTP isteğinin parçaları
// Gerçek bir kütüphaneden alınmadı. Postman'deki "isteği kod olarak göster" özelliğine benzer.
//
// Metotlar ConcreteBuilder değil RequestBuilder döndürür, yoksa ikinci bir ConcreteBuilder yazılamazdı.
// Sonucu veren metot burada değildir: URI ile metnin ortak bir tipi yoktur (gof.rtf ile aynı sebep).
public interface RequestBuilder {

    RequestBuilder baseUrl(String baseUrl);

    RequestBuilder path(String path);

    RequestBuilder queryParam(String name, String value);

    // Aşağıdakiler her sunumda yer almaz, ilgilenmeyen builder override etmez
    default RequestBuilder method(String method) {
        return this;
    }

    default RequestBuilder header(String name, String value) {
        return this;
    }

    default RequestBuilder body(String body) {
        return this;
    }
}
