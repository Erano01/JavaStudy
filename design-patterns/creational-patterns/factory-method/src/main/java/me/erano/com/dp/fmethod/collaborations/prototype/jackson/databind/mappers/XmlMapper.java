package me.erano.com.dp.fmethod.collaborations.prototype.jackson.databind.mappers;

import java.util.Map;

// ConcreteCreator -> com.fasterxml.jackson.dataformat.xml.XmlMapper
public class XmlMapper extends ObjectMapper {

    public XmlMapper() {
    }

    protected XmlMapper(XmlMapper src) {
        super(src);
    }

    // Dönüş tipi daraltılmıştır (covariant)
    @Override
    public XmlMapper copy() {
        checkInvalidCopy(XmlMapper.class); // XmlMapper'ın alt sınıfları için de aynı kural
        return new XmlMapper(this);
    }

    // Sadeleştirme: gerçekte bu metot değişmez, XmlFactory farklı bir generator verir
    @Override
    public String writeValueAsString(Map<String, Object> value) {
        boolean indent = isEnabled(SerializationFeature.INDENT_OUTPUT);
        StringBuilder xml = new StringBuilder("<Report>");
        ordered(value).forEach((key, field) -> xml.append(indent ? "\n  " : "")
                .append('<').append(key).append('>').append(field).append("</").append(key).append('>'));
        return xml.append(indent ? "\n" : "").append("</Report>").toString();
    }
}
