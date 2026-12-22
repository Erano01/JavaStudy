package me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.factorymethod;

import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.DataSource;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.ResultSet;
import me.erano.com.dp.fmethod.competitions.strategy.spring.jdbc.products.Actor;

// ConcreteCreator -> Spring dokümanındaki ActorMappingQuery örneği
public class ActorMappingQuery extends MappingSqlQuery<Actor> {

    public ActorMappingQuery(DataSource dataSource) {
        super(dataSource, "select id, first_name, last_name from t_actor");
    }

    @Override
    protected Actor mapRow(ResultSet rs, int rowNum) {
        return new Actor(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"));
    }
}
