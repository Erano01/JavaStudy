package me.erano.com.gof.fontdialog;

import java.util.ArrayList;
import java.util.List;

// ConcreteColleague
public class ListBox extends Widget {

    private List<String> items = new ArrayList<>();
    private String selection;

    public ListBox(DialogDirector director) {
        super(director);
    }

    public void setList(List<String> items) {
        this.items = new ArrayList<>(items);
    }

    public String getSelection() {
        return selection;
    }

    // Kullanıcı listeden bir eleman seçer (kitapta HandleMouse)
    public void select(String item) {
        if (!items.contains(item)) {
            throw new IllegalArgumentException("Listede yok: " + item);
        }
        selection = item;
        changed();
    }
}
