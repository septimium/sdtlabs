package lab2.ex3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SensorEvent {
    private final SensorEventType type;
    private final LocalDateTime timestamp;
    private final String location;

    public SensorEvent(SensorEventType type, LocalDateTime timestamp, String location) {
        this.type = type;
        this.timestamp = timestamp;
        this.location = location;
    }

    public SensorEventType getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "Event[Type=%s, Location=%s, Time=%s]",
                type,
                location,
                timestamp.format(formatter)
        );
    }
}
