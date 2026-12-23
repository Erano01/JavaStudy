package me.erano.com.builder.step.cassandra.createtable;

import me.erano.com.builder.step.cassandra.createtable.steps.CreateTableStart;

// com.datastax.oss.driver.api.querybuilder.SchemaBuilder (java-driver-query-builder 4.18.1)
// Zinciri başlatan static factory method'lar. Dönüş tipi DefaultCreateTable değil ilk adımdır.
//
//   createTable() -> CreateTableStart -> withPartitionKey() -> CreateTable -> withClusteringOrder()
//                    (build() yok)                             (build() var)  -> CreateTableWithOptions
//                                                                                (yeni kolon eklenemez)
//
// Cassandra'da satırın hangi sunucuda duracağını partition key belirler, onsuz tablo olmaz. Kural arayüzlere
// yazıldığı için eksik sorgu sunucuya gitmeden, derlenirken yakalanır.
//
// step.sponge.shapedcrafting'den farkı: orada adımlar build()'i miras alır, burada ilk adımda build() yoktur.
public final class SchemaBuilder {

    private SchemaBuilder() {
    }

    // Sadeleştirme: gerçekte isimler CqlIdentifier'a çevrilir (büyük/küçük harf ve tırnak kuralları).
    public static CreateTableStart createTable(String tableName) {
        return createTable(null, tableName);
    }

    public static CreateTableStart createTable(String keyspace, String tableName) {
        return new DefaultCreateTable(keyspace, tableName);
    }
}
