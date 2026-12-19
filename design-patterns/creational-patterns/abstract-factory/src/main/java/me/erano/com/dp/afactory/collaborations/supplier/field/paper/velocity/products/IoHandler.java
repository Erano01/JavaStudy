package me.erano.com.dp.afactory.collaborations.supplier.field.paper.velocity.products;

// AbstractProduct -> io.netty.channel.IoHandler
// Channel'lardaki olayları (veri geldi, bağlantı açıldı) işletim sisteminden öğrenir.
public interface IoHandler {

    // Handler sadece kendi ailesinin channel'larını dinleyebilir.
    boolean isCompatible(Channel channel);
}
