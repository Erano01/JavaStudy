package me.erano.com.gof.fontdialog;

// Colleague -> diğer widget'ları değil, yalnızca director'ını tanır
public abstract class Widget {

    private final DialogDirector director;

    protected Widget(DialogDirector director) {
        this.director = director;
    }

    protected void changed() {
        director.widgetChanged(this);
    }
}
