package me.erano.com.builder.step.cassandra.createtable.steps;

import me.erano.com.builder.step.cassandra.createtable.BuildableQuery;
import me.erano.com.builder.step.cassandra.createtable.ClusteringOrder;

// Step 3 -> com.datastax.oss.driver.api.querybuilder.schema.CreateTableWithOptions
// Seçeneklere geçilince kolon metotları kaybolur: CQL'de de WITH ... kolonlardan sonra gelir.
// Sadeleştirme: gerçekte bu metotlar RelationStructure, RelationOptions ve OptionProvider arayüzlerinden
// gelir. withCompactStorage() ve compaction, caching gibi diğer seçenekler alınmadı.
public interface CreateTableWithOptions extends BuildableQuery {

    CreateTableWithOptions withClusteringOrder(String columnName, ClusteringOrder order);

    CreateTableWithOptions withOption(String name, Object value);

    default CreateTableWithOptions withComment(String comment) {
        return withOption("comment", comment);
    }

    default CreateTableWithOptions withDefaultTimeToLiveSeconds(int ttl) {
        return withOption("default_time_to_live", ttl);
    }
}
