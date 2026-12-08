package me.erano.com.gof.clock;

// ConcreteObserver
public class DigitalClock extends Widget implements Observer {

    private final ClockTimer subject;

    public DigitalClock(ClockTimer subject) {
        this.subject = subject;
        subject.attach(this);
    }

    @Override
    public void update(Subject changedSubject) {
        if (changedSubject == subject) {
            draw();
        }
    }

    @Override
    public void draw() {
        System.out.printf("Digital: %02d:%02d:%02d%n", subject.getHour(), subject.getMinute(), subject.getSecond());
    }

    // Kitapta destructor'ın yaptığı iş
    public void close() {
        subject.detach(this);
    }
}
