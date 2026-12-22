package me.erano.com.builder.staticnested.okhttp.request;

// okhttp3.internal.http.HttpMethod
// Sadeleştirme: PROPPATCH ve REPORT (WebDAV) yoktur.
final class HttpMethod {

    private HttpMethod() {
    }

    static boolean requiresRequestBody(String method) {
        return method.equals("POST") || method.equals("PUT") || method.equals("PATCH");
    }

    static boolean permitsRequestBody(String method) {
        return !(method.equals("GET") || method.equals("HEAD"));
    }
}
