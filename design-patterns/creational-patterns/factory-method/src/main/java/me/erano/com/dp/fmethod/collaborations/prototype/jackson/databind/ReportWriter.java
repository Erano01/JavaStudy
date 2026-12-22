package me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind;

import java.util.Map;

import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.ObjectMapper;
import me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers.SerializationFeature;

// Client -> paylaşılan mapper'ı bozmadan kendi ayarını yapmak ister
// new ObjectMapper() diyemez: verilen mapper'ın tipini ve ayarlarını bilmez, copy() ikisini de korur.
public class ReportWriter {

    private final ObjectMapper mapper;

    public ReportWriter(ObjectMapper shared) {
        this.mapper = shared.copy().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public String write(Map<String, Object> report) {
        return mapper.writeValueAsString(report);
    }
}
