package me.erano.com.dp.afactory.competitions.dicontainer.spring;

import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.FileStorage;
import me.erano.com.dp.afactory.competitions.dicontainer.spring.products.MessageQueue;

// Client -> ne factory'yi ne de container'ı bilir, product'lar hazır gelir.
// Abstract Factory ile yazılsaydı constructor bir factory alır, product'ları ondan kendisi isterdi.
public class InvoiceService {

    private final FileStorage fileStorage;
    private final MessageQueue messageQueue;

    public InvoiceService(FileStorage fileStorage, MessageQueue messageQueue) {
        this.fileStorage = fileStorage;
        this.messageQueue = messageQueue;
    }

    public void createInvoice(int orderId) {
        String location = fileStorage.save("invoice-" + orderId + ".pdf");
        messageQueue.send("invoice ready: " + location);
    }
}
