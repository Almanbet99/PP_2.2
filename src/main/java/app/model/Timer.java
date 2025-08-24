package app.model;

import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class Timer {

    private final long time;

    public Timer() {
        this.time = System.currentTimeMillis();
    }

    public Long getTime() {
        return time;
    }
}
