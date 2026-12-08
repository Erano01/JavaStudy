package me.erano.com.gof.clock;

// ConcreteObserver
public class AnalogClock extends Widget implements Observer {

    private final ClockTimer subject;

    public AnalogClock(ClockTimer subject) {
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
        // 12 yönünden saat yönünde açılar
        int hourHand = subject.getHour() % 12 * 30 + subject.getMinute() / 2;
        int minuteHand = subject.getMinute() * 6;
        int secondHand = subject.getSecond() * 6;
        System.out.println("Analog: hour=" + hourHand + "°, minute=" + minuteHand + "°, second=" + secondHand + "°");
    }

    // Kitapta destructor'ın yaptığı iş
    public void close() {
        subject.detach(this);
    }
}
