package me.erano.com.builder.classic.endpoint;

import me.erano.com.builder.classic.endpoint.builders.RequestBuilder;

// Director -> isteğin tanımını okuyup builder'a parça parça bildirir
// Neyin kurulduğunu bilmez, bu yüzden sonucu da döndürmez. Client onu ConcreteBuilder'dan alır.
public class RequestExporter {

    public void export(SavedRequest request, RequestBuilder builder) {
        builder.method(request.method())
                .baseUrl(request.baseUrl())
                .path(request.path());
        for (SavedRequest.Param param : request.queryParams()) {
            builder.queryParam(param.name(), param.value());
        }
        for (SavedRequest.Param header : request.headers()) {
            builder.header(header.name(), header.value());
        }
        if (request.body() != null) {
            builder.body(request.body());
        }
    }
}
