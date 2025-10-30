package lab2.ex3;

public class TelephoneNotification implements NotificationServiceI {
    private NotificationServiceI next;

    @Override
    public void setNext(NotificationServiceI next) {
        this.next = next;
    }

    @Override
    public void handle(SensorEvent event) {
        if (event.getType() == SensorEventType.FIRE || event.getType() == SensorEventType.INTRUSION) {
            System.out.printf("A call was made for event (%s)\n", event);
        }

        if (next != null) {
            next.handle(event);
        }
    }
}
