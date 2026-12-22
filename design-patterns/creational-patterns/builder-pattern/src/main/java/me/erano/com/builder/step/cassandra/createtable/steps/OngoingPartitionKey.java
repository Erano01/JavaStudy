package me.erano.com.builder.step.cassandra.createtable.steps;

import me.erano.com.builder.step.cassandra.createtable.DataType;

// com.datastax.oss.driver.api.querybuilder.schema.OngoingPartitionKey
// Hem ilk adım hem CreateTable bundan türer: ilk key zorunludur, sonrakiler composite partition key yapar.
public interface OngoingPartitionKey {

    CreateTable withPartitionKey(String columnName, DataType dataType);
}
