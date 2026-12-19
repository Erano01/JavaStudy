package me.erano.com.dp.afactory.competitions.dicontainer.spring.config;

import me.erano.com.dp.afactory.competitions.dicontainer.spring.container.GenericApplicationContext;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.FileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.InMemoryMessageQueue;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.LocalFileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.MessageQueue;

// Geliştirme ortamının ailesi -> Spring'de genelde @Configuration @Profile("local")
public class LocalConfig implements ApplicationContextInitializer {

    @Override
    public void initialize(GenericApplicationContext context) {
        context.registerBean(FileStorage.class, LocalFileStorage::new);
        context.registerBean(MessageQueue.class, InMemoryMessageQueue::new);
    }
}
