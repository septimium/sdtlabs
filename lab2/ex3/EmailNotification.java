package lab2.ex3;

public class EmailNotification implements NotificationServiceI {
    private NotificationServiceI next;

    @Override
    public void setNext(NotificationServiceI next) {
        this.next = next;
    }

    @Override
    public void handle(SensorEvent event) {
        switch (event.getType()) {
            case FIRE:
            case INTRUSION:
            case WATER:
                System.out.printf("Email was sent for event (%s)\n", event);
                break;
            default:
                break;
        }

        if (next != null) {
            next.handle(event);
        }
    }
}
