package me.erano.com.gof.fontdialog;

// Mediator
public abstract class DialogDirector {

    public void showDialog() {
        createWidgets();
        System.out.println("Dialog opened");
    }

    public abstract void widgetChanged(Widget changedWidget);

    protected abstract void createWidgets();
}
