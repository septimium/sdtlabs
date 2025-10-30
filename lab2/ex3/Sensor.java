package lab2.ex3;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Sensor implements Runnable {
    private final NotificationServiceI handlerChain;
    private final Random random = new Random();
    private final String[] locations = {"Kitchen", "Living Room", "Bedroom", "Garage"};

    public Sensor(NotificationServiceI handlerChain) {
        this.handlerChain = handlerChain;
    }

    @Override
    public void run() {
        while (true) {
            try {
                SensorEventType randomType = SensorEventType.values()[random.nextInt(SensorEventType.values().length)];
                String randomLocation = locations[random.nextInt(locations.length)];
                SensorEvent event = new SensorEvent(randomType, LocalDateTime.now(), randomLocation);

                System.out.println("------------------------------------------");
                System.out.println("SENSOR: New event generated -> " + event);

                handlerChain.handle(event);

                TimeUnit.SECONDS.sleep(random.nextInt(4) + 1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Sensor thread was interrupted.");
                break;
            }
        }
    }
}
