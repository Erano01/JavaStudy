package me.erano.com.dp.fmethod.competitions.prototype.spring.mail;

// org.springframework.mail.MailSender
@FunctionalInterface
public interface MailSender {

    void send(SimpleMailMessage message);
}
