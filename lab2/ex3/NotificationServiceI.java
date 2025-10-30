package lab2.ex3;

public interface NotificationServiceI {
    void setNext(NotificationServiceI next);

    void handle(SensorEvent event);
}
