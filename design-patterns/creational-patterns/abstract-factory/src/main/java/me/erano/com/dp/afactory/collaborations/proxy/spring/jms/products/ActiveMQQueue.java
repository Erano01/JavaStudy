package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

// ConcreteProduct -> org.apache.activemq.command.ActiveMQQueue
public class ActiveMQQueue implements Queue {

    private final String name;

    public ActiveMQQueue(String name) {
        this.name = name;
    }

    @Override
    public String getQueueName() {
        return name;
    }

    @Override
    public String toString() {
        return "queue://" + name;
    }
}
