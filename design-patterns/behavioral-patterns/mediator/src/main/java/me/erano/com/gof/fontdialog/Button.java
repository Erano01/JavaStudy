package me.erano.com.gof.fontdialog;

// ConcreteColleague
public class Button extends Widget {

    private final String text;
    private boolean enabled = true;

    public Button(DialogDirector director, String text) {
        super(director);
        this.text = text;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    // Kullanıcı butona basar (kitapta HandleMouse)
    public void press() {
        if (enabled) {
            changed();
        } else {
            System.out.println(text + " is disabled");
        }
    }
}
