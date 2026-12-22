package me.erano.com.builder.staticnested.okhttp.request;

import java.nio.charset.StandardCharsets;

// okhttp3.RequestBody
// Sadeleştirme: gerçekte abstract'tır, içerik writeTo() ile akış olarak yazılır ve contentType MediaType tipindedir.
public final class RequestBody {

    private final String contentType;
    private final byte[] content;

    private RequestBody(String contentType, byte[] content) {
        this.contentType = contentType;
        this.content = content;
    }

    public static RequestBody create(String contentType, String content) {
        return new RequestBody(contentType, content.getBytes(StandardCharsets.UTF_8));
    }

    public String contentType() {
        return contentType;
    }

    public long contentLength() {
        return content.length;
    }
}
