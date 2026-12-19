package me.erano.com.dp.afactory.collaborations.proxy.spring.jms.products;

// ConcreteProduct -> com.ibm.mq.jms.MQQueue
public class MQQueue implements Queue {

    private final String name;

    public MQQueue(String name) {
        this.name = name;
    }

    @Override
    public String getQueueName() {
        return name;
    }

    @Override
    public String toString() {
        return "queue:///" + name; // IBM MQ URI formatı (queue manager adı boş: bağlı olunan QM)
    }
}
