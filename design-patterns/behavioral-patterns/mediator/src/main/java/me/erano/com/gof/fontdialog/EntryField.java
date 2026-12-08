package me.erano.com.gof.fontdialog;

// ConcreteColleague
public class EntryField extends Widget {

    private String text = "";

    public EntryField(DialogDirector director) {
        super(director);
    }

    public String getText() {
        return text;
    }

    // Director tarafından çağrılır, director'a tekrar haber vermez
    public void setText(String text) {
        this.text = text;
    }

    // Kullanıcı alana yazar (kitapta HandleMouse)
    public void type(String text) {
        this.text = text;
        changed();
    }
}
