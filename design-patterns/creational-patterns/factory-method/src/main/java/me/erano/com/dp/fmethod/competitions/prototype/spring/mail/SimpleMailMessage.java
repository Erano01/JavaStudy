package me.erano.com.dp.fmethod.competitions.prototype.spring.mail;

import java.util.Arrays;

// Prototype -> org.springframework.mail.SimpleMailMessage
// jMonkeyEngine örneğinden farkı: clone() değil copy constructor kullanır.
// Client somut tipi zaten bildiği için bu yeterlidir. Spatial'da tip bilinmez, orada polimorfik clone() şarttır.
// Sadeleştirme: gerçekte replyTo, bcc ve sentDate de vardır.
public class SimpleMailMessage {

    private String from;
    private String[] to;
    private String[] cc;
    private String subject;
    private String text;

    public SimpleMailMessage() {
    }

    // Diziler de kopyalanır, yoksa kopyanın alıcısını değiştirmek şablonu bozardı
    public SimpleMailMessage(SimpleMailMessage original) {
        this.from = original.from;
        this.to = copyOrNull(original.to);
        this.cc = copyOrNull(original.cc);
        this.subject = original.subject;
        this.text = original.text;
    }

    private static String[] copyOrNull(String[] state) {
        return state != null ? state.clone() : null;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setTo(String... to) {
        this.to = to;
    }

    public void setCc(String... cc) {
        this.cc = cc;
    }

    public String[] getCc() {
        return cc;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "from=" + from + " to=" + Arrays.toString(to) + " cc=" + Arrays.toString(cc)
                + " subject=" + subject + " text=" + text;
    }
}
