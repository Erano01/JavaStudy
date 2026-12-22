package me.erano.com.dp.fmethod.competitions.staticfactorymethod.spring.http;

// Product -> org.springframework.http.HttpStatusCode (Spring 6)
// Neden Factory Method değil: sealed olduğu için bütün implementasyonlar bellidir, alt sınıfla genişletilmesi istenmez.
// Kararı verecek bilgi (code) parametrede olduğu için Creator nesnesine de gerek yoktur.
// Sadeleştirme: is2xxSuccessful(), is4xxClientError() ... yerine sadece isError() bırakıldı.
public sealed interface HttpStatusCode permits HttpStatus, DefaultHttpStatusCode {

    int value();

    boolean isError();

    // static factory method -> tanınan kodda hazır enum sabitini döner, tanınmayanda yeni nesne yaratır
    static HttpStatusCode valueOf(int code) {
        if (code < 100 || code > 999) {
            throw new IllegalArgumentException("Status code '" + code + "' should be a three-digit positive integer");
        }
        HttpStatus status = HttpStatus.resolve(code);
        return status != null ? status : new DefaultHttpStatusCode(code);
    }
}
