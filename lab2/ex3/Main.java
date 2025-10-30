package lab2.ex3;

public class Main {
    public static void main(String[] args) {
        NotificationServiceI logger = new Logger();
        NotificationServiceI telephone = new TelephoneNotification();
        NotificationServiceI email = new EmailNotification();

        logger.setNext(telephone);
        telephone.setNext(email);

        System.out.println("Chain of responsibility is set up. Starting sensor...");
        Sensor sensor = new Sensor(logger);

        Thread sensorThread = new Thread(sensor);
        sensorThread.start();
    }
}
