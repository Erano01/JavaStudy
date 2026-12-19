package me.erano.com.dp.afactory.competitions.dicontainer.spring.config;

import me.erano.com.dp.afactory.competitions.dicontainer.spring.container.GenericApplicationContext;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.FileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.MessageQueue;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.S3FileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.SqsMessageQueue;

// Canlı ortamın ailesi -> Spring'de genelde @Configuration @Profile("aws")
public class AwsConfig implements ApplicationContextInitializer {

    @Override
    public void initialize(GenericApplicationContext context) {
        context.registerBean(FileStorage.class, S3FileStorage::new);
        context.registerBean(MessageQueue.class, SqsMessageQueue::new);
    }
}
