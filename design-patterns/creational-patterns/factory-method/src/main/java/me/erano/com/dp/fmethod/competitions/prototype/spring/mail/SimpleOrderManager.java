package me.erano.com.dp.fmethod.competitions.prototype.spring.mail;

// Client -> Spring dokümanındaki SimpleOrderManager örneği
// Şablon mesaj bean olarak enjekte edilir: gönderen, konu gibi sabit alanlar koda değil configuration'a yazılır.
// Factory Method ile yapılsaydı: protected SimpleMailMessage createMessage()
// Tip hep aynıdır, değişen sadece alanların değerleridir. Bunun için alt sınıf yazmak gereksizdir.
public class SimpleOrderManager {

    private final MailSender mailSender;
    private final SimpleMailMessage templateMessage;

    public SimpleOrderManager(MailSender mailSender, SimpleMailMessage templateMessage) {
        this.mailSender = mailSender;
        this.templateMessage = templateMessage;
    }

    // Şablonun kendisi doldurulsaydı aynı anda gelen iki sipariş birbirinin alıcısını ezerdi (bean singleton'dır)
    public void placeOrder(String customerEmail, int orderNumber) {
        SimpleMailMessage message = new SimpleMailMessage(templateMessage);
        message.setTo(customerEmail);
        message.setText("Your order number is " + orderNumber);
        mailSender.send(message);
    }
}
