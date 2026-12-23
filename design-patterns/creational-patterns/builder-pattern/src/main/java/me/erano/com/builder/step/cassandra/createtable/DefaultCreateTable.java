package me.erano.com.builder.step.cassandra.createtable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import me.erano.com.builder.step.cassandra.createtable.steps.CreateTable;
import me.erano.com.builder.step.cassandra.createtable.steps.CreateTableStart;
import me.erano.com.builder.step.cassandra.createtable.steps.CreateTableWithOptions;

// ConcreteBuilder -> com.datastax.oss.driver.internal.querybuilder.schema.DefaultCreateTable
// Bütün adımları uygular. Sponge'dan farkı immutable olmasıdır: her metot this değil yeni nesne döner,
// yarım kalmış bir sorgudan birbirini etkilemeyen birden fazla tablo türetilebilir.
// Sadeleştirme: gerçekte public'tir ve Guava'nın ImmutableMap/ImmutableSet sınıflarını kullanır.
final class DefaultCreateTable implements CreateTableStart, CreateTable, CreateTableWithOptions {

    private final String keyspace;
    private final String tableName;
    private final boolean ifNotExists;
    private final Map<String, DataType> columnsInOrder;
    private final List<String> partitionKeyColumns;
    private final List<String> clusteringKeyColumns;
    private final List<String> staticColumns;
    private final Map<String, ClusteringOrder> orderings;
    private final Map<String, Object> options;

    DefaultCreateTable(String keyspace, String tableName) {
        this(keyspace, tableName, false, Map.of(), List.of(), List.of(), List.of(), Map.of(), Map.of());
    }

    private DefaultCreateTable(String keyspace, String tableName, boolean ifNotExists,
            Map<String, DataType> columnsInOrder, List<String> partitionKeyColumns,
            List<String> clusteringKeyColumns, List<String> staticColumns,
            Map<String, ClusteringOrder> orderings, Map<String, Object> options) {
        this.keyspace = keyspace;
        this.tableName = tableName;
        this.ifNotExists = ifNotExists;
        this.columnsInOrder = columnsInOrder;
        this.partitionKeyColumns = partitionKeyColumns;
        this.clusteringKeyColumns = clusteringKeyColumns;
        this.staticColumns = staticColumns;
        this.orderings = orderings;
        this.options = options;
    }

    @Override
    public CreateTableStart ifNotExists() {
        return new DefaultCreateTable(keyspace, tableName, true, columnsInOrder, partitionKeyColumns,
                clusteringKeyColumns, staticColumns, orderings, options);
    }

    @Override
    public CreateTable withPartitionKey(String columnName, DataType dataType) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists,
                append(columnsInOrder, columnName, dataType), append(partitionKeyColumns, columnName),
                clusteringKeyColumns, staticColumns, orderings, options);
    }

    @Override
    public CreateTable withClusteringColumn(String columnName, DataType dataType) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists,
                append(columnsInOrder, columnName, dataType), partitionKeyColumns,
                append(clusteringKeyColumns, columnName), staticColumns, orderings, options);
    }

    @Override
    public CreateTable withColumn(String columnName, DataType dataType) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists,
                append(columnsInOrder, columnName, dataType), partitionKeyColumns,
                clusteringKeyColumns, staticColumns, orderings, options);
    }

    @Override
    public CreateTable withStaticColumn(String columnName, DataType dataType) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists,
                append(columnsInOrder, columnName, dataType), partitionKeyColumns,
                clusteringKeyColumns, append(staticColumns, columnName), orderings, options);
    }

    @Override
    public CreateTableWithOptions withClusteringOrder(String columnName, ClusteringOrder order) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists, columnsInOrder, partitionKeyColumns,
                clusteringKeyColumns, staticColumns, append(orderings, columnName, order), options);
    }

    @Override
    public CreateTableWithOptions withOption(String name, Object value) {
        return new DefaultCreateTable(keyspace, tableName, ifNotExists, columnsInOrder, partitionKeyColumns,
                clusteringKeyColumns, staticColumns, orderings, append(options, name, value));
    }

    // Çağrı sırası ne olursa olsun CQL'in istediği sırayla yazar
    @Override
    public String asCql() {
        StringBuilder builder = new StringBuilder("CREATE TABLE ");
        if (ifNotExists) {
            builder.append("IF NOT EXISTS ");
        }
        if (keyspace != null) {
            builder.append(keyspace).append('.');
        }
        builder.append(tableName);
        if (columnsInOrder.isEmpty()) {
            return builder.toString();
        }

        boolean singlePrimaryKey = partitionKeyColumns.size() == 1 && clusteringKeyColumns.isEmpty();
        List<String> definitions = new ArrayList<>();
        columnsInOrder.forEach((name, dataType) -> {
            String definition = name + " " + dataType.asCql();
            if (singlePrimaryKey && partitionKeyColumns.contains(name)) {
                definition += " PRIMARY KEY";
            } else if (staticColumns.contains(name)) {
                definition += " STATIC";
            }
            definitions.add(definition);
        });
        if (!singlePrimaryKey) {
            definitions.add(primaryKey());
        }
        builder.append(" (").append(String.join(",", definitions)).append(')');

        List<String> with = new ArrayList<>();
        if (!orderings.isEmpty()) {
            List<String> orders = new ArrayList<>();
            orderings.forEach((name, order) -> orders.add(name + " " + order));
            with.add("CLUSTERING ORDER BY (" + String.join(",", orders) + ")");
        }
        // Sadeleştirme: gerçekte Map değerleri de {'class':'...'} biçiminde yazılır (OptionsUtils)
        options.forEach((name, value) -> with.add(name + "=" + (value instanceof String ? "'" + value + "'" : value)));
        if (!with.isEmpty()) {
            builder.append(" WITH ").append(String.join(" AND ", with));
        }
        return builder.toString();
    }

    // Birden fazla partition key ayrı paranteze girer: PRIMARY KEY((a,b),c)
    // Gerçekte CqlHelper.buildPrimaryKey
    private String primaryKey() {
        String partition = String.join(",", partitionKeyColumns);
        if (partitionKeyColumns.size() > 1) {
            partition = "(" + partition + ")";
        }
        List<String> keys = new ArrayList<>();
        keys.add(partition);
        keys.addAll(clusteringKeyColumns);
        return "PRIMARY KEY(" + String.join(",", keys) + ")";
    }

    @Override
    public String toString() {
        return asCql();
    }

    // Gerçekte ImmutableCollections.append
    private static <V> Map<String, V> append(Map<String, V> map, String key, V value) {
        Map<String, V> copy = new LinkedHashMap<>(map);
        copy.put(key, value);
        return Collections.unmodifiableMap(copy);
    }

    private static List<String> append(List<String> list, String value) {
        List<String> copy = new ArrayList<>(list);
        copy.add(value);
        return Collections.unmodifiableList(copy);
    }
}
