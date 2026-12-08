package me.erano.com.gof.fontdialog;

import java.util.Arrays;

// ConcreteMediator -> widget'ların birbirini nasıl etkilediği yalnızca burada yazılı
public class FontDialogDirector extends DialogDirector {

    private Button ok;
    private Button cancel;
    private ListBox fontList;
    private EntryField fontName;

    @Override
    protected void createWidgets() {
        ok = new Button(this, "OK");
        cancel = new Button(this, "Cancel");
        fontList = new ListBox(this);
        fontName = new EntryField(this);

        fontList.setList(Arrays.asList("Courier", "Helvetica", "Times Roman"));
        ok.setEnabled(false); // font adı boşken OK'e basılamaz
    }

    @Override
    public void widgetChanged(Widget changedWidget) {
        if (changedWidget == fontList) {
            fontName.setText(fontList.getSelection());
            updateOkButton();
        } else if (changedWidget == fontName) {
            updateOkButton();
        } else if (changedWidget == ok) {
            System.out.println("Font applied: " + fontName.getText() + ", dialog closed");
        } else if (changedWidget == cancel) {
            System.out.println("Dialog cancelled");
        }
    }

    private void updateOkButton() {
        ok.setEnabled(!fontName.getText().isEmpty());
    }

    // Gerçek bir arayüz olmadığı için kullanıcı hareketleri bu getter'lar üzerinden verilir
    public Button getOk() {
        return ok;
    }

    public Button getCancel() {
        return cancel;
    }

    public ListBox getFontList() {
        return fontList;
    }

    public EntryField getFontName() {
        return fontName;
    }
}
