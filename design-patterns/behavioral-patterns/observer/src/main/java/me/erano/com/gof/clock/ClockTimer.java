package me.erano.com.gof.clock;

// ConcreteSubject
public class ClockTimer extends Subject {

    private static final int SECONDS_PER_DAY = 24 * 60 * 60;

    private int secondOfDay;

    public ClockTimer(int hour, int minute, int second) {
        this.secondOfDay = hour * 3600 + minute * 60 + second;
    }

    public int getHour() {
        return secondOfDay / 3600;
    }

    public int getMinute() {
        return secondOfDay / 60 % 60;
    }

    public int getSecond() {
        return secondOfDay % 60;
    }

    // Kitapta bunu her saniye bir zamanlayıcı çağırır
    public void tick() {
        secondOfDay = (secondOfDay + 1) % SECONDS_PER_DAY;
        notifyObservers();
    }
}
