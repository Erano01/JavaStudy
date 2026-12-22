package me.erano.com.builder.classic.endpoint;

import java.util.List;

// Kaydedilmiş bir HTTP isteğinin tanımı, Director'ın girdisi
// Product değildir: gof.rtf'teki RTF metninin karşılığıdır.
public record SavedRequest(String method, String baseUrl, String path, List<Param> queryParams, List<Param> headers,
                           String body) {

    // Map değil List tutulur, aynı isim birden fazla kez geçebilir
    public record Param(String name, String value) {
    }

    // body null olabilir
    public SavedRequest {
        queryParams = List.copyOf(queryParams);
        headers = List.copyOf(headers);
    }
}
