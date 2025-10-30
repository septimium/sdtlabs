package lab2.ex3;

public class Logger implements NotificationServiceI {
    private NotificationServiceI next;

    @Override
    public void setNext(NotificationServiceI next) {
        this.next = next;
    }

    @Override
    public void handle(SensorEvent event) {
        System.out.printf("Event (%s) was logged\n", event);

        if (next != null) {
            next.handle(event);
        }
    }
}
