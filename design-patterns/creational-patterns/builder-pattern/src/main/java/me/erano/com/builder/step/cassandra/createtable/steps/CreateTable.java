package me.erano.com.builder.step.cassandra.createtable.steps;

import me.erano.com.builder.step.cassandra.createtable.BuildableQuery;
import me.erano.com.builder.step.cassandra.createtable.DataType;

// Step 2 -> com.datastax.oss.driver.api.querybuilder.schema.CreateTable
// Partition key var, sorgu artık geçerli: build() açıldı. Kolonlar istenen sırada eklenir.
public interface CreateTable extends BuildableQuery, OngoingPartitionKey, CreateTableWithOptions {

    // Aynı partition içindeki satırların sırasını belirler
    CreateTable withClusteringColumn(String columnName, DataType dataType);

    CreateTable withColumn(String columnName, DataType dataType);

    // Partition'daki bütün satırlar için tek değer
    CreateTable withStaticColumn(String columnName, DataType dataType);
}
