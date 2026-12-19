package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity;

import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.Channel;
import me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products.IoHandler;

// Channel'ları dinleyen thread grubu -> io.netty.channel.MultiThreadIoEventLoopGroup
// Aileye göre değişmez, aileye özel kısmı içindeki IoHandler'dır.
public class EventLoopGroup {

    private final IoHandler ioHandler;

    public EventLoopGroup(IoHandler ioHandler) {
        this.ioHandler = ioHandler;
    }

    // Product'ların neden aynı aileden olması gerektiği burada görülür.
    public void register(Channel channel) {
        if (!ioHandler.isCompatible(channel)) {
            throw new IllegalStateException(channel.getClass().getSimpleName()
                    + " cannot be used with " + ioHandler.getClass().getSimpleName());
        }
    }
}
