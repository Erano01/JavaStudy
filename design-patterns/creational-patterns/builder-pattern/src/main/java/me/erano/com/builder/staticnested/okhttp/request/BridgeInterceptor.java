package me.erano.com.builder.staticnested.okhttp.request;

// Client -> okhttp3.internal.http.BridgeInterceptor
// Kullanıcının isteğini ağa gidecek isteğe çevirir: eksik başlıkları tamamlar.
// Request immutable olduğu için kullanıcının nesnesine dokunmaz, newBuilder() ile yenisini kurar.
// Sadeleştirme: gerçekte intercept(Chain) metodudur, isteği gönderip yanıtı da işler. Cookie ve
// Transfer-Encoding başlıkları yoktur.
public final class BridgeInterceptor {

    public Request toNetworkRequest(Request userRequest) {
        Request.Builder requestBuilder = userRequest.newBuilder();

        RequestBody body = userRequest.body();
        if (body != null) {
            requestBuilder.header("Content-Type", body.contentType());
            requestBuilder.header("Content-Length", Long.toString(body.contentLength()));
        }
        if (userRequest.header("Host") == null) {
            requestBuilder.header("Host", userRequest.url().getHost());
        }
        if (userRequest.header("Connection") == null) {
            requestBuilder.header("Connection", "Keep-Alive");
        }
        if (userRequest.header("Accept-Encoding") == null && userRequest.header("Range") == null) {
            requestBuilder.header("Accept-Encoding", "gzip");
        }
        if (userRequest.header("User-Agent") == null) {
            requestBuilder.header("User-Agent", "okhttp/3.14.9");
        }
        return requestBuilder.build();
    }
}
