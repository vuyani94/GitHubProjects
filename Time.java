public class Time {

    private int hours;
    private int minutes;
    private int seconds;

    public Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    // Instance method
    public void incrementSecond() {
        seconds++;

        if (seconds == 60) {
            seconds = 0;
            minutes++;
        }

        if (minutes == 60) {
            minutes = 0;
            hours++;
        }

        if (hours == 24) {
            hours = 0;
        }
    }

    // Instance method
    public void decrementSecond() {

        if (hours == 0 && minutes == 0 && seconds == 0) {
            return;
        }

        seconds--;

        if (seconds < 0) {
            seconds = 59;
            minutes--;
        }

        if (minutes < 0) {
            minutes = 59;
            hours--;
        }
    }

    // Instance method
    public Time add(Time other) {

        int s = seconds + other.seconds;
        int m = minutes + other.minutes;
        int h = hours + other.hours;

        if (s >= 60) {
            s -= 60;
            m++;
        }

        if (m >= 60) {
            m -= 60;
            h++;
        }

        if (h >= 24) {
            h -= 24;
        }

        return new Time(h, m, s);
    }

    // Instance method
    public Time subtract(Time other) {

        int s = seconds - other.seconds;
        int m = minutes - other.minutes;
        int h = hours - other.hours;

        if (s < 0) {
            s += 60;
            m--;
        }

        if (m < 0) {
            m += 60;
            h--;
        }

        if (h < 0) {
            h += 24;
        }

        return new Time(h, m, s);
    }

    // Override
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d",
                hours, minutes, seconds);
    }
}