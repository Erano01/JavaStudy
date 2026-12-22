package me.erano.com.builder.step.cassandra.createtable.steps;

// Step 1 -> com.datastax.oss.driver.api.querybuilder.schema.CreateTableStart
// BuildableQuery değildir: build() yoktur. Tek çıkış yolu withPartitionKey()'dir.
public interface CreateTableStart extends OngoingPartitionKey {

    CreateTableStart ifNotExists();
}
