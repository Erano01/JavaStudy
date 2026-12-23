package me.erano.com.builder.step.cassandra.createtable;

// com.datastax.oss.driver.api.core.type.DataType
// Sadeleştirme: gerçekte interface'tir, sabitler DataTypes içindedir ve list<text> gibi parametreli tipler de vardır.
public enum DataType {
    UUID, TIMEUUID, TEXT, INT, TIMESTAMP;

    public String asCql() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }
}
