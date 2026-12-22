package me.erano.com.builder.step.cassandra.createtable;

// Product -> com.datastax.oss.driver.api.core.cql.SimpleStatement
// Sunucuya gönderilmeye hazır sorgu.
// Sadeleştirme: gerçekte interface'tir, sorgu parametrelerini ve timeout gibi ayarları da taşır.
public record SimpleStatement(String query) {
}
