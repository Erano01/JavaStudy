package me.erano.com.builder.step.cassandra.createtable;

// com.datastax.oss.driver.api.querybuilder.BuildableQuery
// build() sadece buradadır. Bir adım bu arayüzden türemiyorsa o adımda sorgu bitirilemez.
public interface BuildableQuery {

    String asCql();

    default SimpleStatement build() {
        return new SimpleStatement(asCql());
    }
}
